package com.haiphong.ocop.sanpham.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {
    // Có thể bổ sung các phương thức chung cho mọi repository ở đây
}
