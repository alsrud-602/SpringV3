package com.mtcoding.springv1.controller.dto;

import com.mtcoding.springv1.domain.board.Board;
import com.mtcoding.springv1.domain.reply.Reply;
import lombok.Data;

import java.util.List;

@Data
public class BoardDetailResponseDTO { // 응답DTO : 상세화면에 필요한 데이터를 담는 Dto
    private int id;
    private  String title;
    private  String content;

    private  int boardUserId;
    private  String boardUsername;

    // 댓글들
    List<ReplyDTO> replies; //리스트니까 여러개를 담을 컬랙션이 필요 39번줄에 생성

    public BoardDetailResponseDTO(Board board) {
        this.id = board.getId();
        this.title = board.getTitle();
        this.content = board.getContent();
        this.boardUserId = board.getUser().getId();
        this.boardUsername = board.getUser().getUsername();
        this.replies = board.getReplies().stream()
                .map(reply -> new ReplyDTO(reply)).toList();
    }


    @Data
    public class ReplyDTO{
        private int replyId;
        private  String comment;

        private int replyUserId;  //유저네임이 들어가면 프라이머리키는 필요 없어도 무조건 따라가야한다.
        private String replyUsername;

        public ReplyDTO(Reply reply) {
            this.replyId = reply.getId();
            this.comment = reply.getComment();
            this.replyUserId = reply.getUser().getId();
            this.replyUsername = reply.getUser().getUsername();
        }
    }
}
