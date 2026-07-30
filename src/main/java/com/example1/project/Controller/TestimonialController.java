package com.example1.project.Controller;


import com.example1.project.Model.Testimonial;
import com.example1.project.Service.TestimonialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/testimonials")
@CrossOrigin(origins = "http://localhost:3000")
public class TestimonialController {
    @Autowired
    private TestimonialService testimonialService;
    
    @GetMapping
    public List<Testimonial> getAllTestimonials() {
        return testimonialService.getAllTestimonials();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Testimonial> getTestimonialById(@PathVariable Long id) {
        Optional<Testimonial> testimonial = testimonialService.getTestimonialById(id);
        return testimonial.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Testimonial createTestimonial(@RequestBody Testimonial testimonial) {
        return testimonialService.saveTestimonial(testimonial);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Testimonial> updateTestimonial(@PathVariable Long id, @RequestBody Testimonial testimonialDetails) {
        Optional<Testimonial> testimonial = testimonialService.getTestimonialById(id);
        if (testimonial.isPresent()) {
            Testimonial updatedTestimonial = testimonial.get();
            updatedTestimonial.setAuthor(testimonialDetails.getAuthor());
            updatedTestimonial.setText(testimonialDetails.getText());
            updatedTestimonial.setImageUrl(testimonialDetails.getImageUrl());
            return ResponseEntity.ok(testimonialService.saveTestimonial(updatedTestimonial));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTestimonial(@PathVariable Long id) {
        if (testimonialService.getTestimonialById(id).isPresent()) {
            testimonialService.deleteTestimonial(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
