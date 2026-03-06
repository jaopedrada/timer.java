import java.util.*;
public class Function2 {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Digite sua idade, para avaliar seu pedido de aposenta, depois tecle enter");
        Integer idade = inputScanner.nextInt();
        System.out.println("você esta " + validarAposentadoria(idade) + " para iniciar sua aposentadoria.");
    }
    public static String validarAposentadoria(Integer idade) {
        if (idade >=65) {
            return "apto";
        } else {
            return "inapto";
        }
    }
}
