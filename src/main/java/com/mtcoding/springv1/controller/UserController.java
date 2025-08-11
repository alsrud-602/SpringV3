package com.mtcoding.springv1.controller;

import com.mtcoding.springv1.controller.dto.JoinRequestDTO;
import com.mtcoding.springv1.controller.dto.LoginRequestDTO;
import com.mtcoding.springv1.domain.user.User;
import com.mtcoding.springv1.domain.user.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RequiredArgsConstructor
@Controller
public class UserController {
    private final UserService userService;
    private final HttpSession session;  // ioc에 등록되어 있음.

    @GetMapping("/logout")
    public String logout() {
        session.invalidate();  // 통으로 무효화
        // session.removeAttribute("sessionUser"); // 키값만 무효화
        return "redirect:/board";
    }

    @GetMapping("/join-form")
    public String joinForm() {
        return "user/join-Form";
    }

    @GetMapping("/login-form")
    public String loginForm() {
        return "user/login-form";
    }

    @PostMapping("/join")
    public String join(JoinRequestDTO reqDTO) {
        userService.회원가입(reqDTO);
        return "redirect:/login-form";
    }

    @PostMapping("/login") // 조회인데, POST는 로그인 밖에 없다. 예외(URL에 쿼리스트링에 정보 전달을 안 할려고)
    public String login(LoginRequestDTO reqDTO) {
        User sessionUser = userService.로그인(reqDTO);
        session.setAttribute("sessionUser", sessionUser);
        return "redirect:/board";
    }
}
