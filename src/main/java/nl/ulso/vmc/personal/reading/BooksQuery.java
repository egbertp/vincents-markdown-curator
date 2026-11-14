package nl.ulso.vmc.personal.reading;

import jakarta.inject.Inject;
import nl.ulso.curator.change.Changelog;
import nl.ulso.curator.query.*;

import java.util.Map;

import static nl.ulso.curator.change.Change.isPayloadType;
import static nl.ulso.curator.query.QueryResult.unorderedList;

public class BooksQuery
    implements Query
{
    private final Library library;

    @Inject
    public BooksQuery(Library library)
    {
        this.library = library;
    }

    @Override
    public String name()
    {
        return "books";
    }

    @Override
    public String description()
    {
        return "Lists all books written by an author";
    }

    @Override
    public Map<String, String> supportedConfiguration()
    {
        return Map.of("author", "Author to list books for, defaults to the current document");
    }

    @Override
    public boolean isImpactedBy(Changelog changelog, QueryDefinition definition)
    {
        return changelog.changes()
            .anyMatch(isPayloadType(Author.class).and(change ->
                change.as(Author.class).value().name().equals(definition.document().name())
            ));
    }

    @Override
    public QueryResult run(QueryDefinition definition)
    {
        var author = definition.configuration()
            .string("author", definition.document().name());
        return unorderedList(
            library.booksFor(author).stream().map(book -> book.document().link()).toList());
    }
}
