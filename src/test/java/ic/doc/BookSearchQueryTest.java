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

  private final Mockery context = new Mockery();
  private final Catalogue mockCatalogue = context.mock(Catalogue.class);

  @Test
  public void searchesForBooksInLibraryCatalogueByAuthorSurname() {

    Book book1 = new Book("A Tale of Two Cities", "Charles Dickens", 1859);
    Book book2 = new Book("Oliver Twist", "Charles Dickens", 1838);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("dickens");
      will(returnValue(Arrays.asList(book1, book2)));
    }});

    List<Book> books = aQuery().withName2("dickens")
        .withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(2));
    assertTrue(books.get(0).matchesAuthor("dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueByAuthorFirstname() {

    Book book1 = new Book("Pride and Prejudice", "Jane Austen", 1813);
    Book book2 = new Book("Pride and Prejudice", "Jane Austen", 1813);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("Jane");
      will(returnValue(Arrays.asList(book1, book2)));
    }});

    List<Book> books = aQuery().withName1("Jane").withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(2));
    assertTrue(books.get(0).matchesAuthor("Austen"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueByTitle() {

    Book book = new Book("A Tale of Two Cities", "Charles Dickens", 1859);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("Two Cities");
      will(returnValue(Collections.singletonList(book)));
    }});

    List<Book> books = aQuery().withTitle("Two Cities")
        .withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueBeforeGivenPublicationYear() {

    Book book = new Book("Hamlet", "William Shakespeare", 1603);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("1600");
      will(returnValue(Collections.singletonList(book)));
    }});

    List<Book> books = aQuery().withDate2(1700).withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("Shakespeare"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueAfterGivenPublicationYear() {

    Book book = new Book("Lord of the Flies", "William Golding", 1954);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("1950");
      will(returnValue(Collections.singletonList(book)));
    }});

    List<Book> books = aQuery().withDate1(1950).withCatalogue(mockCatalogue).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("Golding"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueWithCombinationOfParameters() {

    Book book = new Book("Oliver Twist", "Charles Dickens", 1838);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("dickens");
      will(returnValue(Collections.singletonList(book)));
    }});

    List<Book> books = aQuery().withName1("dickens")
        .withCatalogue(mockCatalogue).withDate2(1840).build().execute();

    assertThat(books.size(), is(1));
    assertTrue(books.get(0).matchesAuthor("charles dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueWithCombinationOfTitleAndOtherParameters() {

    Book book1 = new Book("A Tale of Two Cities", "Charles Dickens", 1859);
    Book book2 = new Book("The Life and Opinions of Tristram Shandy, Gentleman",
        "Laurence Sterne", 1759);
    Book book3 = new Book("The Picture of Dorian Gray", "Oscar Wilde", 1890);

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("of");
      will(returnValue(Arrays.asList(book1, book2, book3)));
    }});

    List<Book> books = aQuery().withTitle("of").withDate1(1800).withDate2(2000)
        .withCatalogue(mockCatalogue).build().execute();;

    assertThat(books.size(), is(3));
    assertTrue(books.get(0).matchesAuthor("charles dickens"));
  }

  @Test
  public void searchesForBooksInLibraryCatalogueWithNonsensicalValues() {

    context.checking(new Expectations() {{
      oneOf(mockCatalogue).searchFor("Baloogaloo");
      will(returnValue(Collections.emptyList()));
    }});

    List<Book> books = aQuery().withTitle("Baloogaloo").withDate1(3000)
        .withCatalogue(mockCatalogue).build().execute();;

    assertThat(books.size(), is(0));
  }


}
