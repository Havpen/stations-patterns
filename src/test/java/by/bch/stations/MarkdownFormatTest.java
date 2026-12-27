package by.bch.stations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.junit.jupiter.api.Test;

class MarkdownFormatTest {
    @Test
    void markdownFormat() {
        List<Station> stations = List.of(new Station("Речица", StationType.FREIGHT, 8));
        assertEquals("- Речица (8 путей)\n", new ReportPrinter().print(stations, "markdown"));
    }
}
