package com.example.faq_management_service.faqController;

import com.example.faq_management_service.faqDao.FaqDao;
import com.example.faq_management_service.faqService.FaqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/faqs")
public class FaqController {

    @Autowired
    private FaqService faqService ;

    public FaqController(FaqService faqService) {
        this.faqService = faqService;
    }

    @GetMapping("/{id}")
    public FaqDao getFaqById(@PathVariable Long id){
        return faqService.getFaqById(id);
    }

    @PutMapping("/{id}")
    public void updateFaq(@PathVariable Long id, @RequestBody FaqDao faqDao){
        faqService.updateFaq(id, faqDao);
    }

    @DeleteMapping("/{id}")
    public void deleteFaq(@PathVariable Long id){
        faqService.deleteFaq(id);
    }
}
