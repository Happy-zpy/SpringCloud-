package com.atguigu.cloud.mygateway;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cloud.gateway.handler.predicate.AbstractRoutePredicateFactory;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ServerWebExchange;


import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * author zpy
 * 2026/3/13
 */
@Component
public class MyRoutePredicateFactory extends AbstractRoutePredicateFactory<MyRoutePredicateFactory.config> {

    @Override
    public List<String> shortcutFieldOrder(){
        return Collections.singletonList("userType");
    }

    @Override
    public Predicate<ServerWebExchange> apply(config config) {
        return serverWebExchange -> {
            String userType = serverWebExchange.getRequest().getQueryParams().getFirst("userType");
                if (userType == null) {
                    return false;
                }
                if (userType.equalsIgnoreCase(config.getUserType())) {
                    return true;
                }
                return false;
        };
//        return new Predicate<ServerWebExchange>() {
//
//            @Override
//            public boolean test(ServerWebExchange serverWebExchange) {
//                String userType = serverWebExchange.getRequest().getQueryParams().getFirst("userType");
//                if (userType == null) {
//                    return false;
//                }
//                if (userType.equalsIgnoreCase(config.getUserType())) {
//                    return true;
//                }
//                return false;
//            }
//        };
    }

    @Validated
    public static class config{

        @Setter
        @Getter
        @NotEmpty
        String userType;
    }

    public MyRoutePredicateFactory() {
        super(MyRoutePredicateFactory.config.class);
    }


}
