package com.okcl.rainbowbibackend.model.dto;

import com.okcl.rainbowbibackend.model.base.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserQueryDto extends PageQuery {
    private String username;
    private String nickname;
}
