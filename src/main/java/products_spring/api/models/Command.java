package products_spring.api.models;

public record Command<T>(String type, Long id, T body) {
    
}
