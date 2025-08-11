package com.mtcoding.springv1.controller;

import com.mtcoding.springv1.controller.dto.BoardDetailResponseDTO;
import com.mtcoding.springv1.controller.dto.BoardResponseDTO;
import com.mtcoding.springv1.controller.dto.BoardSaveRequestDto;
import com.mtcoding.springv1.domain.board.BoardService;
import com.mtcoding.springv1.domain.user.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@RequiredArgsConstructor
@Controller // ds가 endPoint로 찾을 수 있고, 파일을 찾아서 응답
public class BoardController {

    private final BoardService boardService;  //DI(의존성 주입)
    private final HttpSession session;

    // select * from board_tb where title='스프링';
    // localhost:8080/board?title=스프링 :퀴리스트링 PathValue대신 String title으로 받아진다.
    // localhost:8080/board/1 -> PathValue
    // select * from table_tb where id=1
    @PostMapping("/board/{id}/update")
    public String updateById(@PathVariable("id") int id,BoardSaveRequestDto reqDTO) {

        User sessionUser =  (User) session.getAttribute("sessionUser"); //Hash : 오브젝트 타입으로 받아서 다운캐스팅

        if(sessionUser == null)throw new RuntimeException("로그인 하세요");

        boardService.게시글수정(id,reqDTO,sessionUser);
        return "redirect:/board/"+id;
    }


    @PostMapping("/board/{id}/delete")  //delete를 붙이는 이유? postMapping으로 다 해먹을려고
    public String deleteById(@PathVariable("id") int id) {

        User sessionUser =  (User) session.getAttribute("sessionUser"); //Hash : 오브젝트 타입으로 받아서 다운캐스팅

        if(sessionUser == null)throw new RuntimeException("로그인 하세요");

        boardService.게시글삭제(id,sessionUser);
        return "redirect:/board";
    }

    @PostMapping("/board/save")
        public String save(BoardSaveRequestDto reqDTO) {//form으로 보낸 String 데이터를 dto가 받아 x.www.from....타입으로 변경해준다.
        User sessionUser =  (User) session.getAttribute("sessionUser"); //Hash : 오브젝트 타입으로 받아서 다운캐스팅

        if(sessionUser == null)throw new RuntimeException("로그인 하세요");

        boardService.게시글쓰기(reqDTO,sessionUser);
            return "redirect:/board";
        }

    @GetMapping("/board")
    public String list(HttpServletRequest request) {
        List<BoardResponseDTO> resDTO = boardService.게시글목록();
        request.setAttribute("models", resDTO);

        return "board/list"; // text/html
    }

    @GetMapping("/board/save-form")
    public String saveForm() {
        return "board/save-form";
    }

    @GetMapping("/board/{id}/update-form")
    public String updateForm(@PathVariable("id") int id,HttpServletRequest request) {
        User sessionUser =  (User) session.getAttribute("sessionUser"); //Hash : 오브젝트 타입으로 받아서 다운캐스팅

        if(sessionUser == null)throw new RuntimeException("로그인 하세요");

        BoardDetailResponseDTO respDto = boardService.게시글상세(id);
        request.setAttribute("model",respDto);
        return "board/update-form";
    }

    @GetMapping("/board/{id}") // path변수
    public String detail(@PathVariable("id") int id,HttpServletRequest request) { //주소에 있는 데이터 분석
        BoardDetailResponseDTO respDTO = boardService.게시글상세(id);
        request.setAttribute("model", respDTO);

        return "board/detail";
    }
}
