package dev.yuzuki.yuzukibooru.controller;

import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/key")
public class KeyController {

    //
    //   GET BODY AND RESPONSE
    //

    private record KeyMap(String name, String id) { }

    public record KeyGetResponse(
            List<KeyMap> keys
    ) {}

    //
    //   POST BODY AND RESPONSE
    //

    public record KeyCreateBody(
            String name,
            List<String> permissions
    ) { }

    public record KeyCreateResponse(
            String id,
            String key
    ) { }

    //
    //   DELETE BODY AND RESPONSE
    //

    public record KeyDeleteBody(
            String id
    ) { }

    public record KeyDeleteResponse(
            String id,
            Date deleted_time
    ) { }

    @GetMapping
    public KeyGetResponse get() {
        return null;
    }

    @PostMapping
    public KeyCreateResponse post(@RequestBody KeyCreateBody body) {
        return null;
    }

    @DeleteMapping
    public KeyDeleteResponse delete(@RequestBody KeyDeleteBody body) {
        return null;
    }
}
