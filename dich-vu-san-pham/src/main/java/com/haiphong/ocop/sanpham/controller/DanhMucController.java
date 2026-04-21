package com.haiphong.ocop.sanpham.controller;

import com.haiphong.ocop.sanpham.dto.response.BaseResponse;
import com.haiphong.ocop.sanpham.entity.DanhMuc;
import com.haiphong.ocop.sanpham.service.DanhMucService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/danh-muc")
public class DanhMucController extends BaseController {
    @Autowired
    private DanhMucService danhMucService;

    @GetMapping
    public org.springframework.http.ResponseEntity<BaseResponse<List<DanhMuc>>> getAll() {
        return success(danhMucService.findAll(), "Lấy danh sách danh mục thành công");
    }


    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<DanhMuc>> getById(@PathVariable Integer id) {
        DanhMuc dm = danhMucService.findById(id);
        return success(dm, "Lấy chi tiết danh mục thành công");
    }


    @PostMapping
    public ResponseEntity<BaseResponse<DanhMuc>> create(@RequestBody DanhMuc danhMuc) {
        DanhMuc saved = danhMucService.save(danhMuc);
        return success(saved, "Tạo danh mục thành công");
    }


    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<DanhMuc>> update(@PathVariable Integer id, @RequestBody DanhMuc danhMuc) {
        danhMuc.setId(id);
        DanhMuc updated = danhMucService.save(danhMuc);
        return success(updated, "Cập nhật danh mục thành công");
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(@PathVariable Integer id) {
        danhMucService.deleteById(id);
        return success(null, "Xóa danh mục thành công");
    }
}
