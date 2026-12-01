package com.westminster.class_practice.demo.productapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Products")
public class Productcontroller{

    private final ProductService productService;

    public Productcontroller(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping("/")
    public List<Product> all() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Product> getById(@PathVariable int id) {
        /***
         try {
         Product product = productService.getProductById(id);
         return ResponseEntity.ok(product);
         }catch (Exception ex){
         return ResponseEntity
         .status(HttpStatus.NOT_FOUND)
         .body(new ErrorResponse(
         ex.getMessage(), HttpStatus.NOT_FOUND.value()
         ));
         }
         ***/
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public Product add(@RequestBody CreateProductRequest productRequest) {
        return productService.addProduct(productRequest);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Product> update(
            @PathVariable int id,
            @RequestBody UpdateProductRequest request
    ) {
        return ResponseEntity.ok(
                productService.update(id, request)
        );
    }



//    @GetMapping("/all-single")
//    public Map<String, Object> allSingleInstance() {
//        List<Product> productList = new ArrayList<>();
//        int id = 123;
//        Product product = new Product(id, "Product-" + id, 20, true, 199.99);
//        for (int index = 0; index <= 4; index++) {
//            id += index;
//            productList.add(product);
//
//            product.setId(id + index);
//            product.setName("Product " + index);
//            product.setInStock(id % 2 == 0);
//        }
//
//        return Map.of(
//                "Total Instance Count", Product.getInstanceCount(),
//                "Total Products", productList
//        );
//    }

    @GetMapping("/inherited")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> inherited() {
        return productService.addGetInheritedProduct();
    }


    @GetMapping("/override")
    public List<String> override() {
        productService.addGetInheritedProduct();
        List<String> overrideList = new ArrayList<>();
        productService.getAllProducts().forEach(product -> {
            overrideList.add(product.getSummary());
        });
        return overrideList;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        productService.deleteProduct(id);
    }

    @GetMapping("/getDiscountedProducts")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> applyDiscount() {
        List<Product> products = productService.addGetInheritedProduct();
        productService.applyDiscounts(products);
        return productService.getDiscountedProducts();
    }

}

