public record BookRecordHashed(
        String title,
        String author,
        String language,
        int publishedYear,
        int salesInMillions,
        String genre
) {
    @Override
    public String toString() {
        return title + " by " + author;
    }

    @Override
    public int hashCode() {
        return title.hashCode() * author.hashCode() * language.hashCode();
    }
} // everything is declared as private final, automatically has getter methods (ex: title())
