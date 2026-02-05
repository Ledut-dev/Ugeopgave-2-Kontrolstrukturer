public class Torsdagsopgave_Kontrolstrukturer {

    void main(){

        //opgave 1
//        double totalPrice = 900;
//        double finalPrice;
//        int discountPercent = 20;
//
//        if (totalPrice > 1000){
//            finalPrice = totalPrice-(totalPrice*discountPercent/100);
//            System.out.println("Discount applied!");
//        }
//        else {
//            finalPrice = totalPrice;
//            System.out.println("Spend " + (1001-totalPrice) + " more to unlock a " + discountPercent + "% discount!");
//        }
//        System.out.println(finalPrice+" kr");


        //opgave 3
//        int timeHour = 14;
//        String timeOfDay;
//        String message = "";
//
//        if (timeHour >= 5 && timeHour < 12){
//            timeOfDay = "Morning";
//            message = "Good morning!";
//        }
//        else if (timeHour >= 12 && timeHour < 18){
//            timeOfDay = "Afternoon";
//            message = "Good afternoon!";
//        }
//        else if (timeHour >= 18 && timeHour < 22){
//            timeOfDay = "Evening";
//            message = "Good evening!";
//        }
//        else if (timeHour >= 22 || timeHour < 5){
//            timeOfDay = "Night";
//            message = "Good night!";
//        }
//
//        System.out.println(message);


        //opgave 6
//        int ageLimit = 15;
//        int guestAge = 14;
//        boolean hasParentalConsent = true;
//        boolean canWatch = false;
//
//        //Kan også lave println direkte i første IF loop, og ikke gemme det i sin egen variabel.
//        if (guestAge >= ageLimit || guestAge > 13 && hasParentalConsent){
//            canWatch = true;
//        }
//        else {
//            canWatch = false;
//        }
//
//        if (canWatch){
//            System.out.println("You are allowed to watch the movie, welcome in");
//        }
//        else {
//            System.out.println("We're sorry, you are not allowed to watch this movie");
//        }

        //opgave 9
//        boolean isAdmin = true;
//        boolean isActive = true;
//        boolean isSuperUser = false;
//        boolean isSuspended = false;
//        boolean isGuest = false;
//        boolean hasValidTime = false;
//        String accessLevel = "NONE";
//
//        if (isSuperUser || isAdmin && isActive){
//            accessLevel = "FULL ACCESS";
//        }
//        else if (isActive && !isSuspended || isGuest && hasValidTime){
//            accessLevel = "RESTRICTED ACCESS";
//        }
//        else {
//            accessLevel = "NO ACCESS";
//        }
//        System.out.println("=== System Access ===");
//        System.out.println("Admin: " + isAdmin);
//        System.out.println("Active: " + isActive);
//        System.out.println("Result: " + accessLevel);




    }

}
