package com.etiquette.repository;

import com.etiquette.model.ChatMessage;
import com.etiquette.model.User;
import com.etiquette.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByUser(User user);
    List<ChatMessage> findByCountry(Country country);
    List<ChatMessage> findByUserAndCountry(User user, Country country);
}
