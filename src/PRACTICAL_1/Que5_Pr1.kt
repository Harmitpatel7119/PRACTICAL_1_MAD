package PRACTICAL_1

fun main(){
    print("Enter a month number(1-12): ");
    val monthnum = readln().toInt();

    when(monthnum){
        1-> println("January");
        2-> println("Fabruary");
        3-> println("March");
        4-> println("April");
        5-> println("May");
        6-> println("Jun");
        7-> println("July");
        8-> println("August");
        9-> println("September");
        10-> println("October");
        11-> println("November");
        12-> println("December");
        else-> println("Pleas Enter 1-12 according to the month number");
    }
}