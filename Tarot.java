import java.util.Random;
/**
 * A class called Tarot that will randomly choose a card from the minor or major Arcana.
 *
 * @author Carlos Mercedes
 * @version 20250226
 */
public class Tarot
{   private Random generator;
    private String card;
    private String side;
    
    public String major(){
        int num = generator.nextInt(22);
        if(num == 0){
            return "The Fool";
        }
        
        else if(num == 1){
            return "The Magician";
        }
        
        else if(num == 2){
            return "The High Priestess";
        }
        else if(num == 3){
            return "The Empress";
        }
        
        else if(num == 4){
            return "The Emperor";
        }
        else if(num == 5){
            return "The Hierophant";
        }
        
        else if(num == 6){
            return "The Lovers";
        }
        else if(num == 7){
            return "The Chariot";
        }
        
        else if(num == 8){
            return "Strength";
        }
        else if(num == 9){
            return "The Hermit";
        }
        
        else if(num == 10){
            return "Wheel of Fortune";
        }
        else if(num == 11){
            return "Justice";
        }
        
        else if(num == 12){
            return "The Hanged Man";
        }
        else if(num == 13){
            return "Death";
        }
        
        else if(num == 14){
            return "Temperance";
        }
        else if(num == 15){
            return "The Devil";
        }
        
        else if(num == 16){
            return "The Tower";
        }
        else if(num == 17){
            return "The Star";
        }
        
        else if(num == 18){
            return "The Moon";
        }
        else if(num == 19){
            return "The Sun";
        }
        
        else if(num == 20){
            return "Judgement";
        }
        else{
            return "The World";
        }
    }
    
    /**
     * Constructor 
     */
    public Tarot(){
        generator = new Random();
        side = getSide();
        int num = generator.nextInt(78);
        if (num < 22){ card = major();}
            else {
        String suit = getSuit();
        String rank = getRank();
        card = rank + " of " + suit;}
        card = card + side;
        
        System.out.print(card);
    }
    
    public String getSuit()
    {
        int num = generator.nextInt(4);
        
        if(num == 0){
            return "Wands";
        }
        
        else if(num == 1){
            return "Cups";
        }
        
        else if(num == 2){
            return "Swords";
        }
        
        else{
            return "Pentacles";
        }
    }
    
        /**
     * Randomly generating a rank
     *
     * @return    rank  (A, 2, 3, 4, 5, 6, 7, 8, 9, 10, Page, Knight, Queen, King)
     */
    public String getRank()
    {
        int num = generator.nextInt(14);
        
        if(num == 0){
            return "A";
        }
        
        else if(num == 1){
            return "2";
        }
        
        else if(num == 2){
            return "3";
        }
        
        else if(num == 3){
            return "4";
        }
        
        else if(num == 4){
            return "5";
        }
        
        else if(num == 5){
            return "6";
        }
        
        else if(num == 6){
            return "7";
        }
        
        else if(num == 7){
            return "8";
        }
        else if(num == 8){
            return "9";
        }
        
        else if(num == 9){
            return "10";
        }
        
        else if(num == 10){
            return "Page";
        }
        
        else if(num == 11){
            return "Knight";
        }
        
        else if(num == 12){
            return "Queen";
        }
        
        else {
        return "King";
        }
    }
    
    public String getSide(){
    int num = generator.nextInt(2);
    if(num == 0){
            return " right side up";
        }
        
        else {
            return " up side down";
        }
}
}


