package com.faq.service.impl;

import com.faq.dto.FaqDto;
import com.faq.entity.Faq;
import com.faq.exception.DuplicateResourceException;
import com.faq.exception.ResourceNotFoundException;
import com.faq.mapper.FaqMapper;
import com.faq.repository.FaqRepository;
import com.faq.service.FaqService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FaqServiceImpl implements FaqService {

    @Autowired
    private FaqRepository repository;

    @Override
    public FaqDto create(FaqDto faqDto) {
        boolean exists = repository.existsByQuestionAndAnswer(faqDto.getQuestion(), faqDto.getAnswer());
        if (exists) {
            throw new DuplicateResourceException("FAQ already exists!");
        }
        Faq faq = repository.save(FaqMapper.mapToEntity(faqDto));
        return FaqMapper.mapToDto(faq);
    }

    @Override
    public List<FaqDto> getAll(PageRequest pageRequest) {
        List<FaqDto> faqList = repository.findAll(pageRequest).stream().map(FaqMapper::mapToDto)
                .collect(Collectors.toList());
        return faqList;
    }

    @Override
    public FaqDto getById(Long id) {
        Faq faq = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FAQ not found"));
        return FaqMapper.mapToDto(faq);
    }

    @Override
    public FaqDto update(Long id, FaqDto faqDto) {
        Faq faq = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FAQ not found"));
        if (faq != null) {
//            faq.setId(faqDto.getId());
            faq.setQuestion(faqDto.getQuestion());
            faq.setAnswer(faqDto.getAnswer());
            repository.save(faq);
        }
        return FaqMapper.mapToDto(faq);
    }

    @Override
    public Object delete(Long id) {
        FaqDto faq = getById(id);
        if (faq != null) {
            repository.deleteById(id);
        }
//        else {
//            throw new ResourceNotFoundException("");
//        }


        return null;
    }

    @Override
    public Object importFromExcel(MultipartFile file) {
        try {
            InputStream is = file.getInputStream();
            XSSFWorkbook workbook = new XSSFWorkbook(is);
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<Faq> faqList = new ArrayList<>();
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                ;
                String question = row.getCell(1).getStringCellValue();
                String answer = row.getCell(2).getStringCellValue();

                faqList.add(Faq.builder()
                        .question(question)
                        .answer(answer).build());
            }
            repository.saveAll(faqList);

        } catch (IOException ex) {
            throw new RuntimeException("Failed to parse Excel file", ex);
        }
        return null;
    }
}
