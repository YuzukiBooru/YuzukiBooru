package dev.yuzuki.yuzukibooru.datas;

import java.sql.Date;

public record User(
        long id,
        String handle,
        String display_name,
        Date created_at,
        Date updated_at,
        String icon
) {
}
