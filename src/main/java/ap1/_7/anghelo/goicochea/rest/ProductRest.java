package ap1._7.anghelo.goicochea.rest;

import ap1._7.anghelo.goicochea.model.Product;
import ap1._7.anghelo.goicochea.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Product Management", description = "Operaciones CRUD para la gestión de productos")
public class ProductRest {

    @Autowired
    private ProductService service;

    @GetMapping
    @Operation(summary = "Listar todos los productos", description = "Obtiene la lista completa de productos desde Atlas")
    public Flux<Product> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID", description = "Busca un producto específico por su identificador único")
    public Mono<Product> findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear nuevo producto", description = "Registra un producto con sus 8 campos en la base de datos")
    public Mono<Product> save(@RequestBody Product product) {
        return service.save(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto existente", description = "Modifica los datos de un producto basándose en su ID")
    public Mono<Product> update(@PathVariable String id, @RequestBody Product product) {
        return service.update(id, product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar producto", description = "Borra definitivamente un producto de la colección")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
}