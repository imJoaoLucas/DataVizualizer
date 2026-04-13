import java.util.Scanner;
import java.util.ArrayList;

public class DataVisualizer {
   public static void main(String[] args) {
      String dataTitle;
      String column1Header;
      String column2Header;

      String userInputData = "";
      String stringData;
      int intData;
      String [] splitedData;
      ArrayList<String> stringList = new ArrayList<>();
      ArrayList<Integer> intList = new ArrayList<>();

      Scanner scnr = new Scanner(System.in);
      
      //Prompting the user for a data title (1)
      System.out.println("Enter a title for the data:");
      dataTitle = scnr.nextLine();
      System.out.println("You entered: " + dataTitle);
      System.out.println(""); //Blank line

      //Prompting the user for the columns name (2)
      //Column 1
      System.out.println("Enter the column 1 header:");
      column1Header = scnr.nextLine();
      System.out.println("You entered: " + column1Header);
      System.out.println(""); //Blank line
      //Column 2 
      System.out.println("Enter the column 2 header:");
      column2Header = scnr.nextLine();
      System.out.println("You entered: " + column2Header);
      System.out.println(""); //Blank line

      //Prompting the user for data points (3)
      while (!userInputData.equals("-1"))
      {
        System.out.println("Enter a data point (-1 to stop input):");
        userInputData = scnr.nextLine();
        if(userInputData.equals("-1")) {break;}

        //Data validation (4)
        //No comma case
        if (userInputData.indexOf(",") == -1)
        {
            System.out.println("Error: No comma in string.");
            System.out.println(""); //Blank line
        } 
        else
        {
            splitedData = userInputData.split(",");
            //More than one comma inputed
            if (splitedData.length > 2)
            {
                System.out.println("Error: Too many commas in input.");
                System.out.println(""); //Blank line
            } 
            else 
            {
                //Second value not a integer
                try 
                {
                    stringData = splitedData[0];
                    intData = Integer.parseInt(splitedData[1].strip());
                    System.out.println("Data string: " + stringData);
                    System.out.println("Data integer: " + intData);
                    System.out.println(""); //Blank line
                    stringList.add(stringData);
                    intList.add(intData);
                }
                catch (Exception e)
                {
                    System.out.println("Error: Comma not followed by an integer.");
                    System.out.println(""); //Blank line
                }
            }
        }

      }

      //Output the information in a formatted table.(5)
      System.out.printf("%n%33s%n", dataTitle);
      System.out.printf("%-20s|%23s%n", column1Header, column2Header);
      System.out.print("--------------------------------------------");
      for(int i = 0; i < stringList.size(); i++)
      {
            System.out.printf("%n%-20s|%23d", stringList.get(i), intList.get(i));
      }
      
      System.out.printf("\n\n");

      //Output the information as a formatted histogram.(6)
      for(int i = 0; i < stringList.size(); i++) 
      {
            System.out.printf("%20s ", stringList.get(i));
            for(int j = 0; j < intList.get(i); j++)
            {
                System.out.print("*");
            }
            System.out.println("");
      }
   }
}