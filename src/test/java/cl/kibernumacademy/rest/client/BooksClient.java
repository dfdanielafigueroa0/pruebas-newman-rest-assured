package cl.kibernumacademy.rest.client;

import cl.kibernumacademy.rest.config.Specs;
import cl.kibernumacademy.rest.model.BookRest;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

// Clase que agrupa métodos para llamar a endpoints relacionados con "books"
public class BooksClient {

  // Listar todos los books
  public Response listBooks() {
    return given()
        .spec(Specs.request())
        .when()
        .get("/api/books")
        .then()
        .spec(Specs.ok200())
        .extract().response();

  }

  // Obtener el detalle de un books por su id

  public Response getBook(int id) {
    return given() // Iniciar la construccion de la petición
        .spec(Specs.request()) // Aplica la configuración baseUri, headers, content-type
        .when() // Indicamos que a continuación vamos ejecutar metodos http (get,post,put,delete)
        .get("/api/books/{id}", id) // Realiza un GET hacia la ruta /books https://localhost:8080/api/books
         // y enviando el id como path variable
         // Equivalente a /api/books?id=1 (query param)
         // Equivalente a /api/books/1 (path variable)
         // En este caso {id} es un placeholder que será reemplazado por el valor de la variable id
         // que se pasa como segundo argumento del método get
        .then() // Inicia el proceso para validaciones sobre response que nos otorga el server (jsonplaceholder)
        .spec(Specs.ok200()) // Esperamos el codigo 200
        .extract().response(); // Extrae y devuelve la response para que nuestros test la puedan utilizar
  }

  // Crear un Books

  public Response createBook(BookRest payload) {
    return given()
        .spec(Specs.request())
        .body(payload)
        .when()
        .post("/api/books")
        .then()
        .spec(Specs.created201())
        .extract().response();
  }

  // Actualizar un Books

  public Response updatedBook(int id, BookRest payload) {
    return given()
        .spec(Specs.request())
        .body(payload)
        .when()
        .put("/api/books/{id}", id)
        .then()
        .spec(Specs.ok200())
        .extract().response();
  }

  // Eliminar un Books

  public Response deleteBook(int id) {
    return given()
        .spec(Specs.request())
        .when()
        .delete("/api/books/{id}", id)
        .then()
        .spec(Specs.ok200())
        .extract().response();
  }
}
