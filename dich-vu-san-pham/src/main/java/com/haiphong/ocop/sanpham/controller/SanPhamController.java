package com.haiphong.ocop.sanpham.controller;

import com.haiphong.ocop.sanpham.dto.response.BaseResponse;
import com.haiphong.ocop.sanpham.entity.SanPham;
import com.haiphong.ocop.sanpham.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/san-pham")
public class SanPhamController extends BaseController {
    @Autowired
    private SanPhamService sanPhamService;

    @GetMapping
    public org.springframework.http.ResponseEntity<BaseResponse<List<SanPham>>> getAll() {
        return success(sanPhamService.findAll(), "Lấy danh sách sản phẩm thành công");
    }

    @GetMapping("/{id}")
    public org.springframework.http.ResponseEntity<BaseResponse<SanPham>> getById(@PathVariable UUID id) {
        return success(sanPhamService.findById(id), "Lấy chi tiết sản phẩm thành công");
    }
}
