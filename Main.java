public class Main {
    public static void main(String[] args) {
        
        String highSchoolName = "Birch Wathen Lenox";

        double drinkPrice = 1.50;
        double candyPrice = 1.25;
        double hotDogPrice = 2.75;
        double hamburgerPrice = 3.50;


      int orderNumber = (int)(Math.random() * 100) + 1;

      int numDrinks = (int)(Math.random() * 3);
      int numCandies = (int)(Math.random() * 3);
      int numHotDogs = (int)(Math.random() * 3);
      int numHamburgers = (int)(Math.random() * 3);

      
      
      System.out.println("Enter number of drinks:");
      int numDrinks = Integer.parseInt(input.nextLine());

      System.out.println("Enter number of candies:");
      int numCandies = Integer.parseInt(intput.nextLine());

      System.out.println("Enter number of hot dogs:");
      int numHotDogs = Integer.parseInt(input.nextLine());

      System.out.println("Enter number of hamburgers:");
      int numHamburgers = Integer.parseInt(input.nextLine());

      System.out.println("Enter full high school name:");
      String highSchoolName = input.nextLine().trim();

      String initials = highSchoolName.substring(0,1);

      for (int i = 1; i < highSchoolName.length(); i++) {
        if (highSchoolName.substring(i - 1, i).equals(" ") && !highSchoolName.substring(i, i + 1).equals(" ")){
            initials = initials + highSchoolName.substring(i, i + 1);
        }
      }

      initials = initials.toUpperCase();

      double taxRate = 0.08875;

      double subtotal = numDrinks * drinkPrice
                      + numCandies * candyPrice
                      + numHotDogs * hotDogPrice
                      + numHamburgers * hamburgerPrice;
   
      double totalTax = Math.round(subtotal * taxRate * 100) / 100.0;
      double total = Math.round((subtotal + totalTax) * 100) / 100.0;


               // RECEIPT PRINTOUT SECTION
                System.out.println("**************************************");
        System.out.println(initials + " Snack Bar");
        System.out.println("Order Number: " + orderNumber);
        System.out.println();
        System.out.println(numDrinks + " Drink ..........$" + String.format("%.2f", numDrinks * drinkPrice));
        System.out.println(numCandies + " Candy ..........$" + String.format("%.2f", numCandies * candyPrice));
        System.out.println(numHotDogs + " Hot Dog ........$" + String.format("%.2f", numHotDogs * hotDogPrice));
        System.out.println(numHamburgers + " Hamburger ......$" + String.format("%.2f", numHamburgers * hamburgerPrice));
        System.out.println();
        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("Tax: $" + String.format("%.2f", totalTax));
        System.out.println("Total: $" + String.format("%.2f", total));
        System.out.println("**************************************");


    }
}
