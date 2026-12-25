package com.bookMyShow.DTOs.RequestDtos;

import java.time.LocalDateTime;

public record CreateShowreq(Long movieId, Long screenId,LocalDateTime startingtime,LocalDateTime endingtime,Integer price ) {

}
