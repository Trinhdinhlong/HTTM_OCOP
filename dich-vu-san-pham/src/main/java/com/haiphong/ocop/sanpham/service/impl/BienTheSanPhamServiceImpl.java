package com.haiphong.ocop.sanpham.service.impl;

import com.haiphong.ocop.sanpham.entity.BienTheSanPham;
import com.haiphong.ocop.sanpham.repository.BienTheSanPhamRepository;
import com.haiphong.ocop.sanpham.service.BienTheSanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BienTheSanPhamServiceImpl implements BienTheSanPhamService {
    @Autowired
    private BienTheSanPhamRepository bienTheSanPhamRepository;

    @Override
    public List<BienTheSanPham> findAll() {
        return bienTheSanPhamRepository.findAll();
    }

    @Override
    public BienTheSanPham findById(UUID id) {
        return bienTheSanPhamRepository.findById(id).orElse(null);
    }

    @Override
    public BienTheSanPham save(BienTheSanPham bienThe) {
        return bienTheSanPhamRepository.save(bienThe);
    }

    @Override
    public void deleteById(UUID id) {
        bienTheSanPhamRepository.deleteById(id);
    }
}
