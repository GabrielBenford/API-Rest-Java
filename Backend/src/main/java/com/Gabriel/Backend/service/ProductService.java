package com.Gabriel.Backend.service;

import com.Gabriel.Backend.model.ProductsModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
   private static final AtomicLong contador= new AtomicLong(1);
   private static final List<ProductsModel> products= new ArrayList<>();

   public ProductService() {
       products.add(ProductsModel.builder()
               .id(contador.getAndIncrement())
               .name("Gabriel")
               .age(20)
               .degree("Computer Science").build());
       products.add(ProductsModel.builder()
                       .id(contador.getAndIncrement())
                       .name("Eva")
                       .age(21)
                       .degree("Digital Marketing").build());
       products.add(ProductsModel.builder()
                       .id(contador.getAndIncrement())
                       .name("Abu Helal")
                       .age(50)
                       .degree("Machine").build());
   }


    public List<ProductsModel>findAll(){
        return new ArrayList<>(products);
    }

    public List<ProductsModel> findSpecific(Long id) {
       return products.stream().filter(p->p.getId().equals(id)).toList();
    }

    public ProductsModel create(ProductsModel product){
       ProductsModel novo=ProductsModel.builder()
               .id(contador.getAndIncrement())
               .name(product.getName())
               .age(product.getAge())
               .degree(product.getDegree())
               .build();
       products.add(novo);
       return novo;
    }
    public ProductsModel update(ProductsModel product, Long id){
       ProductsModel existing=products.stream()
               .filter(p -> p.getId().equals(id))
               .findFirst()
               .orElseThrow(()-> new RuntimeException("Produto não encontrado"));
       ProductsModel updated= ProductsModel.builder()
               .id(id)
               .name(product.getName())
               .age(product.getAge())
               .degree(product.getDegree())
               .build();
       products.remove(existing);
       products.add(updated);
       return updated;
    }
    public void deleteProduct(Long id){
       products.removeIf(p->p.getId().equals(id));
    }
}

