package com.haiphong.ocop.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route cho Dịch vụ Sản phẩm
                .route("service-product", r -> r.path("/api/san-pham/**")
                        .filters(f -> f.rewritePath("/api/san-pham/(?<remaining>.*)", "/api/san-pham/${remaining}"))
                        .uri("lb://dich-vu-san-pham"))
                // Thêm các routes khác tại đây nếu cần
                .build();
    }
}
