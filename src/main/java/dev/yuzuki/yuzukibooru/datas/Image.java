package dev.yuzuki.yuzukibooru.datas;

import java.sql.Date;

public record Image(
        ImagePreview preview,
        int uploader_id,
        String uploader_handle,
        String uploader_display_name,
        Date created_at,
        Date updated_at,
        String source
) {
}
