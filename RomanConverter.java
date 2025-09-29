import java.util.Scanner;
/**
 * Program that converts a positive integer into the Roman number systems.
 *
 * @author Carlos Mercedes
 * @version 20250411
 */
public class RomanConverter
{
    public static void main(String[] args){
    String roman = "";
       
    Scanner scan = new Scanner(System.in);
    
    System.out.println("Whats popping. Insert a number between 0 - 3999");
    int n = scan.nextInt();
    int ones = n % 10;
    n = n / 10;
    
    int tens = n % 10;
    n = n / 10;
    
    int hundreds = n % 10;
    n = n / 10;
    
    int thousands = n % 10;
    n = n / 10;
    
    if(thousands == 1){
        roman = roman + "M";}
        else if(thousands == 2) {
            roman = roman + "MM";}
            else if(thousands == 3){
                roman = roman + "MMM";
            }
    if(hundreds > 0 && hundreds == 1){
        roman = roman + "C";}
        else if(hundreds == 2) {
            roman = roman + "CC";}
            else if(hundreds == 3){
                roman = roman + "CCC";}
            else if (hundreds == 4){
        roman = roman + "CD";}
        else if(hundreds == 5) {
            roman = roman + "D";}
            else if(hundreds == 6){
                roman = roman + "DC";}
                 else if (hundreds == 7){
        roman = roman + "DCC";}
        else if(hundreds == 8) {
            roman = roman + "DCCC";}
            else if(hundreds == 9){
                roman = roman + "CM";}
    if( ones > 0 && ones == 1){
        roman = roman + "I";}
        else if(ones == 2) {
            roman = roman + "II";}
            else if(ones == 3){
                roman = roman + "III";}
            else if (ones == 4){
        roman = roman + "IV";}
        else if(ones == 5) {
            roman = roman + "V";}
            else if(ones == 6){
                roman = roman + "VI";}
                 else if (ones == 7){
        roman = roman + "VII";}
        else if(ones == 8) {
            roman = roman + "VIII";}
            else if(ones == 9){
                roman = roman + "IX";}
    System.out.println("Converted number is: " + roman);
 }
}