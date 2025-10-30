package com.park.jpaboard02;


import com.park.jpaboard02.domain.Board;
import com.park.jpaboard02.domain.Member;
import com.park.jpaboard02.domain.Reply;
import com.park.jpaboard02.dto.BoardListReplyCountDTO;
import com.park.jpaboard02.repository.BoardRepository;
import com.park.jpaboard02.repository.MemberRepository;
import com.park.jpaboard02.repository.ReplyRepository;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
@Log4j2
public class JpaBoardTest {


    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private BoardRepository boardRepository;
    @Autowired
    private ReplyRepository replyRepository;


    @Test
    public void testSearchReplyCount(){
        String[] types={"t","c"};
        String keyword="제";
        Pageable pageable= PageRequest.of(0, 3, Sort.by("bno").descending());
        Page<BoardListReplyCountDTO> result=boardRepository.searchWithReplyCount(types,keyword,pageable);

        List<BoardListReplyCountDTO> list=result.getContent();
        for(BoardListReplyCountDTO dto:list){

            log.info(dto.toString());
        }
    }




    @Test
    public void getReplyList(){
//        List<Reply> replyList = replyRepository.findByBoardId(1L);
//        for (Reply reply : replyList){
//            log.info(reply);
////            Member member=memberRepository.findById()
////            log.info(reply.getMember().getUsername());
////            log.info(reply.getBoard().getBno());
//        }
    }


    @Test
    public void insertMember() {
        Member member = Member.builder()
                        .name("김길동")
                        .password("1234")
                        .username("kgd")
                        .build();

        memberRepository.save(member);
    }

    @Test
    public void insertBoard() {
        Member member=memberRepository.findByUsername("admin");
        Board board = Board.builder()
                .member(member)
                .title("어드민제목")
                .content("어드민내용")
                .build();
        boardRepository.save(board);
    }

    @Test
    public void insertReply() {
        Member member=memberRepository.findByUsername("admin");
        Board board=boardRepository.findById(5L).orElse(null);
        Reply reply = Reply.builder()
                .member(member)
                .board(board)
                .content("어드민댓글")
                .build();
        replyRepository.save(reply);
    }
}
