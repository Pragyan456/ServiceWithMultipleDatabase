package org.example.model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;
import lombok.With;

import java.time.LocalDateTime;

@Table("your_entity")
public record YourEntity(@Id @With Long id, String name, String description, int quantity, double price, String category,
                         @Version int version, @CreatedDate LocalDateTime createdAt, @LastModifiedDate LocalDateTime updatedAt) {
}