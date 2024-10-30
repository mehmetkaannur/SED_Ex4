package ic.doc;

import static ic.doc.BookSearchQueryBuilder.aQuery;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

import ic.doc.catalogues.Catalogue;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.jmock.Expectations;
import org.jmock.Mockery;
import org.junit.Test;

public class BookSearchQueryTest {

  private final Catalogue mockCatalogue = (catalogue) -> Arrays.asList(
      new Book("A Tale of Two Cities", "Charles Dickens", 1859),
      new Book("Pride and Prejudice", "Jane Austen", 1813),
      new Book("Pride and Prejudice", "Jane Austen", 1813),
      new Book("The Picture of Dorian Gray", "Oscar Wilde", 1890),
      new Book("Oliver Twist", "Charles Dickens", 1838),
      new Book("Frankenstein", "Mary Shelley", 1817),
      new Book("Brave New World", "Aldous Huxley", 1932),
      new Book("Lord of the Flies", "William Golding", 1954),
      new Book("Hamlet", "William Shakespeare", 1603),
      new Book("The Life and Opinions of Tristram Shandy, Gentleman", "Laurence Sterne", 1759)
  );

  @Test
  public void searchesForBooksInLibraryCatalogueByAuthorSurname() {

    List<Book> books = aQuery().withName2("dickens")
        .withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(2));
    assertTrue(books.get(0).matchesAuthor("dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueByAuthorFirstname() {

    List<Book> books = aQuery().withName1("Jane").withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(2));
    assertTrue(books.get(0).matchesAuthor("Austen"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueByTitle() {

    List<Book> books = aQuery().withTitle("Two Cities")
        .withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueBeforeGivenPublicationYear() {

    List<Book> books = aQuery().withDate2(1700).withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("Shakespeare"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueAfterGivenPublicationYear() {

    List<Book> books = aQuery().withDate1(1950).withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("Golding"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueWithCombinationOfParameters() {

    List<Book> books = aQuery().withName1("dickens")
        .withCatalogue(mockCatalogue).withDate2(1840).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("charles dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueWithCombinationOfTitleAndOtherParameters() {

    List<Book> books = aQuery().withTitle("of").withDate1(1800).withDate2(2000)
        .withCatalogue(mockCatalogue).build().execute();;

    assertThat(books.size(), is(3));
    assertTrue(books.get(0).matchesAuthor("charles dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueWithNonsensicalValues() {

    List<Book> books = aQuery().withTitle("Baloogaloo").withDate1(3000)
        .withCatalogue(mockCatalogue).build().execute();;

    assertThat(books.size(), is(0));
  }

}
