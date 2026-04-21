package com.haiphong.ocop.sanpham.controller;

import com.haiphong.ocop.sanpham.dto.response.BaseResponse;
import com.haiphong.ocop.sanpham.entity.ChungNhanOcop;
import com.haiphong.ocop.sanpham.service.ChungNhanOcopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chung-nhan-ocop")
public class ChungNhanOcopController extends BaseController {
    @Autowired
    private ChungNhanOcopService chungNhanOcopService;

    @GetMapping
    public org.springframework.http.ResponseEntity<BaseResponse<List<ChungNhanOcop>>> getAll() {
        return success(chungNhanOcopService.findAll(), "Lấy danh sách chứng nhận OCOP thành công");
    }

    @GetMapping("/{id}")
    public org.springframework.http.ResponseEntity<BaseResponse<ChungNhanOcop>> getById(@PathVariable Integer id) {
        return success(chungNhanOcopService.findById(id), "Lấy chi tiết chứng nhận OCOP thành công");
    }
}
