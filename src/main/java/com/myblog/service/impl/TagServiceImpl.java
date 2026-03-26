package com.myblog.service.impl;

import com.myblog.entity.Tag;
import com.myblog.mapper.TagMapper;
import com.myblog.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TagServiceImpl implements TagService {

    @Autowired
    private TagMapper tagMapper;

    @Override
    public List<Tag> getAll() {
        return tagMapper.selectAll();
    }

    @Override
    @Transactional
    public Tag create(Tag tag) {
        tagMapper.insert(tag);
        return tag;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tagMapper.deleteById(id);
    }
}
