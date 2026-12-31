package dev.yuzuki.yuzukibooru.datas;

import java.util.List;

public record Posts(
        int total,
        List<ImagePreview> posts,
        boolean has_next
) {

}
