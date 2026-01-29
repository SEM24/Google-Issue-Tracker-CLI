package com.spreadsheet.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//DTO class
public class Issue {
    String id;
    String description;
    String parentId;
    Status status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
