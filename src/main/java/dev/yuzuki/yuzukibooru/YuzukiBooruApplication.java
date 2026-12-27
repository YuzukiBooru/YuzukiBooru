package dev.yuzuki.yuzukibooru;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@SpringBootApplication
public class YuzukiBooruApplication {

    public static void main(String[] args) {
        SpringApplication.run(YuzukiBooruApplication.class, args);
    }

}
