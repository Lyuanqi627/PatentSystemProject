package com.patent.generator.runner;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.builder.CustomFile;
import com.baomidou.mybatisplus.generator.config.querys.MySqlQuery;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;
import com.patent.common.mybatis.base.BaseEntity;
import com.patent.common.mybatis.page.PageQuery;
import com.patent.common.mybatis.page.PageResult;
import com.patent.common.mybatis.service.BaseService;
import com.patent.common.mybatis.service.BaseServiceImpl;
import com.patent.generator.config.GeneratorProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * 代码生成器入口
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class GeneratorRunner implements ApplicationRunner {

    private final DataSource dataSource;
    private final GeneratorProperties props;

    @Override
    public void run(ApplicationArguments args) {
        log.info("========== 专利平台代码生成器启动 ==========");
        log.info("数据源: {}", dataSource);

        // 询问是否要生成
        System.out.println("是否启动代码生成? (Y/N): ");
        Scanner scanner = new Scanner(System.in);
        if (!"Y".equalsIgnoreCase(scanner.nextLine().trim())) {
            log.info("取消代码生成");
            return;
        }

        generate();
    }

    public void generate() {
        List<String> tables = getTables();

        FastAutoGenerator.create(dataSource)
                // 全局配置
                .globalConfig(builder -> {
                    builder.author(props.getAuthor())
                            .outputDir(props.getOutputDir())
                            .disableOpenDir()
                            .commentDate("yyyy-MM-dd")
                            .enableSwagger()
                            .build();
                })
                // 数据源配置
                .dataSourceConfig(builder -> {
                    builder.dbQuery(new MySqlQuery())
                            .schema("patent_platform");
                })
                // 包配置
                .packageConfig(builder -> {
                    builder.parent(props.getParentPackage())
                            .moduleName(props.getModuleName())
                            .entity("entity")
                            .mapper("mapper")
                            .service("service")
                            .serviceImpl("service.impl")
                            .controller("controller")
                            .xml("mapper.xml")
                            .pathInfo(Collections.singletonMap(
                                    OutputFile.xml, props.getOutputDir() + "/mapper"));
                })
                // 策略配置
                .strategyConfig(builder -> {
                    builder.addInclude(tables)
                            .addTablePrefix(props.getTablePrefix())

                            // Entity
                            .entityBuilder()
                            .superClass(BaseEntity.class)
                            .addSuperEntityColumns("id", "create_by", "create_time",
                                    "update_by", "update_time", "del_flag")
                            .enableLombok()
                            .enableChainModel()
                            .formatFileName("%sEntity")
                            .build();

                    builder
                            // Mapper
                            .mapperBuilder()
                            .enableMapperAnnotation()
                            .formatMapperFileName("%sMapper")
                            .formatXmlFileName("%sMapper")
                            .build();

                    // Service
                    builder.serviceBuilder()
                            .superServiceClass(BaseService.class)
                            .superServiceImplClass(BaseServiceImpl.class)
                            .formatServiceFileName("%sService")
                            .formatServiceImplFileName("%sServiceImpl")
                            .build();

                    // Controller (REST)
                    builder.controllerBuilder()
                            .enableRestStyle()
                            .enableHyphenStyle()
                            .formatFileName("%sController")
                            .build();
                })
                // 自定义模板
                .injectionConfig(builder -> {
                    // 分页查询 VO
                    builder.beforeOutputFile((tableInfo, objectMap) -> {
                        log.info("生成: {}", tableInfo.getEntityName());
                    });
                })
                .templateEngine(new VelocityTemplateEngine())
                .execute();

        log.info("========== 代码生成完成，输出目录: {} ==========", props.getOutputDir());
    }

    private List<String> getTables() {
        if (props.getIncludeTables() != null && !props.getIncludeTables().isEmpty()) {
            return props.getIncludeTables();
        }
        // 全量生成提示
        System.out.println("未配置 include-tables，将生成数据库全部表，是否继续? (Y/N): ");
        Scanner scanner = new Scanner(System.in);
        if (!"Y".equalsIgnoreCase(scanner.nextLine().trim())) {
            System.out.println("请输入要生成的表名（逗号分隔）:");
            String line = scanner.nextLine();
            return Arrays.asList(line.split(",\\s*"));
        }
        return Collections.emptyList(); // 空列表 = 全部
    }
}
