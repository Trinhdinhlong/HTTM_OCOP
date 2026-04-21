package com.haiphong.ocop.sanpham.service.impl;

import com.haiphong.ocop.sanpham.entity.DanhMuc;
import com.haiphong.ocop.sanpham.repository.DanhMucRepository;
import com.haiphong.ocop.sanpham.service.DanhMucService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.haiphong.ocop.sanpham.exception.NotFoundException;

@Service
public class DanhMucServiceImpl implements DanhMucService {
    @Autowired
    private DanhMucRepository danhMucRepository;

    @Override
    public List<DanhMuc> findAll() {
        return danhMucRepository.findAll();
    }

    @Override
    public DanhMuc findById(Integer id) {
        return danhMucRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy danh mục"));
    }

    @Override
    public DanhMuc save(DanhMuc danhMuc) {
        // Nếu là update, kiểm tra tồn tại
        if (danhMuc.getId() != null) {
            if (!danhMucRepository.existsById(danhMuc.getId())) {
                throw new NotFoundException("Không tìm thấy danh mục để cập nhật");
            }
        }
        return danhMucRepository.save(danhMuc);
    }

    @Override
    public void deleteById(Integer id) {
        if (!danhMucRepository.existsById(id)) {
            throw new NotFoundException("Không tìm thấy danh mục để xóa");
        }
        danhMucRepository.deleteById(id);
    }
}
