package cl.kibernumacademy.rest.test;

import java.util.List;
import java.util.Map;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import cl.kibernumacademy.rest.client.BooksClient;
import cl.kibernumacademy.rest.model.BookRest;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

// Indicar el orden de ejecución segun @Order
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookCrudTest {
  
  private static BooksClient client;
  private static int createdId;

  @BeforeAll
  static void setup() {
    client = new BooksClient();
  }

  @Test
  @Order(1)
  @DisplayName("GET /api/books - lista todos los books")
  void listBooks_ok() {
    Response response = client.listBooks();
    JsonPath json = response.jsonPath(); // Convertir el body a jsonpath para poder navegarlo facilmente
    List<Map<String, Object>> books  = json.getList("$");
    Assertions.assertThat(books).as("La lista de books no debe ser vacia").isNotEmpty();
    Assertions.assertThat(response.getHeader("Content-Type")).contains("application/json");
  }

  @Test
  @Order(2)
  @DisplayName("GET /api/books/{id} - obtiene un book existente")
  void getBook_ok() {
    Response response = client.getBook(1);
    JsonPath json = response.jsonPath();
    Assertions.assertThat(json.getInt("id")).isEqualTo(1);
    Assertions.assertThat(json.getString("title")).isNotBlank();

  }


  @Test
  @Order(3)
  @DisplayName("POST /api/books - crear un book")
  void createBook_created() {

    String title = "Aprendiendo Testing con Java";
    String author = "Juan Lobos";
    String isbn = "ABC123";
    BookRest payload = new BookRest(title, author, isbn);
  
    Response response = client.createBook(payload);
    JsonPath json = response.jsonPath();
    createdId = json.getInt("id");
    Assertions.assertThat(createdId).isNotNull();
    Assertions.assertThat(json.getString("title")).isEqualTo(title);
    Assertions.assertThat(json.getString("author")).isEqualTo(author);
    Assertions.assertThat(json.getString("isbn")).isEqualTo(isbn);
  }

  @Test
  @Order(4)
  @DisplayName("PUT /api/books/{id} - actualiza un book")
  void updatedBook_ok() {

    int idToUpdate = 1;

    String title = "Aprendiendo testing";
    String author = "Luis Luna";
    String isbn = "ABC1234";
    BookRest updatedBook = new BookRest(title, author, isbn);
  
    Response response = client.updatedBook(idToUpdate, updatedBook);
    JsonPath json = response.jsonPath();
 
    Assertions.assertThat(json.getString("title")).isEqualTo(title);
    Assertions.assertThat(json.getString("author")).isEqualTo(author);
    Assertions.assertThat(json.getString("isbn")).isEqualTo(isbn);
  }


  @Test
  @Order(5)
  @DisplayName("DELETE /api/books/{id} - elimina un book")
  void deleteBook_ok() {
    int idToDelete = (createdId > 0) ? createdId: 1;
    Response response = client.deleteBook(idToDelete);
    int status = response.statusCode();
    Assertions.assertThat(status).isIn(200, 204);
  }




  
}
