package com.heima.app.gateway.filter;

import com.heima.utils.common.AppJwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/*
 * 全局过滤器
 * GatewayFilter：核心过滤逻辑接口
 * Ordered：控制多个过滤器的执行顺序
 * */
@Component
@Slf4j
public class AuthorizeFilter implements Ordered, GatewayFilter {

    /*
        1. 用户进入网关开始登陆，网关过滤器进行判断，如果是登录，则路由到后台管理微服务进行登录
        2. 用户登录成功，后台管理微服务签发JWT TOKEN信息返回给用户
        3. 用户再次进入网关开始访问，网关过滤器接收用户携带的TOKEN
        4. 网关过滤器解析TOKEN ，判断是否有权限，如果有，则放行，如果没有则返回未认证错误
     */

    /**
     *
     * @param exchange 代表当前 HTTP 请求和响应的上下文（包含 request、response、attributes 等）相当于传统中的 HttpServletRequest + HttpServletResponse 的组合
     * @param chain    过滤器链，调用 chain.filter(exchange) 表示“放行”到下一个过滤器或目标服务
     * @return 返回一个 已完成的 Mono，响应结果
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 获取请求和响应对象
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpResponse response = exchange.getResponse();
        // 获取请求路径判断是否登录
        if (request.getURI().getPath().contains("/login")) {
            // 放心
            return chain.filter(exchange);
        }
        // 获取 token 是否存在
        String token = request.getHeaders().getFirst("token");
        if (StringUtils.isBlank(token)) {
            // 未认证
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            return response.setComplete();
        }

        try {
            // 判断 token 是否正确
            Claims claimsBody = AppJwtUtil.getClaimsBody(token);
            // 校验是否过期 -1：有效，0：有效，1：过期，2：过期
            int s = AppJwtUtil.verifyToken(claimsBody);
            if (s == 1 || s == 2) {
                // 过期
                response.setStatusCode(HttpStatus.UNAUTHORIZED);
                return response.setComplete();
            }
        } catch (Exception e) {
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            log.error(e.getMessage());
            return response.setComplete();
        }
        //6.放行
        return chain.filter(exchange);
    }

    /**
     * 获取过滤器的执行顺序
     *
     * @return 值越小越先执行
     */
    @Override
    public int getOrder() {
        return 0;
    }
}
