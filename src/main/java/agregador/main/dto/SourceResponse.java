package agregador.main.dto;

import agregador.main.model.Source;

import java.util.UUID;

public record SourceResponse(
        UUID sourceId,
        String name,
        String rssLink
) {
    public static SourceResponse from(Source source){
        return new SourceResponse(
                source.getSourceId(),
                source.getName(),
                source.getRssLink()
        );
    }
}
