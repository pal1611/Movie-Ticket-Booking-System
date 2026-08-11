import java.util.Iterator;
import java.util.List;

class Movie {
   private String title;
   private char[][] seats;

   public Movie(String var1) {
      this.title = var1;
      this.seats = new char[10][10];
      this.initializeSeats();
   }

   private void initializeSeats() {
      for(int var1 = 0; var1 < 10; ++var1) {
         for(int var2 = 0; var2 < 10; ++var2) {
            this.seats[var1][var2] = (char)(49 + var2);
         }
      }

   }

   public String getTitle() {
      return this.title;
   }

   public void displaySeats() {
      System.out.println("\n--- Seating Layout for " + this.title + " ---");

      for(int var1 = 0; var1 < 10; ++var1) {
         System.out.print((char)(65 + var1) + " ");

         for(int var2 = 0; var2 < 10; ++var2) {
            System.out.print(this.seats[var1][var2] == '*' ? " *" : " " + (var2 + 1));
         }

         System.out.println();
      }

   }

   public boolean bookSpecificSeats(List<String> var1) {
      Iterator var2 = var1.iterator();

      String var3;
      int var4;
      int var5;
      do {
         if (!var2.hasNext()) {
            for(var2 = var1.iterator(); var2.hasNext(); this.seats[var4][var5] = '*') {
               var3 = (String)var2.next();
               var4 = var3.toUpperCase().charAt(0) - 65;
               var5 = Integer.parseInt(var3.substring(1)) - 1;
            }

            return true;
         }

         var3 = (String)var2.next();
         var4 = var3.toUpperCase().charAt(0) - 65;
         var5 = Integer.parseInt(var3.substring(1)) - 1;
      } while(var4 >= 0 && var4 < 10 && var5 >= 0 && var5 < 10 && this.seats[var4][var5] != '*');

      System.out.println("Seat " + var3 + " is invalid or already booked!");
      return false;
   }
}
