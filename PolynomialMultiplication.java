import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;


public class PolynomialMultiplication {

    private static final BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
 System.out.println("Множення многочленів A(x) * B(x)");
        System.out.println("Коефіцієнти вводяться в один рядок через пробіл, від старшого степеня до вільного члена.");
        System.out.println();

        LinkedList<Double> a = inputPolynomial("A");
        LinkedList<Double> b = inputPolynomial("B");

        LinkedList<Double> c = multiply(a, b);

        System.out.println();
        System.out.println("A(x)        = " + toText(a));
        System.out.println("B(x)        = " + toText(b));
        System.out.println("A(x) * B(x) = " + toText(c));
        System.out.println();
        System.out.println("Списки коефіцієнтів (від старшого степеня):");
        System.out.println("A: " + listToText(a) + "   степінь " + degree(a));
        System.out.println("B: " + listToText(b) + "   степінь " + degree(b));
        System.out.println("C: " + listToText(c) + "   степінь " + degree(c));
    }

    static LinkedList<Double> multiply(List<Double> a, List<Double> b) {
        int size = a.size() + b.size() - 1;
        double[] acc = new double[size];

        int i = 0;
        for (double ai : a) {                 
            int j = 0;
            for (double bj : b) {             
                acc[i + j] += ai * bj;
                j++;
            }
            i++;
        }

        LinkedList<Double> result = new LinkedList<>();
        for (double v : acc) {
            result.addLast(v);
        }
        return result;
    }

    static int degree(List<Double> p) {
        return p.size() - 1;
    }

    private static LinkedList<Double> inputPolynomial(String name) throws IOException {
        int n = readDegree("Степінь многочлена " + name + "(x): ");
        while (true) {
            System.out.print("Коефіцієнти " + name + "(x) (" + (n + 1) + " шт.): ");
            String line = in.readLine();
            if (line == null) {
                throw new IOException("введення перервано");
            }
            String[] parts = line.trim().split("\\s+");
            if (parts.length != n + 1 || line.trim().isEmpty()) {
                System.out.println("  Потрібно ввести рівно " + (n + 1) + " чисел.");
                continue;
            }
            LinkedList<Double> list = new LinkedList<>();
            try {
                for (String p : parts) {
                    list.add(Double.parseDouble(p.replace(',', '.')));
                }
            } catch (NumberFormatException e) {
                System.out.println("  Знайдено нечислове значення, повторіть введення.");
                continue;
            }
            if (n > 0 && list.getFirst() == 0) {
                System.out.println("  Коефіцієнт при старшому степені не може бути нулем.");
                continue;
            }
            return list;
        }
    }

    private static int readDegree(String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String line = in.readLine();
            if (line == null) {
                throw new IOException("введення перервано");
            }
            try {
                int n = Integer.parseInt(line.trim());
                if (n >= 0) {
                    return n;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("  Степінь - ціле невід'ємне число.");
        }
    }

    static String toText(List<Double> p) {
        StringBuilder sb = new StringBuilder();
        int power = degree(p);
        Iterator<Double> it = p.iterator();
        while (it.hasNext()) {
            double k = it.next();
            if (k != 0) {
                String sign = k < 0 ? "-" : "+";
                if (sb.length() == 0) {
                    sb.append(k < 0 ? "-" : "");
                } else {
                    sb.append(' ').append(sign).append(' ');
                }
                double abs = Math.abs(k);
                boolean showNumber = abs != 1 || power == 0;
                if (showNumber) {
                    sb.append(num(abs));
                }
                if (power > 0) {
                    sb.append(showNumber ? "*x" : "x");
                    if (power > 1) {
                        sb.append('^').append(power);
                    }
                }
            }
            power--;
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    private static String listToText(List<Double> p) {
        StringBuilder sb = new StringBuilder("[");
        Iterator<Double> it = p.iterator();
        while (it.hasNext()) {
            sb.append(num(it.next()));
            if (it.hasNext()) {
                sb.append("; ");
            }
        }
        return sb.append(']').toString();
    }

    private static String num(double v) {
        return v == (long) v ? Long.toString((long) v) : Double.toString(v);
    }
}