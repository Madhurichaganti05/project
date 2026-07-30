package com.example1.project.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String description;
    private String icon;
    private int memberCount;
    private int exchangeCount;
    private boolean featured;
    
    // Constructors, getters, and setters
    public Category() {}
    
    public Category(String name, String description, String icon, int memberCount, int exchangeCount, boolean featured) {
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.memberCount = memberCount;
        this.exchangeCount = exchangeCount;
        this.featured = featured;
    }

    public Object getName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }

    public void setName(Object name2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }

    public Object getDescription() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDescription'");
    }

    public void setDescription(Object description2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDescription'");
    }

    public Object getIcon() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getIcon'");
    }

    public void setIcon(Object icon2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setIcon'");
    }

    public Object getMemberCount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMemberCount'");
    }

    public void setMemberCount(Object memberCount2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setMemberCount'");
    }

    public Object getExchangeCount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getExchangeCount'");
    }

    public void setExchangeCount(Object exchangeCount2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setExchangeCount'");
    }

    public Object isFeatured() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isFeatured'");
    }

    public void setFeatured(Object featured2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setFeatured'");
    }
    
    // Getters and setters
    // ...
}
