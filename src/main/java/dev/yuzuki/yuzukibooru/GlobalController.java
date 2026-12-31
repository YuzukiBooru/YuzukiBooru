package dev.yuzuki.yuzukibooru;

import dev.yuzuki.yuzukibooru.datas.Tags;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GlobalController {


    @AllArgsConstructor
    public enum Rating {
        ALL("", "All"),
        GENERAL("g", "General"),
        SENSITIVE("s", "Sensitive"),
        EXPLICIT("e", "Explicit");

        private final String code;
        private final String label;
    }

    @Getter
    @AllArgsConstructor
    public enum Sort {
        DESCENDING("id_desc", "ID Decreasement"),
        INCREASING("id_inc", "ID Increasement");

        private final String code;
        private final String label;
    }

    @GetMapping("/")
    public YuzukiBooruApplication.ApplicationInformation root() {
        return YuzukiBooruApplication.APPLICATION_INFORMATION;
    }

    @GetMapping("/tags")
    public Tags tags(
            @RequestParam(
                    name = "q"
            ) String query
    ) {
        return null;
    }
}
