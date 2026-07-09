package products_spring.api.services;

import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import products_spring.api.models.Command;
import products_spring.api.models.dto.ProductDto;

@Service
public class ProductCommandServiceimpl implements ProductCommandService {

    private final StreamBridge bridge;

    public ProductCommandServiceimpl(StreamBridge bridge) {
        this.bridge = bridge;
    }

    @Override
    public void sendCreate(ProductDto dto) {
        Command<ProductDto> cmd = new Command<>("CREATE", null, dto);
        boolean sent = this.bridge.send("command-out-0", cmd);

        if (!sent) {
            throw new RuntimeException("NO se pudo enviar el comando a kafka");
        }
    }
}
