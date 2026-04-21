package com.haiphong.ocop.sanpham.service.impl;

import com.haiphong.ocop.sanpham.entity.SanPham;
import com.haiphong.ocop.sanpham.repository.SanPhamRepository;
import com.haiphong.ocop.sanpham.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SanPhamServiceImpl implements SanPhamService {
    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Override
    public List<SanPham> findAll() {
        return sanPhamRepository.findAll();
    }

    @Override
    public SanPham findById(UUID id) {
        return sanPhamRepository.findById(id).orElse(null);
    }

    @Override
    public SanPham save(SanPham sanPham) {
        return sanPhamRepository.save(sanPham);
    }

    @Override
    public void deleteById(UUID id) {
        sanPhamRepository.deleteById(id);
    }
}
