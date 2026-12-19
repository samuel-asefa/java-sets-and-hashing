public record BookRecord(
        String title,
        String author,
        String language,
        int publishedYear,
        int salesInMillions,
        String genre
) {} // everything is declared as private final, automatically has getter methods (ex: title())
