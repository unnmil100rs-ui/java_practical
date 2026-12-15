public class lib{
    public static void menu() {
        System.out.print("1. view catalogue \n 2. search a book \n 3. Sort catalogue by price \n 4. Issue a book \n 5. Return a book \n 6. Out-of-stock books \n 7. Library timings \n 8. Exit");
        System.out.println("selcet option");
        int op = Integer.parseInt(IO.readln());

        switch (op) {
            case 1:
                System.out.println("view catlog");
                break;
            case 2:
                System.out.println("search a book");
                break;
            case 3:
                System.out.println("sort catlog by price");
                break;
            case 4:
                System.out.println("issue book");
                break;
            case 5:
                System.out.println("return book");
                break;
            case 6:
                System.out.println("out of stock book");
                break;
            case 7:
                System.out.println("library timing");
                break;
            case 8:
                System.out.println("exit");
                break;
        
            default:
                System.out.println("wrong selction");
                break;
        }
        
    }
}