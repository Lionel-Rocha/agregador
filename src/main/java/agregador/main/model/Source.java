package agregador.main.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

public class Source {
    @Getter
    private UUID sourceId;

    @Getter @Setter
    private String name;

    @Getter @Setter
    private String rssLink;

    public Source (String name, String rssLink){
        this.sourceId = UUID.randomUUID();
        this.name = name;
        this.rssLink = rssLink;
    }


}
