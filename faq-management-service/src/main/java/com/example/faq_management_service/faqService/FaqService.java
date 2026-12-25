package com.example.faq_management_service.faqService;

import com.example.faq_management_service.faqDao.FaqDao;
import com.example.faq_management_service.faqRespository.FaqRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class FaqService {

    @Autowired
    private final FaqRepository faqRepository;

    public FaqService(FaqRepository faqRepository) {
        this.faqRepository = faqRepository;
    }

    @Cacheable(value = "faqcache", key = "#id")
    public FaqDao getFaqById(Long id) {
        System.out.println("Fetching FAQ from database for id" + id);
        return faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found"));
    }

    @CachePut(value = "faqcache", key = "#id")
    public FaqDao updateFaq(Long id, FaqDao updatedFaqDao) {
        System.out.println("Updating FAQ from database for id" + id);
        FaqDao existingFaq = faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found"));
        existingFaq.setQuestion(updatedFaqDao.getQuestion());
        existingFaq.setAnswer(updatedFaqDao.getAnswer());
        existingFaq.setCategory(updatedFaqDao.getCategory());
        return faqRepository.save(existingFaq);
    }

    @CacheEvict(value = "faqcache", key = "#id")
    public void deleteFaq(Long id) {
        System.out.println("Deleting FAQ from database for id" + id);
         faqRepository.deleteById(id);
    }
}
