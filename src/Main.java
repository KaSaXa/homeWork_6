public class Main {
    public static void main(String[] args) {
// у меня проблемы с пул реквест
//task 1

    for (int i = 1; i <= 10; i++){
        System.out.println(i);
        }
//task 2
    for (int f = 10; f >= 1; f--) {
        System.out.println(f);
        }
//task 3
    for (int c = 0; c <= 17; c = c + 2) {
        System.out.println(c);
    }
//task 4
    for ( int h = 10; h >= -10; h--) {
        System.out.println(h);
        }
//task 5
    for ( int l = 1904; l <= 2096; l = l + 4) {
        System.out.println(l);
    }
//task 6
    for ( int s = 7; s <= 98; s = s + 7) {
        System.out.println(s);
    }
//task 7
    for ( int o = 1; o <= 512; o *= 2) {
        System.out.println(o);
    }
//task 8
    int one = 0;
    int money = 29000;
    for ( int p = 0; p < 12; p++) {
        one = one + money;
        System.out.println("месяц " + p +", сумма накоплений равна " + one);
    }
//task 9
    int month = 0;
    int bank = 29000;
    for ( int b = 0; b < 12; b++) {
        month = month + month/100;
        month = month + bank;
            System.out.println("Месяц " + b + ", сумма накоплений равна " + month + " рублей");

    }
//task 10
    int sub = 2;
    for ( int g = 1; g <= 10; g++) {
        int result = sub * g;
        System.out.println(sub + "*" + g + "=" + result);
    }
        }

        }

