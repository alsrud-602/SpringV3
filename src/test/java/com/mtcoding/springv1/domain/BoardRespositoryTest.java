package com.mtcoding.springv1.domain.board;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;

@Import(BoardRespository.class)
@DataJpaTest
public class BoardRespositoryTest {

    @Autowired
    private BoardRespository boardRespository;


    @Test
    public void deleteById_test(){
        //given
        int id=8;
        //when
        boardRespository.deleteById(id);
        //eye  사이즈 확인or if문 써서 없으면 null도 가능
        List<Board> boardList = boardRespository.findAll();
        System.out.println(boardList.size());
    }

    @Test
    public void updateById_test(){
        //given
        int id = 1;
        String title = "수정 제목";
        String content = "수정 내용";
        //when
        boardRespository.updateById(id,title,content);

        //eye
        Board board = boardRespository.findById(id);
        System.out.println(board.getTitle());
        System.out.println(board.getContent());
    }

    @Test
    public void save_test(){
        //비디디패턴????
        //given
        String title = "제목6";
        String content = "내용6";

        //when
        boardRespository.save(title,content,1);

        //eye
        Board findBoard = boardRespository.findById(6);  //findById가 안만들어져있다면 사이즈 홀
        System.out.println(findBoard.getTitle());
        System.out.println(findBoard.getContent());
    }

    @Test
    public void findAll_test() {
        // given
        // when
        List<Board> boardList = boardRespository.findAll();
        for(Board board : boardList){
            System.out.println(board.getId());
            System.out.println(board.getTitle());
            System.out.println(board.getContent());
            System.out.println("---------------------");
        }
    }


    @Test
    public void findById_test(){

        // given
        int id = 1;

        // when
        Board board = boardRespository.findById(id);
        
        // eye(눈으로 검증하기)
        if(board == null){
            System.out.println("조회가 안됐어!! 그 번호 없나봐");
        }else{
            System.out.println(board.getId());
            System.out.println(board.getTitle());
            System.out.println(board.getContent());
            System.out.println(board.getUser().getId());
            System.out.println(board.getUser().getUsername());
            System.out.println(board.getUser().getPassword());
            System.out.println(board.getUser().getEmail());
        }

    }


    @Test
    public void findByIdV2_test(){

        // given
        int id = 1;

        // when
        Board board = boardRespository.findById(id);

        // eye(눈으로 검증하기)
        if(board == null){
            System.out.println("조회가 안됐어!! 그 번호 없나봐");
        }else{
            System.out.println(board.getId());
            System.out.println(board.getTitle());
            System.out.println(board.getContent());
            System.out.println(board.getUser().getId());
            System.out.println(board.getUser().getUsername());
            System.out.println(board.getUser().getPassword());
            System.out.println(board.getUser().getEmail());
        }

    }
}
