import java.io.File;
import java.util.Scanner;

public class BookStore{
public static void main(String[] args) throws Exception{

String title;
double purchasecost;
int copiespurchased;
double sellingprice;
String author;
String genre;
int pagecount;
int userchoice = 0;

Scanner scnr = new Scanner(System.in);

File file = new File("Bookinput.txt");

Scanner fileinput = new Scanner(file);

int numLines = 0;

String fileline;

while(fileinput.hasNextLine()){
fileline = fileinput.nextLine();
numLines++;
}

fileinput.close();
fileinput = new Scanner(file);

Book [] bookinformation = new Book[numLines];

for(int i = 0; i < numLines; i++){
fileline = fileinput.nextLine();
String [] splitvalues = fileline.split(",");

title = splitvalues[0];
purchasecost = Double.parseDouble(splitvalues[1]);
copiespurchased = Integer.parseInt(splitvalues[2]);
sellingprice = Double.parseDouble(splitvalues[3]);
author = splitvalues[4];
genre = splitvalues[5];
pagecount = Integer.parseInt(splitvalues[6]);

bookinformation[i] = new Book(title,
purchasecost,
copiespurchased,
sellingprice,
author,
genre,
pagecount);
}


do{

    System.out.println();
    System.out.println("Please Select An Option");
    System.out.println("Enter 1 to Show All Books");
    System.out.println("Enter 2 to Purchase A Book");
    System.out.println("Enter 3 to Return A Book");
    System.out.println("Enter 4 to Check If A Book Is In Stock");
    System.out.println("Enter 5 to Search By Genre");
    System.out.println("Enter 6 to Search Books Within Budget");
    System.out.println("Enter 7 to Show Employee Book Menu");
    System.out.println("Enter 8 to Show Profit Or Loss");
    System.out.println("Enter 0 to Exit The Program");
    userchoice = scnr.nextInt();

switch(userchoice){

 case 1:
customerbookmenu(bookinformation, numLines);
break;

case 2:
purchasebook(bookinformation, scnr, numLines);
break;

case 3:
returnbook(bookinformation, scnr, numLines);
break;

case 4:
bookinstock(bookinformation, scnr, numLines);
break;

case 5:
genrecheck(bookinformation, scnr, numLines);
break;

case 6:
bookswithinbudget(bookinformation, scnr, numLines);
break;

case 7:
employeebookmenu(bookinformation, numLines);
break;

case 8:
bookstoreprofitorloss(bookinformation, numLines);
break;

case 0:
System.out.println("Thank you! This Program Has Now Ended");
break;

default:
System.out.println("Invalid Choice. Please Try Again");
    }

}while(userchoice != 0);

fileinput.close();
scnr.close();
}

public static void customerbookmenu(Book [] bookinformation, int numLines){

System.out.printf("%-35s %-20s %-15s %-12s %-10s %-10s\n",
"TITLE","AUTHOR","GENRE","PRICE","STOCK","PAGES");

for(int i = 0; i < numLines; i++){

 System.out.print((i + 1) + ". ");
bookinformation[i].customerdisplay();
}
}

public static void purchasebook(Book [] bookinformation, Scanner scnr, int numLines){

customerbookmenu(bookinformation, numLines);

System.out.println("Please Enter The Number Of The Book You Want To Purchase");

int bookchoice = scnr.nextInt();

if(bookchoice >= 1 && bookchoice <= numLines){

    bookinformation[bookchoice - 1].purchasebook();
}
else{

    System.out.println("Invalid Choice");
}
}

public static void returnbook(Book [] bookinformation, Scanner scnr, int numLines){

customerbookmenu(bookinformation, numLines);

System.out.println("Please Enter The Number Of The Book You Want To Return");

int bookchoice = scnr.nextInt();

if(bookchoice >= 1 && bookchoice <= numLines){

    bookinformation[bookchoice - 1].returnbook();
}
else{

    System.out.println("Invalid Choice");
}
}

public static void bookinstock(Book [] bookinformation, Scanner scnr, int numLines){

scnr.nextLine();

System.out.println("Please Enter The Title Of The Book");

String booktitle = scnr.nextLine();

boolean found = false;

for(int i = 0; i < numLines; i++){
if(bookinformation[i].gettitle().equalsIgnoreCase(booktitle)){
found = true;

 if(bookinformation[i].getstockleft() > 0){

 System.out.printf("This Book Is Available For $%.2f\n",
  bookinformation[i].getsellingprice());}
    else{
    System.out.println("This Book Is Sold Out, Please Check Back Later");
        } }
}
if(found == false){
System.out.println("This Book Is Not Carried By The Store");
}
}

public static void genrecheck(Book [] bookinformation, Scanner scnr, int numLines){

scnr.nextLine();

System.out.println("Please Enter A Genre");
String bookgenre = scnr.nextLine();

boolean found = false;

for(int i = 0; i < numLines; i++){
if(bookinformation[i].getgenre().equalsIgnoreCase(bookgenre)){
bookinformation[i].customerdisplay();
found = true;
}
}

if(found == false){
System.out.println("No Books Found In That Genre");
}
}

public static void bookswithinbudget(Book [] bookinformation, Scanner scnr, int numLines){

System.out.println("Please Enter Your Budget");

double budget = scnr.nextDouble();

boolean found = false;

for(int i = 0; i < numLines; i++){
if(bookinformation[i].getsellingprice() <= budget){
 bookinformation[i].customerdisplay();
found = true;
}
}

if(found == false){
System.out.println("No Books Found Within Your Budget");
}
}

public static void employeebookmenu(Book [] bookinformation, int numLines){

System.out.printf("%-35s %-12s %-10s %-12s %-20s %-15s %-10s %-10s\n",
"TITLE", "BUY COST", "COPIES", "SELL PRICE", "AUTHOR", "GENRE", "PAGES", "SOLD");

for(int i = 0; i < numLines; i++){

    bookinformation[i].fulldisplay();
}
}

public static void bookstoreprofitorloss(Book [] bookinformation, int numLines){

double totalrevenue = 0;
double totalexpense = 0;
double profitorloss = 0;

for(int i = 0; i < numLines; i++){
totalrevenue += bookinformation[i].getrevenue();
totalexpense += bookinformation[i].getexpense();
}

profitorloss = totalrevenue - totalexpense;

System.out.printf("Total Revenue: $%.2f", totalrevenue);
System.out.printf("Total Expense: $%.2f", totalexpense);

if(profitorloss > 0){

System.out.printf("The Store Has Made A Profit Of $%.2f",
profitorloss);
}
else if(profitorloss < 0){

System.out.printf("The Store Has A Loss Of $%.2f",
profitorloss * -1);
}
else{

    System.out.println("The Store Has Not Made A Profit Or Loss Yet");
}
}
}