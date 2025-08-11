package com.mtcoding.springv1.controller.dto;

import lombok.Data;

@Data
public class BoardDetailResponseDTO { // 응답DTO : 상세화면에 필요한 데이터를 담는 Dto
    private int id;
    private  String title;
    private  String content;

    private  int userId;
    private  String username;
}
