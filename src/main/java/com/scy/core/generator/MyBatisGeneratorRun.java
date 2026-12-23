package com.scy.core.generator;

import org.mybatis.generator.api.MyBatisGenerator;
import org.mybatis.generator.config.Configuration;
import org.mybatis.generator.config.xml.ConfigurationParser;
import org.mybatis.generator.internal.DefaultShellCallback;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * MyBatisGeneratorRun
 *
 * @author shichunyang
 * Created by shichunyang on 2020/9/10.
 */
public class MyBatisGeneratorRun {

    public static void main(String[] args) throws Throwable {
        List<String> warnings = new ArrayList<>();
        Configuration configuration = loadConfiguration(new ConfigurationParser(warnings));
        // 表结构变更后默认更新原 Java 文件，与 Maven 插件保持一致。
        boolean overwrite = Boolean.parseBoolean(System.getProperty("mybatis.generator.overwrite", "true"));
        DefaultShellCallback defaultShellCallback = new DefaultShellCallback(overwrite);
        MyBatisGenerator myBatisGenerator = new MyBatisGenerator(configuration, defaultShellCallback, warnings);
        myBatisGenerator.generate(null);
        warnings.forEach(System.err::println);
    }

    private static Configuration loadConfiguration(ConfigurationParser parser) throws Exception {
        String configFile = System.getProperty("mybatis.generator.configurationFile");
        if (configFile != null) {
            return parser.parseConfiguration(new File(configFile));
        }
        try (InputStream config = MyBatisGeneratorRun.class.getResourceAsStream("/generatorConfig.xml")) {
            if (config == null) {
                throw new FileNotFoundException("请提供 classpath:/generatorConfig.xml 或指定 -Dmybatis.generator.configurationFile=配置文件路径");
            }
            return parser.parseConfiguration(config);
        }
    }
}
