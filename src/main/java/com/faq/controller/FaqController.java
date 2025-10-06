package com.faq.controller;

import com.faq.dto.FaqDto;
import com.faq.request.FaqResponse;
import com.faq.service.FaqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/faqs")
public class FaqController {

    @Autowired
    private FaqService faqService;

    private ResponseEntity<FaqResponse> buildResponse(HttpStatus status, Object data, String message) {
        FaqResponse response = FaqResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(status)
                .message(message)
                .data(data == null ? "N/A" : data)
                .build();
        return new ResponseEntity<>(response, status);
    }


    //    @GetMapping
//    public ResponseEntity<FaqResponse> getFaqList() {
//        return buildResponse(HttpStatus.OK, faqService.getAll(), "FAQ's fetched successfully!");
//    }
    @GetMapping
    public ResponseEntity<FaqResponse> getFaqList(
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "10") int size) {
        return buildResponse(HttpStatus.OK, faqService.getAll(PageRequest.of(page, size)), "FAQ's fetched successfully!");
    }

    @PostMapping
    public ResponseEntity<FaqResponse> createFaq(@RequestBody FaqDto faqDto) {
        return buildResponse(HttpStatus.CREATED, faqService.create(faqDto), "FAQ created successfully!");
    }

    @PutMapping("{id}")
    public ResponseEntity<FaqResponse> updateFaq(@PathVariable Long id, @RequestBody FaqDto faqDto) {
        return buildResponse(HttpStatus.OK, faqService.update(id, faqDto), "FAQ updated successfully!");
    }

    @DeleteMapping("{id}")
    public ResponseEntity<FaqResponse> deleteFaq(@PathVariable Long id) {
        return buildResponse(HttpStatus.OK, faqService.delete(id), "FAQ deleted successfully!");
    }

    //upload faq's through excel
    @PostMapping("/upload")
    public ResponseEntity<FaqResponse> uploadExcel(@RequestParam("file") MultipartFile file){
           return buildResponse(HttpStatus.OK,faqService.importFromExcel(file),"FAQ's uploaded successfully!");
    }

}
