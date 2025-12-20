
package vitapfox;
import java.util.Scanner;

public class location  {
    Scanner sc = new Scanner(System.in);
    Stack stack = new Stack(1);

    Character[][] twodmap= new Character[35][140];
    public void trackUserJourney() {
        System.out.println("Select your initial location:");
        displayLocations();

        System.out.print("Enter the number corresponding to your location: ");
        int start = sc.nextInt();
        sc.nextLine();
        String startLocation = getLocation(start);

        if (startLocation == null) {
            System.out.println("Invalid location selected! Restarting...");
            return;
        }

        stack.push(startLocation);

        while (true) {
            System.out.println("Last Location: " + stack.peak());
            System.out.println("Where did you go next? (Enter number or type 'done' to finish):");
            displayLocations();

            String input = sc.nextLine();
            if (input.equalsIgnoreCase("done")) {
                break;
            }

            int nextLocation;
            try {
                nextLocation = Integer.parseInt(input);
                String nextLoc = getLocation(nextLocation);

                if (nextLoc != null) {
                    stack.push(nextLoc);
                } else {
                    System.out.println("Invalid location! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        System.out.println("Tracking complete! Your path:");
        stack.display();
    }

    private void displayLocations() {
        System.out.println("1. MH6    2. MH5    3. MH4    4. MH3    5. MH2");
        System.out.println("6. LH1    7. LH2    8. LH3    9. LH4   10. CB");
        System.out.println("11. AB1   12. AB2   13. Food Street   14. Flag Pole");
        System.out.println("15. SAC   16. Rock Plaza  ");
    }
    private String getLocation(int choice) {
        switch (choice) {
            case 1: return "MH6";
            case 2: return "MH5";
            case 3: return "MH4";
            case 4: return "MH3";
            case 5: return "MH2";
            case 6: return "LH1";
            case 7: return "LH2";
            case 8: return "LH3";
            case 9: return "LH4";
            case 10: return "CB";
            case 11: return "AB1";
            case 12: return "AB2";
            case 13: return "Food Street";
            case 14: return "Flag Pole";
            case 15: return "SAC";
            case 16: return "Rock Plaza";
            default: return null;
        }
    }




    public Character[][] map() {
        for (int i = 0; i <= 34; i++) {
            for (int j = 0; j <= 139; j++) {

                // MH6
                if ((i == 3 && j >= 7 && j <= 25) || (i == 8 && j >= 7 && j <= 25) || (i > 3 && i < 8 && (j == 7 || j == 25))) {
                    twodmap[i][j]='*';

                }
                else if (i == 5 && j == 12) {
                    twodmap[i][j]='M';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='6';
                }

                // LH1
                else if ((i == 3 && j >= 90 && j <= 105) || (i == 8 && j >= 90 && j <= 105) || (i > 3 && i < 8 && (j == 90 || j == 105))) {
                    twodmap[i][j]='*';

                }
                else if (i == 5 && j == 96) {
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='1';
                }

                // LH2
                else if ((i == 3 && j >= 115 && j <= 125) || (i == 8 && j >= 115 && j <= 125) || (i > 3 && i < 8 && (j == 115 || j == 125))) {
                    twodmap[i][j]='*';

                }
                else if (i == 5 && j == 118) {
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='2';
                }

                // MH4
                else if ((i == 10 && j >= 5 && j <= 21) || (i == 14 && j >= 5 && j <= 21) || (i > 10 && i < 14 && (j == 5 || j == 21))) {
                    twodmap[i][j]='*';

                }
                else if (i == 12 && j == 10) {
                    twodmap[i][j]='M';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='4';
                }

                // MH3
                else if ((i == 10 && j >= 25 && j <= 40) || (i == 14 && j >= 25 && j <= 40) || (i > 10 && i < 14 && (j == 25 || j == 40))) {
                    twodmap[i][j]='*';

                }
                else if (i == 12 && j == 30) {
                    twodmap[i][j]='M';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='3';
                }

                // MH2
                else if ((i == 16 && j >= 5 && j <= 17) || (i == 19 && j >= 5 && j <= 17) || (i > 16 && i < 19 && (j == 5 || j == 17))) {
                    twodmap[i][j]='*';
                }
                else if (i == 17 && j == 8) {
                    twodmap[i][j]='M';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='2';
                }

                // MH5
                else if ((i == 16 && j >= 25 && j <= 40) || (i == 19 && j >= 25 && j <= 40) || (i > 16 && i < 19 && (j == 25 || j == 40))) {
                    twodmap[i][j]='*';

                }
                else if (i == 17 && j == 30) {
                    twodmap[i][j]='M';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='5';
                }

                // LH4
                else if ((i == 16 && j >= 45 && j <= 60) || (i == 19 && j >= 45 && j <= 60) || (i > 16 && i < 19 && (j == 45 || j == 60))) {
                    twodmap[i][j]='*';

                }
                else if (i == 17 && j == 49) {
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='4';
                }

                // LH3
                else if ((i == 10 && j >= 90 && j <= 105) || (i == 14 && j >= 90 && j <= 105) || (i > 10 && i < 14 && (j == 90 || j == 105))) {
                    twodmap[i][j]='*';

                }
                else if (i == 12 && j == 94) {
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='H';
                    j++;
                    twodmap[i][j]='3';
                }

                // Food Street
                else if ((i == 16 && j >= 90 && j <= 110) || (i == 19 && j >= 90 && j <= 110) || (i > 16 && i < 19 && (j == 90 || j == 110))) {
                    twodmap[i][j]='*';
                }
                else if (i == 17 && j == 94) {
                    twodmap[i][j]='F';
                    j++;
                    twodmap[i][j]='O';
                    j++;
                    twodmap[i][j]='O';
                    j++;
                    twodmap[i][j]='D';
                    j++;
                    twodmap[i][j]='S';
                    j++;
                    twodmap[i][j]='T';
                    j++;
                    twodmap[i][j]='R';
                    j++;
                    twodmap[i][j]='E';
                    j++;
                    twodmap[i][j]='E';
                    j++;
                    twodmap[i][j]='T';
                }

                // CB
                else if ((i == 21 && j >= 40 && j <= 95) || (i == 26 && j >= 40 && j <= 95) || (i > 21 && i < 26 && (j == 40 || j == 95))) {
                    twodmap[i][j]='*';

                }
                else if (i == 23 && j == 63) {
                    twodmap[i][j]='C';
                    j++;
                    twodmap[i][j]='B';
                }

                // SAC
                else if ((i == 21 && j >= 100 && j <= 110) || (i == 24 && j >= 100 && j <= 110) || (i > 21 && i < 24 && (j == 100 || j == 110))) {
                    twodmap[i][j]='*';
                }
                else if (i == 22 && j == 103) {
                    twodmap[i][j]='S';
                    j++;
                    twodmap[i][j]='A';
                    j++;
                    twodmap[i][j]='C';
                }

                // Rock Plaza
                else if ((i == 25 && j >= 100 && j <= 120) || (i == 28 && j >= 100 && j <= 120) || (i > 25 && i < 28 && (j == 100 || j == 120))) {
                    twodmap[i][j]='*';

                }
                else if (i == 26 && j == 104) {
                    twodmap[i][j]='R';
                    j++;
                    twodmap[i][j]='O';
                    j++;
                    twodmap[i][j]='C';
                    j++;
                    twodmap[i][j]='K';
                    j++;
                    twodmap[i][j]='P';
                    j++;
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='A';
                    j++;
                    twodmap[i][j]='Z';
                    j++;
                    twodmap[i][j]='A';
                }

                // AB1
                else if ((i == 28 && j >= 5 && j <= 20) || (i == 32 && j >= 5 && j <= 20) || (i > 28 && i < 32 && (j == 5 || j == 20))) {
                    twodmap[i][j]='*';

                }
                else if (i == 30 && j == 10) {
                    twodmap[i][j]='A';
                    j++;
                    twodmap[i][j]='B';
                    j++;
                    twodmap[i][j]='1';
                }

                // AB2
                else if ((i == 28 && j >= 115 && j <= 130) || (i == 32 && j >= 115 && j <= 130) || (i > 28 && i < 32 && (j == 115 || j == 130))) {
                    twodmap[i][j]='*';

                }
                else if (i == 30 && j == 120) {
                    twodmap[i][j]='A';
                    j++;
                    twodmap[i][j]='B';
                    j++;
                    twodmap[i][j]='2';
                }

                // Flag Pole
                else if ((i == 30 && j >= 65 && j <= 76) || (i == 32 && j >= 65 && j <= 76) || (i == 31 && (j == 65 || j == 76))) {
                    twodmap[i][j]='*';

                }
                else if (i == 31 && j == 67) {
                    twodmap[i][j]='F';
                    j++;
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='A';
                    j++;
                    twodmap[i][j]='G';
                    j++;
                    twodmap[i][j]='P';
                    j++;
                    twodmap[i][j]='O';
                    j++;
                    twodmap[i][j]='L';
                    j++;
                    twodmap[i][j]='E';

                }

                // Empty spaces
                else {
                    twodmap[i][j]=' ';

                }
            }
        }
        return twodmap;
    }

    void printMap(Character[][] map) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j]);
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        location location= new location();
        Character[][] twodmap =location.map();
        location.printMap(twodmap);
        location.trackUserJourney();
    }

}



