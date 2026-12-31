package dev.yuzuki.yuzukibooru.datas;

import java.util.List;

public record Tags(List<Tag> tags) {
    public record Tag(String tag, int count) {

    }
}
