package com.netbar.admin;

import org.mybatis.spring.annotation.MapperScan; // 必须导入这个包
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 核心新增：扫描 mapper 子包下的所有Mapper接口
@MapperScan("com.netbar.admin.mapper")
@SpringBootApplication
public class HouduanApplication {

	public static void main(String[] args) {
		SpringApplication.run(HouduanApplication.class, args);
	}

}