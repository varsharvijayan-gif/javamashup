class shop {
    public static void main(String arg[]) {
        String itemname = "soap";
        System.out.println("Item name is: " + itemname);
        int quantity = 4;
        System.out.println("Quantity of items is: " + quantity);
        double unitprice = 18.75;
        System.out.println("Unit price is: " + unitprice);
        double totalprice = quantity * unitprice;
        System.out.println("Total price is: " + totalprice);
    }
}