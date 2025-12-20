package vitapfox;

import java.util.Scanner;

public class First extends Front  {
    Front front =new Front();
    Scanner sc = new Scanner(System.in);
    String stored=null;
    public void intro(String name){
        System.out.println("Hello "+ name+ " Welcome to the VITAPFOX \n " +
                "Let me Know what you want to explore ");
        stored=name;

    }
    public void second(){
        System.out.println("1) VITAPFOX BROWSER " +
                "\n2) VITAPFOX LOCATION " +
                "\n3) VITAPFOX FOOD" +
                 "\n4) EXIT");
    }
   public boolean select(){
       System.out.println("Enter You Choice");
       int n = sc.nextInt();
       if(n==1){
           Browser browser= new Browser();
           System.out.println("             VITAPFOX BROWSER                  ");
           System.out.println(browser.first+"\n"+ browser.second+"\n"+browser.third+"\n"+ browser.fourth+"\n"+ browser.fifth+"\n"
                   + browser.sixth+ "\n");
           while(browser.selection()){
           }
       }
       else if (n==2) {
           System.out.println("             VITAPFOX LOCATION                  ");
           location location= new location();
           Character[][] twodmap =location.map();
           location.printMap(twodmap);
           location.trackUserJourney();
       } else if (n==3) {
           System.out.println("             VITAPFOX FOOD                  ");
           Scanner scanner = new Scanner(System.in);
           FoodMenu menu = new FoodMenu();
           menu.addShakersMoversMenu();
           menu.addOliveMenu();
           menu.addZuZuMenu();
           System.out.print("Enter your budget: ");
           int budget = scanner.nextInt();
           menu.displayMenuWithinBudget(budget);
       } else if (n==4) {
           System.out.println("Have a nice Day "+stored);
           return false;
       }
       return true;
   }

}

