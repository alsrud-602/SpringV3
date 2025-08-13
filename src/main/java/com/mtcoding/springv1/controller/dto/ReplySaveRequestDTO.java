package com.mtcoding.springv1.controller.dto;

import com.mtcoding.springv1.domain.reply.Reply;
import lombok.Data;

@Data
public class ReplySaveRequestDTO {
    private Integer boardId;
    private String comment;

}
