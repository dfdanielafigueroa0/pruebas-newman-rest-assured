package cl.kibernumacademy.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.kibernumacademy.rest.model.Book;

public interface IBookRepository extends JpaRepository<Book, Long> {

}

