package com.example.caching;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Primary 
public class BookRepositoryProxy implements BookRepository {

    private static final Logger logger = LoggerFactory.getLogger(BookRepositoryProxy.class);
    
    private final SimpleBookRepository realRepository;
    
    private final Map<String, Book> cache = new HashMap<>();

    public BookRepositoryProxy(SimpleBookRepository realRepository) {
        this.realRepository = realRepository;
    }

    @Override
    public Book getByIsbn(String isbn) {
        if (cache.containsKey(isbn)) {
            logger.info("--> [PROXY] Recuperando de la caché manual el ISBN: " + isbn);
            return cache.get(isbn);
        }

        logger.info("--> [PROXY] Libro no encontrado. Yendo a la base de datos para: " + isbn);
        Book book = realRepository.getByIsbn(isbn);


        cache.put(isbn, book);

        return book;
    }
}