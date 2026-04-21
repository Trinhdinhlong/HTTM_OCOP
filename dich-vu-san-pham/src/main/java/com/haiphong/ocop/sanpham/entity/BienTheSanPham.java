package com.haiphong.ocop.sanpham.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bien_the_san_pham")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BienTheSanPham {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private UUID sanPhamId;

    @Column(nullable = false)
    private String quyCach;

    @Column(nullable = false)
    private BigDecimal giaBan;

    @Column(nullable = false)
    private Integer soLuongTon;

    private Integer canNangGram;
}
