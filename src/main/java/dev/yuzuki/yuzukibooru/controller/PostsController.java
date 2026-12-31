package dev.yuzuki.yuzukibooru.controller;

import dev.yuzuki.yuzukibooru.GlobalController;
import dev.yuzuki.yuzukibooru.datas.Image;
import dev.yuzuki.yuzukibooru.datas.Posts;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
public class PostsController {

    @GetMapping
    public Posts posts(
            @RequestParam(
                    required = false,
                    defaultValue = ""
            ) String tags,
            @RequestParam(required = false) long before_id,
            @RequestParam(required = false) long after_id,
            @RequestParam(
                    required = false,
                    defaultValue = "100"
            ) int limit,
            @RequestParam(
                    required = false,
                    defaultValue = "DESCENDING"
            ) GlobalController.Sort sort,
            @RequestParam(
                    required = false,
                    defaultValue = "ALL"
            ) GlobalController.Rating rating
    ) {
        return null;
    }

    @GetMapping("/{image_id}")
    public Image image(@PathVariable("image_id") long image_id) {
        return null;
    }
}
