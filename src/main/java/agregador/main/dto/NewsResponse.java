package agregador.main.dto;

import agregador.main.model.News;
import agregador.main.model.Source;
import agregador.main.model.Theme;

import java.time.LocalDateTime;
import java.util.UUID;

public record NewsResponse(
        UUID newsId,
        String title,
        String theme,
        String source,
        LocalDateTime dateTime,
        String text
) {
    public static NewsResponse from (News news){
        return new NewsResponse(news.getNewsId(),news.getTitle(),news.getTheme().toString(),news.getSource().toString(),news.getDateTime(),news.getText());
    }
}
