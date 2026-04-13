package com.Gabriel.Backend.Controller;


import com.Gabriel.Backend.model.ProductsModel;
import com.Gabriel.Backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/products")
@RequiredArgsConstructor
public class ControllerProducts {

private final ProductService productService;

@GetMapping
@ResponseStatus(HttpStatus.OK)
    public List<ProductsModel> all(){
     return productService.findAll();}
@GetMapping  ("/{id}")
@ResponseStatus(HttpStatus.OK)
    public List<ProductsModel> specific(@PathVariable Long id){
    return productService.findSpecific(id);
}
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
    public ProductsModel create(@RequestBody ProductsModel product){
    return productService.create(product);}
@PutMapping("/{id}")
@ResponseStatus(HttpStatus.ACCEPTED)
    public ProductsModel update(@PathVariable Long id, @RequestBody ProductsModel product){
    return productService.update(product, id);}
@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
    productService.deleteProduct(id);
}

}
