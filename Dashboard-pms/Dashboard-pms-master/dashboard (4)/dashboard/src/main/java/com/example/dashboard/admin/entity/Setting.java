    package com.example.pms.admin.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

    @Entity
    @Data @NoArgsConstructor @AllArgsConstructor
    public class Setting {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY) private Long id;

    }
