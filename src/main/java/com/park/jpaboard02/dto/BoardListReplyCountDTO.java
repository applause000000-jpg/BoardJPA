package com.park.jpaboard02.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BoardListReplyCountDTO {
    private Long bno;
    private String title;
    private String author;
    private int readcount;
    private LocalDateTime regDate;
    private LocalDateTime updateDate;
    private Long replyCount;

}
