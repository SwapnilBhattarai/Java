class main{
    public static void main(String[]args){
        int a=10;
        int b=5;
        System.out.println("======Method======");
        System.out.println("Addition of a&b: "+(a+b));
        System.out.println("Subtraction of a&b: "+(a-b));
        System.out.println("Multiplication of a&b: "+(a*b));
        System.out.println("Division of a&b: "+(a/b));
        System.out.println("Remainder of a&b: "+(a%b));
        System.out.println("Uninary "+(a++));
        System.out.println("Uninary: "+(++b));
        System.out.println("1+2 " + 1 + 2 );
        System.out.println("1+2 " + (1 + 2));
        System.out.println(1+2 + "=3");
        int increment = ++a * b++;
        System.out.println(increment);
        System.out.println("Current value of a: " +a);
        System.out.println("Current value of b: " +b);
        System.out.println("Ternanry Operator");
        int largestNumber=(a>b)?a:b;
        System.out.println("Largest of 2 numbers: "+largestNumber);
    }
}

