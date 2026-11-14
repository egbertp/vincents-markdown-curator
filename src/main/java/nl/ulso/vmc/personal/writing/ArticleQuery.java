package nl.ulso.vmc.personal.writing;

import jakarta.inject.Inject;
import nl.ulso.curator.change.Changelog;
import nl.ulso.curator.query.*;

import java.util.*;

import static java.util.Comparator.reverseOrder;
import static nl.ulso.curator.query.QueryResult.table;

final class ArticleQuery
    implements Query
{
    private final ArticleRepository articleRepository;

    @Inject
    ArticleQuery(ArticleRepository articleRepository)
    {
        this.articleRepository = articleRepository;
    }

    @Override
    public String name()
    {
        return "articles";
    }

    @Override
    public String description()
    {
        return "Generates an overview of all articles as a table, reverse ordered on date";
    }

    @Override
    public Map<String, String> supportedConfiguration()
    {
        return Collections.emptyMap();
    }

    @Override
    public boolean isImpactedBy(Changelog changelog, QueryDefinition definition)
    {
        return changelog.changesFor(Article.class).findAny().isPresent();
    }

    @Override
    public QueryResult run(QueryDefinition definition)
    {
        return table(
            List.of("Date", "Title"),
            articleRepository.articles()
                .sorted(reverseOrder())
                .map(article -> Map.of(
                    "Date", article.dateLink(),
                    "Title", article.link()
                ))
                .toList()
        );
    }
}
