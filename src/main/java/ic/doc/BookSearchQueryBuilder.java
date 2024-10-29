package ic.doc;

import ic.doc.catalogues.Catalogue;

public class BookSearchQueryBuilder {

  private String name1;
  private String name2;
  private String title;
  private Integer date1;
  private Integer date2;
  private Catalogue catalogue;

  private BookSearchQueryBuilder() {}

  public static BookSearchQueryBuilder aQuery() {
    return new BookSearchQueryBuilder();
  }

  public BookSearchQueryBuilder withName1(String name1) {
    this.name1 = name1;
    return this;
  }

  public BookSearchQueryBuilder withName2(String name2) {
    this.name2 = name2;
    return this;
  }

  public BookSearchQueryBuilder withTitle(String title) {
    this.title = title;
    return this;
  }

  public BookSearchQueryBuilder withDate1(Integer date1) {
    this.date1 = date1;
    return this;
  }

  public BookSearchQueryBuilder withDate2(Integer date2) {
    this.date2 = date2;
    return this;
  }

  public BookSearchQueryBuilder withCatalogue(Catalogue catalogue) {
    this.catalogue = catalogue;
    return this;
  }

  public BookSearchQuery build() {
    BookSearchQuery query = new BookSearchQuery(name1, name2, title, date1, date2, catalogue);
    return query;
  }

}
