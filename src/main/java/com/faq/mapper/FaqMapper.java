package com.faq.mapper;

import com.faq.dto.FaqDto;
import com.faq.entity.Faq;

public class FaqMapper {

    //entity to dto
    public static  FaqDto mapToDto(Faq faq) {
        FaqDto faqDto = FaqDto.builder()
                .id(faq.getId())
                .question(faq.getQuestion())
                .answer(faq.getAnswer())
                .build();

        return faqDto;
    }


    //dto to entity
    public static Faq mapToEntity(FaqDto faqDto) {
        Faq faq = Faq.builder()
                .id(faqDto.getId())
                .question(faqDto.getQuestion())
                .answer(faqDto.getAnswer())
                .build();
        return faq;
    }

}
