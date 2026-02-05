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



        //opgave 13
//        double total;
//        String eventType = "concert";
//        int quantity = 2;
//        boolean isStudent = true;
//        double studentDiscount = 20;
//        int baseTicket = 0;
//        boolean canDiscount = false;
//
//        switch(eventType){
//            case "movie":
//                baseTicket = 100;
//                break;
//            case "concert":
//                baseTicket = 250;
//                canDiscount = true;
//                break;
//            case "sports":
//                baseTicket = 200;
//                break;
//            case "theater":
//                baseTicket = 150;
//                canDiscount = true;
//                break;
//            default:
//                System.out.println("Invalid ticket type");
//        }
//
//        if (isStudent && canDiscount){
//            total = baseTicket * quantity * (1-(studentDiscount/100));
//        }
//        else {
//            total = baseTicket * quantity;
//        }
//
//        System.out.println("==== Order overview ====");
//        System.out.println();
//        System.out.println("Ticket type: " + eventType);
//        System.out.println("Base ticket: " + baseTicket);
//        if (canDiscount){
//            System.out.println("Discount applied: " + studentDiscount + "%");
//        }
//        System.out.println("Quantity: " + quantity);
//        System.out.println("Price per ticket: " + total/quantity);
//        System.out.println();
//        System.out.println("Total price: " + total);

        //opgave 15
//        int moneySaved = 0;
//        int months = 0;
//
//        while (moneySaved < 10000){
//            months++;
//            moneySaved += 500;
//        }
//
//        System.out.println("It would take " + months + " months to save up 10000 kr");

        //opgave 20
//        int savings = 0;
//        for (int i = 0 ; i < 12 ; i++){
//            savings += 1000;
//            System.out.println("Saved after month " + (i+1) + ": " + savings + " kr");
//        }

        //opgave 24
//        int[] scores = {85,92,78,88,95,73,90};
//
//        int average = 0;
//        int highestScore = scores[0];
//        int lowestScore = scores[0];
//        int amountOver80 = 0;
//
//        for (int i = 0; i < scores.length; i++){
//            //Handles min & max
//            if (scores[i] < lowestScore) lowestScore = scores[i];
//            if (scores[i] > highestScore) highestScore = scores[i];
//
//            //Handles average
//            average += scores[i];
//
//            //Handles amount over 80
//            if (scores[i] > 80) amountOver80++;
//
//        }
//        //Handles average
//        average = average/scores.length;
//
//
//        System.out.println("Average: " + average);
//        System.out.println("Highest score: " + highestScore);
//        System.out.println("Lowest score: " + lowestScore);
//        System.out.println("Amount over 80: " + amountOver80);


        //opgave opgave 27
//        double[] prices = {299.0, 149.0, 899.0, 49,0};
//        double total = 0;
//
//        for (double price : prices){
//            total += price;
//        }
//        System.out.println(total);


    }

}
