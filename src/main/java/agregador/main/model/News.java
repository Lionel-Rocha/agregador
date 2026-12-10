package agregador.main.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

public class News {
    @Getter
    private UUID newsId;
    @Getter @Setter
    private String title;
    @Getter @Setter
    private Theme theme;
    @Getter @Setter
    private Source source;
    @Getter @Setter
    private LocalDateTime dateTime;
    @Getter @Setter
    private String text;

    public News (String title, Theme theme, Source source, String text){
        this.newsId = UUID.randomUUID();
        this.title = title;
        this.theme = theme;
        this.source = source;
        this.text = text;
        this.dateTime = LocalDateTime.now();
    }


}
