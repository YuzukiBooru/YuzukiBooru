package dev.yuzuki.arisbooru;

import org.springframework.boot.SpringApplication;

public class TestArisBooruApplication {

    public static void main(String[] args) {
        SpringApplication.from(ArisBooruApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
