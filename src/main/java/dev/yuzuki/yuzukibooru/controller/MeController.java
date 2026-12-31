package dev.yuzuki.yuzukibooru.controller;

import dev.yuzuki.yuzukibooru.datas.User;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;

@RestController
@RequestMapping("/me")
public class MeController {

    public record Me(boolean authorized, User user) { }

    public record MeDeleteResponse(int id, Date deleted_date) { }

    @GetMapping
    public Me get() {
        return null;
    }

    @PatchMapping
    public User patch() {
        return null;
    }

    @DeleteMapping
    public MeDeleteResponse delete() {
        return null;
    }
}
