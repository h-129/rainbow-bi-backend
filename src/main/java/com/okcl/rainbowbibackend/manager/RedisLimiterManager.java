package com.okcl.rainbowbibackend.manager;

import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.exception.BusinessException;
import jakarta.annotation.Resource;
import org.redisson.api.RRateLimiter;
import org.redisson.api.RateIntervalUnit;
import org.redisson.api.RateType;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Component;

/**
 * 专门为限流服务提供 (提供了通用能力)
 */
@Component
public class RedisLimiterManager {
    @Resource
    private RedissonClient redissonClient;

    /**
     * 执行限流操作
     * 该方法使用Redisson的分布式限流器对指定key进行限流控制，限制为每秒最多2个请求
     *
     * @param key 限流器的唯一标识键，用于区分不同的限流对象
     * @throws BusinessException 当请求超过限流阈值时抛出业务异常，错误码为TOO_MANY_REQUEST
     */
    public void doRateLimit(String key) {

        RRateLimiter rateLimiter = redissonClient.getRateLimiter(key);
        // 设置限流规则：整体限流类型，每秒最多2个令牌，时间窗口为1秒
        rateLimiter.trySetRate(RateType.OVERALL, 2, 1, RateIntervalUnit.SECONDS);
        //每次需要1个令牌
        boolean b = rateLimiter.tryAcquire(1);
        if (!b) {
            throw new BusinessException(ErrorCode.TOO_MANY_REQUEST);
        }
    }

}
