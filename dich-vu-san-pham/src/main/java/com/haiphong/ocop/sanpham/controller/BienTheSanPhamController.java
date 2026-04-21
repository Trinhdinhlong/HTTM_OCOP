package com.haiphong.ocop.sanpham.controller;

import com.haiphong.ocop.sanpham.dto.response.BaseResponse;
import com.haiphong.ocop.sanpham.entity.BienTheSanPham;
import com.haiphong.ocop.sanpham.service.BienTheSanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bien-the-san-pham")
public class BienTheSanPhamController extends BaseController {
    @Autowired
    private BienTheSanPhamService bienTheSanPhamService;

    @GetMapping
    public org.springframework.http.ResponseEntity<BaseResponse<List<BienTheSanPham>>> getAll() {
        return success(bienTheSanPhamService.findAll(), "Lấy danh sách biến thể sản phẩm thành công");
    }

    @GetMapping("/{id}")
    public org.springframework.http.ResponseEntity<BaseResponse<BienTheSanPham>> getById(@PathVariable UUID id) {
        return success(bienTheSanPhamService.findById(id), "Lấy chi tiết biến thể sản phẩm thành công");
    }
}
