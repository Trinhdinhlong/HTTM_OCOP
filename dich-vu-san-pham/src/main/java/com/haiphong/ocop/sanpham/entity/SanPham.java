package com.haiphong.ocop.sanpham.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "san_pham")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPham {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private UUID nguoiBanId;

    @Column(nullable = false)
    private Integer danhMucId;

    @Column(nullable = false)
    private String donViId;

    @Column(nullable = false)
    private String tenSanPham;

    @Column(columnDefinition = "TEXT")
    private String moTa;

    private String anhDaiDien;

    private String trangThai;
}
