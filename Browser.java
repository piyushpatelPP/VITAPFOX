package vitapfox;

import java.util.Scanner;

public class Browser {
    Scanner sc = new Scanner(System.in);
    Stack stack = new Stack(1);
    String first="1. Visit a New Page";
    String second="2. Go Back";
    String third="3. Show current page";
    String fourth="4. Show all visited pages";
    String fifth="5. Check if history is empty";
    String sixth="6. Exit";

    boolean selection(){
        System.out.print("Enter Choice: ");
        int  choice= sc.nextInt();
        if(choice==1){
            System.out.print("Enter URL: ");
            stack.push(sc.next());
        }
        else if (choice==2)
        {
            stack.pop();
            System.out.println("Going Back to: "+stack.peak());
        }
        else if (choice==3)
        {
            System.out.println("Current Page: "+stack.peak());
        }
        else if (choice==4)
        {
            System.out.println("Visited Pages: ");
            stack.display();
        }
        else if(choice==5)
        {
            if(stack.isEmpty()){
                System.out.println("History is Empty ");
            }
            else{
                System.out.println("History is not Empty");
            }
        }
        else if (choice==6)
        {
            System.out.println("Exiting...");
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Browser browser= new Browser();
        System.out.println("             VITAPFOX BROWSER                  ");
        System.out.println(browser.first+"\n"+ browser.second+
                "\n" +browser.third+"\n"+ browser.fourth+"\n"+
                 browser.fifth+"\n"+ browser.sixth+"\n");
        while(browser.selection()){

        }


    }
}
