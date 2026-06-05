import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RomanoParaInt {

    public static int AlgarismoRomanoParaInteiro(String s) {
        Map<Character, Integer> valores = new HashMap<>();

        valores.put('I', 1);
        valores.put('V', 5);
        valores.put('X', 10);
        valores.put('L', 50);
        valores.put('C', 100);
        valores.put('D', 500);
        valores.put('M', 1000);

        int resultado = 0;

        for (int i = 0; i < s.length(); i++) {
            int valorAtual = valores.get(s.charAt(i));

            if (i < s.length() - 1) {
                int proximoValor = valores.get(s.charAt(i + 1));

                if (valorAtual < proximoValor) {
                    resultado -= valorAtual;
                } else {
                    resultado += valorAtual;
                }
            } else {
                resultado += valorAtual;
            }
        }

        return resultado;
    }

    public static void main(String[] args) {

        if (args.length > 0) {
            String algarismos = String.join("", args);
            int valor = AlgarismoRomanoParaInteiro(algarismos);
            System.out.println(valor);
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine().toUpperCase();

        int valor = AlgarismoRomanoParaInteiro(algarismos);

        System.out.println(valor);

        sc.close();
    }
}