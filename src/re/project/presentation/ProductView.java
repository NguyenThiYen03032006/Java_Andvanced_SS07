package re.project.presentation;

import re.project.service.ProductService;
import re.project.service.impl.ProductServiceImpl;

public class ProductView {
    // goi toi service
    ProductService service = new ProductServiceImpl();

    public ProductView(ProductService service) {
        this.service = service;
    }

    public void showMainMenu(){};
}
