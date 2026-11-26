import java.util.Scanner;

public class CalculatorSwitch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan angka pertama: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Masukkan angka kedua: ");
        double num2 = scanner.nextDouble();
        
        System.out.print("Masukkan operator (*, +, /, %, -): ");
        char operator = scanner.next().charAt(0);
        
        double result = 0;
        boolean valid = true;
        
        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/': 
                if (num2 != 0) result = num1 / num2; 
                else { System.out.println("Error: Pembagian dengan nol!"); valid = false; }
                break;
            case '%': 
                if (num2 != 0) result = num1 % num2; 
                else { System.out.println("Error: Modulo dengan nol!"); valid = false; }
                break;
            default:
                System.out.println("Error: Operator tidak valid!");
                valid = false;
        }
        
        if (valid) {
            System.out.println("Hasil: " + result);
        }
        scanner.close();
    }
}