package re.project;

import re.project.presentation.ProductView;
import re.project.service.ProductService;
import re.project.service.impl.ProductServiceImpl;

public class MainApplication {
    public static void main(String[] args) {
        // QL san pham
        ProductView productView=new ProductView(new ProductServiceImpl());
        productView.showMainMenu();
    }
}
