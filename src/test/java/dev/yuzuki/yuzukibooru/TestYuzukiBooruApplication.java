package dev.yuzuki.yuzukibooru;

import org.springframework.boot.SpringApplication;

public class TestYuzukiBooruApplication {

    public static void main(String[] args) {
        SpringApplication.from(YuzukiBooruApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
