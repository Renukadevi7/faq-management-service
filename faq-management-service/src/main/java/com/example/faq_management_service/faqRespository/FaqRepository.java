package com.example.faq_management_service.faqRespository;


import com.example.faq_management_service.faqDao.FaqDao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FaqRepository extends JpaRepository<FaqDao, Long> {
}
