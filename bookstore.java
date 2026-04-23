class Bookstore {
    public static void main(String arg[]) {
        int order =3;
        System.out.println("The number of books ordered in integer is: "+order);
        int price = 275;
        System.out.println("The price of each book in integer is: "+price);
        int total = price*order;
        System.out.println("The total cost in integer is: "+total);
        double result = total;
        System.out.println("The total cost in double is: "+result);
        int discount= 10;
        System.out.println("The discount in integer is: "+discount);
        double discountDouble = discount;
        System.out.println("The discount in double is: "+discountDouble);
        double finalPrice = result - discountDouble;
        System.out.println("The final price after discount in double is: "+finalPrice);
    }
}