package com.bookMyShow.DTOs.ResponseDtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Responseresultshows {

    private Long show_id;
    private String moviename;
    private String screenname;
    private String theatername;
    private String location;
    private LocalDateTime startingtime;
    private LocalDateTime endingtime;
    private Integer price;
}