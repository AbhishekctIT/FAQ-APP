package com.faq.service;

import com.faq.dto.FaqDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FaqService {

     FaqDto create(FaqDto faqDto);
     List<FaqDto> getAll(PageRequest pageRequest);
     FaqDto getById(Long id);
     FaqDto update(Long id,FaqDto faqDto);
     Object delete(Long id);

     Object importFromExcel(MultipartFile file);
}
