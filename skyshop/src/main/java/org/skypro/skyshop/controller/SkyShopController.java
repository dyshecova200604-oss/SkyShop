
package org.skypro.skyshop.controller;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.exception.ShopError;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.BasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/shop")
public class SkyShopController {
    private final SearchService searchService;
    private final StorageService storageService;
    private final BasketService basketService;
@Autowired
    public SkyShopController (StorageService storageService,
                              SearchService searchService,
                              BasketService basketService ) {
        this.searchService = searchService;
        this.storageService = storageService;
        this.basketService = basketService;
    }

    @GetMapping("/search")
    public Collection<SearchResult> search(@RequestParam String pattern) {
        return (Collection<SearchResult>) searchService.search(pattern);
    }

    @GetMapping("/products")
    public Collection<Product> getAllProducts() {
        return storageService.getAllProducts();
    }

    // Метод для получения всех статей
    @GetMapping("/articles")
    public Collection<Article> getAllArticles() {
        return storageService.getAllArticles();
    }
    @GetMapping("/basket/{id}")
    public String addProduct(@PathVariable("id") UUID id) throws IllegalAccessException {
       basketService.addProduct(id);
       return "Продукт добавлен";
    }
    @GetMapping("/basket")
    public UserBasket getUserBasket(){
        return basketService.getUserBasket();
    }
    @ControllerAdvice
    public class GlobalExceptionHandler {
        @ExceptionHandler(NoSuchProductException.class)
        public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException ex) {
            ShopError error = new ShopError("PRODUCT_NOT_FOUND", ex.getMessage());
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }
    }
}