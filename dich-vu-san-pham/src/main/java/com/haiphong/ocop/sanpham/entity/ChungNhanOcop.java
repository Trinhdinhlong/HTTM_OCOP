package com.haiphong.ocop.sanpham.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.*;

@Entity
@Table(name = "chung_nhan_ocop")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChungNhanOcop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private UUID sanPhamId;

    @Column(nullable = false)
    private Integer soSao;

    @Column(nullable = false)
    private String maChungNhan;

    private LocalDate ngayCap;
    private LocalDate ngayHetHan;

    @Column(columnDefinition = "TEXT")
    private String cauChuyenSanPham;

}
