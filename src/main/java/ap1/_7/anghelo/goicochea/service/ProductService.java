package ap1._7.anghelo.goicochea.service;

import ap1._7.anghelo.goicochea.model.Product;
import ap1._7.anghelo.goicochea.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Flux<Product> findAll() {
        return repository.findAll();
    }

    public Mono<Product> findById(String id) {
        return repository.findById(id);
    }

    public Mono<Product> save(Product product) {
        return repository.save(product);
    }

    public Mono<Product> update(String id, Product product) {
        return repository.findById(id)
                .flatMap(existingProduct -> {
                    product.setId(id);
                    return repository.save(product);
                });
    }

    public Mono<Void> delete(String id) {
        return repository.deleteById(id);
    }
}