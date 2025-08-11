package com.mtcoding.springv1.domain.board;

import com.mtcoding.springv1.controller.dto.BoardDetailResponseDTO;
import com.mtcoding.springv1.controller.dto.BoardResponseDTO;
import com.mtcoding.springv1.controller.dto.BoardSaveRequestDto;
import com.mtcoding.springv1.domain.user.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// 비즈니스로직, 트랜잭션관리, 응답DTO 생성
@RequiredArgsConstructor
@Service
public class BoardService {

    private final BoardJpaRepository boardJpaRepository;

    public List<BoardResponseDTO> 게시글목록(){
        List<Board> boardList = boardJpaRepository.findAll();

        List<BoardResponseDTO> resDTO = new ArrayList<>();

        for (Board board : boardList) {
            BoardResponseDTO boardDTO = new BoardResponseDTO();
            boardDTO.setId(board.getId());
            boardDTO.setTitle(board.getTitle());
            resDTO.add(boardDTO);
        }
        return resDTO;
    }

    public BoardDetailResponseDTO 게시글상세(int id){
        Board board = boardJpaRepository.findByIdJoinUser(id);
        BoardDetailResponseDTO respDTO = new BoardDetailResponseDTO();
        respDTO.setId(board.getId());
        respDTO.setTitle(board.getTitle());
        respDTO.setContent(board.getContent());
        respDTO.setUserId(board.getUser().getId());
        respDTO.setUsername(board.getUser().getUsername()); //lazy loading 발동 (x) 이유는 조인 했으니까!!

        return respDTO;
    }

    @Transactional
    public void 게시글쓰기(BoardSaveRequestDto boardSaveRequestDto, User sessionUser) {//dto그대로 받는 방법
        Board board = new Board(null,boardSaveRequestDto.getTitle(), boardSaveRequestDto.getContent(),sessionUser );
        boardJpaRepository.save(board);

    }

    @Transactional
    public void 게시글삭제(int id,User sessionUser){  //꺼내서 받는 방법 , 권한 : 403에러
        Board findboard = boardJpaRepository.findById(id);

        if (findboard == null) {
            throw new RuntimeException("게시글을 찾을 수 없음 404");
        }

        if (findboard.getUser().getId() != sessionUser.getId()) {  //lazy loading 안함 , 같지않으면 권한 없음
            throw new RuntimeException("권한 없음 403");
        }
        boardJpaRepository.deleteById(id);
    }

    @Transactional
    public void 게시글수정(int id,BoardSaveRequestDto boardSaveRequestDto,User sessionUser){
        Board findboard = boardJpaRepository.findById(id);

        if (findboard == null) {
            throw new RuntimeException("게시글을 찾을 수 없음 404");
        }

        if (findboard.getUser().getId() != sessionUser.getId()) {  //lazy loading 안함 , 같지않으면 권한 없음
            throw new RuntimeException("권한 없음 403");
        }
        findboard.update(boardSaveRequestDto.getTitle(), boardSaveRequestDto.getContent()); // 상태변경
    } // 트랜잭션 종료시에 flush가 자동으로 일어나면서 더티채킹이 된다.

}
