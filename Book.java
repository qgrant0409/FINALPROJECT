public class Book{

private String title;
private double purchasecost;
private int copiespurchased;
private double sellingprice;
private String author;
private String genre;
private int pagecount;
private int copiessold;

public Book(String ttitle, double tpurchasecost, int tcopiespurchased, double tsellingprice, String tauthor, String tgenre, int tpagecount){

title = ttitle;

if(tpurchasecost < 0){
    System.out.println("Purchase Cost Cannot Be Below 0");
    purchasecost = 0;
}
else{
    purchasecost = tpurchasecost;
}

if(tcopiespurchased < 0){
    System.out.println("Copies Purchased Cannot Be Below 0");
    copiespurchased = 0;
}
else{
    copiespurchased = tcopiespurchased;
}

if(tsellingprice < 0){
    System.out.println("Selling Price Cannot Be Below 0");
    sellingprice = 0;
}
else{
    sellingprice = tsellingprice;
}

author = tauthor;
genre = tgenre;

if(tpagecount < 0){
    System.out.println("Page Count Cannot Be Below 0");
    pagecount = 0;
}
else{
    pagecount = tpagecount;
}

copiessold = 0;
}

public String gettitle(){
return title;
}

public String getauthor(){
return author;
}

public String getgenre(){
return genre;
}

public double getsellingprice(){
return sellingprice;
}

public int getpagecount(){
return pagecount;
}

public int getcopiespurchased(){
return copiespurchased;
}

public int getcopiessold(){
return copiessold;
}

public int getstockleft(){

int stockleft = copiespurchased - copiessold;

return stockleft;
}

public double getrevenue(){

double revenue = copiessold * sellingprice;

return revenue;
}

public double getexpense(){

double expense = copiespurchased * purchasecost;

return expense;
}

public void purchasebook(){

if(getstockleft() > 0){
    copiessold++;
    System.out.println("Purchase Successful");
}
else{
    System.out.println("Book Is Out Of Stock");
}
}

public void returnbook(){

if(copiessold > 0){
    copiessold--;
    System.out.println("Return Successful");
}
else{
    System.out.println("No Previous Sales For This Book");
}
}

public void customerdisplay(){

System.out.printf("%-35s %-20s %-15s $%-10.2f %-10d %-10d\n",
title, author, genre,sellingprice, getstockleft(), pagecount);
}

public void fulldisplay(){

System.out.printf("%-35s $%-10.2f %-10d $%-10.2f %-20s %-15s %-10d %-10d\n",
title, purchasecost, copiespurchased, sellingprice, author, genre, pagecount, copiessold);
}
}