package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class ReviewDto {

    //    @NotNull
    private int rating;

    //    @NotNull
//    @Size(max = 500, message = "Comment must be less than 500 characters long")
    private String comment;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
