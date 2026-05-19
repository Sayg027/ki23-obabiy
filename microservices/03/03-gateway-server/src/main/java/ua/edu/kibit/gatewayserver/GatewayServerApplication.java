package ua.edu.kibit.gatewayserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class GatewayServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServerApplication.class, args);
    }

    @Bean
    public RouteLocator lmsRouteConfig(RouteLocatorBuilder routeLocatorBuilder) {
        return routeLocatorBuilder.routes()
                .route(p -> p
                        .path("/lms/profile/**")
                        .filters(f -> f.rewritePath("/lms/profile/(?<segment>.*)", "/${segment}"))
                        .uri("lb://profile"))
                .route(p -> p
                        .path("/lms/score/**")
                        .filters(f -> f.rewritePath("/lms/score/(?<segment>.*)", "/${segment}"))
                        .uri("lb://score"))
                .route(p -> p
                        .path("/lms/assessment/**")
                        .filters(f -> f.rewritePath("/lms/assessment/(?<segment>.*)", "/${segment}"))
                        .uri("lb://assessment"))
                .build();
    }

}
