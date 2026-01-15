package com.okcl.rainbowbibackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.okcl.rainbowbibackend.model.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author 20846
 * @description 针对表【user(用户表)】的数据库操作Mapper
 * @createDate 2025-12-10 18:48:53
 * @Entity generator.domain.User
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




