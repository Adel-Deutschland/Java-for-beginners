public class BooleanCalculator {
    public static void main(String[] args) {
        int a = 3, b = -4, c = 1;
        boolean t = true, f = false;

        boolean value1 = (a >= b);
        System.out.println("Is a greater than or equal to b? " + value1);
        boolean value2 = (-b / a == c);
        System.out.println("Is -b divided by a equal to c? " + value2);
        boolean value3 = (t || !f) == (2*c <= c);
        System.out.println("Is (true or true) equal to two times c less or equal to c? " + value3);
        boolean value4 = (!t == f) != (b+c/a > a-b*c);
        System.out.println("Is (false equal to false) different from ((b + c divided by a) greater than (a - b multiplied by c))?  " + value4);

    }
}