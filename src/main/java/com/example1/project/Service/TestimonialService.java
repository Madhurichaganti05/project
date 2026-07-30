package com.example1.project.Service;


import com.example1.project.Model.Testimonial;
import com.example1.project.Repository.TestimonialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TestimonialService {
    @Autowired
    private TestimonialRepository testimonialRepository;
    
    public List<Testimonial> getAllTestimonials() {
        return testimonialRepository.findAll();
    }
    
    public Optional<Testimonial> getTestimonialById(Long id) {
        return testimonialRepository.findById(id);
    }
    
    public Testimonial saveTestimonial(Testimonial testimonial) {
        return testimonialRepository.save(testimonial);
    }
    
    public void deleteTestimonial(Long id) {
        testimonialRepository.deleteById(id);
    }
}
