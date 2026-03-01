package com.javaexpress.config;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;

@Configuration
@EnableCaching
public class CacheConfig {

	@Bean
	LettuceConnectionFactory redisConnectionFactory() {
		return new LettuceConnectionFactory();
	}
	
	@Bean
	RedisCacheConfiguration redisCacheConfiguration() {
		RedisSerializer<Object> serializer = new GenericJackson2JsonRedisSerializer();
		return RedisCacheConfiguration.defaultCacheConfig()
				.serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(serializer))
				.entryTtl(Duration.ofMinutes(2)).disableCachingNullValues();
	}
	
	@Bean
	RedisCacheManager cacheManager(LettuceConnectionFactory connectionFactory) {
		Map<String, RedisCacheConfiguration> configs = new HashMap<>();
		configs.put("PRODUCT_CACHE", redisCacheConfiguration().entryTtl(Duration.ofMinutes(1)));
		configs.put("productLists", redisCacheConfiguration().entryTtl(Duration.ofMinutes(2)));

		return RedisCacheManager.builder(connectionFactory)
	            .cacheDefaults(redisCacheConfiguration())
	            .withInitialCacheConfigurations(configs)
	            .build();
	}


}
