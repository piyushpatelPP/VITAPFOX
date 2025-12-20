package vitapfox;

import java.util.Scanner;

public class Front {
    private DataCentre dataCentre = new DataCentre();
    private String registrationnumber;
    private String password;
     String name;

    String headline = "VITAPFOX";
    String regNo = "REGISTRATION NUMBER ";
    String pass = "PASSWORD ";

    public boolean authentication() {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 7; i++) {
            for (int j = 1; j <= 60; j++) {

                if (i == 3 && j == 46) {
                    System.out.print(headline);
                    j += 7;
                } else if (i == 5 && j == 25) {
                    System.out.print(regNo);
                    registrationnumber = sc.next();
                    j += 18;
                } else if (i == 6 && j == 25) {
                    System.out.print(pass);
                    password = sc.next();
                    j += 7;
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        name= dataCentre.authenticate(registrationnumber,password);

       if(name!=null){
           System.out.println("Access Granted\n Connecting....");
           First first = new First();
           first.intro(name);
           first.second();
         return  first.select();
       }else{
           System.out.println("Access Denied.");
           return false;
       }

    }
}
