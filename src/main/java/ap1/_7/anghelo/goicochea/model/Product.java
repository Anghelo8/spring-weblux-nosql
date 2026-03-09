package ap1._7.anghelo.goicochea.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "products")
@Schema(description = "Entidad que representa un producto en el sistema")
public class Product {
    @Id
    @Schema(description = "ID único de MongoDB", example = "64f1a2...")
    private String id;

    @Schema(description = "Nombre del producto", example = "Smartphone Pro")
    private String name;

    @Schema(description = "Descripción técnica", example = "Pantalla OLED 6.7 pulgadas")
    private String description;

    @Schema(description = "Categoría", example = "Mobile")
    private String category;

    @Schema(description = "Precio de venta", example = "999.99")
    private Double price;

    @Schema(description = "Stock disponible", example = "25")
    private Integer stock;

    @Schema(description = "Marca comercial", example = "BrandX")
    private String brand;

    @Schema(description = "Estado actual", example = "Active")
    private String status;
}