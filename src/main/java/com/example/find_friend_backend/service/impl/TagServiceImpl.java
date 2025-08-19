package com.example.find_friend_backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.find_friend_backend.pojo.Tag;
import com.example.find_friend_backend.service.TagService;
import com.example.find_friend_backend.mapper.TagMapper;
import org.springframework.stereotype.Service;

/**
* @author DDD
* @description 针对表【tag】的数据库操作Service实现
* @createDate 2025-08-19 17:07:37
*/
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag>
    implements TagService{

}




