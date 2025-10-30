package com.park.jpaboard02.service;

import com.park.jpaboard02.domain.Reply;
import com.park.jpaboard02.dto.BoardDTO;
import com.park.jpaboard02.dto.PageRequestDTO;
import com.park.jpaboard02.dto.PageResponseDTO;
import com.park.jpaboard02.dto.ReplyDTO;

import java.util.List;

public interface ReplyService {
    Long insertReply(ReplyDTO replyDTO);
    ReplyDTO findById(Long rno);
    void modifyReply(ReplyDTO replyDTO);
    void deleteReply(Long rno);
    PageResponseDTO<ReplyDTO> getListOfBoard(Long bno, PageRequestDTO pageRequestDTO);

//    Reply findByReply(Long rno);
//    List<Reply> findAllByBoard(Long bno);


    default Reply dtoToEntity(ReplyDTO replyDTO) {
        Reply reply = Reply.builder()
                .rno(replyDTO.getRno())
                .content(replyDTO.getContent())
                .build();
        return reply;
    }
    default ReplyDTO entityToDto(Reply reply) {
        ReplyDTO replyDTO=ReplyDTO.builder()
                .rno(reply.getRno())
                .content(reply.getContent())
                .author(reply.getMember().getUsername())
                .regDate(reply.getRegDate())
                .updateDate(reply.getUpdateDate())
                .bno(reply.getBoard().getBno())
                .build();
        return replyDTO;
    }

}
