package agregador.main.dto;

public record NewsRequest(
        String title,
        String theme,
        String source,
        String text
) {
}
