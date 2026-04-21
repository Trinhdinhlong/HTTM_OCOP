package com.haiphong.ocop.sanpham.service.impl;

import com.haiphong.ocop.sanpham.entity.ChungNhanOcop;
import com.haiphong.ocop.sanpham.repository.ChungNhanOcopRepository;
import com.haiphong.ocop.sanpham.service.ChungNhanOcopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChungNhanOcopServiceImpl implements ChungNhanOcopService {
    @Autowired
    private ChungNhanOcopRepository chungNhanOcopRepository;

    @Override
    public List<ChungNhanOcop> findAll() {
        return chungNhanOcopRepository.findAll();
    }

    @Override
    public ChungNhanOcop findById(Integer id) {
        return chungNhanOcopRepository.findById(id).orElse(null);
    }

    @Override
    public ChungNhanOcop save(ChungNhanOcop chungNhan) {
        return chungNhanOcopRepository.save(chungNhan);
    }

    @Override
    public void deleteById(Integer id) {
        chungNhanOcopRepository.deleteById(id);
    }
}
