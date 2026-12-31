package dev.yuzuki.yuzukibooru.datas;

import dev.yuzuki.yuzukibooru.GlobalController;

import java.util.List;

public record ImagePreview(
        int id,
        List<String> tags,
        String thumbnail,
        int thumbnail_width,
        int thumbnail_height,
        String preview,
        int preview_width,
        int preview_height,
        String raw,
        int raw_width,
        int raw_height,
        GlobalController.Rating rating
        ) {

}
