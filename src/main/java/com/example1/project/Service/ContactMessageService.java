package com.example1.project.Service;


import com.example1.project.Model.ContactMessage;
import com.example1.project.Repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ContactMessageService {
    @Autowired
    private ContactMessageRepository contactMessageRepository;
    
    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findAll();
    }
    
    public Optional<ContactMessage> getMessageById(Long id) {
        return contactMessageRepository.findById(id);
    }
    
    public ContactMessage saveMessage(ContactMessage message) {
        return contactMessageRepository.save(message);
    }
    
    public void deleteMessage(Long id) {
        contactMessageRepository.deleteById(id);
    }
}
