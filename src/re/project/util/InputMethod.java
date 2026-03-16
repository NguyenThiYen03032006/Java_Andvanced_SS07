package re.project.util;

import re.project.model.Product;
import re.project.validate.InputValidator;

import java.util.Scanner;

public class InputMethod {
    // nhap chuoi ko ddc trong
    public static  String inputString(){
        do{
            Product.printInfo();
            String value=input().next();
            if(InputValidator.isBlank(value)){
                Printer.printError("Ko dc de trong");
            }else {
                return value;
            }
        }while (false);
        return input().nextLine();
    };

    private static Scanner input(){
        return new Scanner(System.in);
    }
}
