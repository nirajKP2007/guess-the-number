import java.util.Random;
import java.util.Scanner;

class GuessTheNumber{
    int unip;
    int c_word;
    int numOfGuesses;
    public GuessTheNumber(){
        Random rand = new Random();
        c_word = rand.nextInt(0,101);
    }
    public void takeUserInput(int user_input){

        this.unip = user_input;

    }
    public boolean isCorrectNumber(){
        if (this.unip == c_word){
            return true;
        }
        else{
            return false;
        }
    }

    public int getNumberofGuesses(){
        return this.numOfGuesses;
    }
    public void setNumberofGusses(int nog){
        this.numOfGuesses = nog;

    }
}

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GuessTheNumber player = new GuessTheNumber();

        boolean b = false;
        player.setNumberofGusses(1);
        while  (!b) {
            System.out.format("Enter your number(between 0 and 100) \n attempt %d :  ",player.getNumberofGuesses());
            player.takeUserInput(sc.nextInt());
            if (player.isCorrectNumber()) {
                System.out.printf("You answered in %d attempts\n", player.getNumberofGuesses());
                b = true;
            } else if (player.c_word > player.unip) {
                System.out.println("Enter a higher number. ");
                player.setNumberofGusses(player.getNumberofGuesses()+1);
            } else if (player.c_word < player.unip) {
                System.out.println("Enter a lower number.");
                player.setNumberofGusses(player.getNumberofGuesses()+1);
            }
            else{
                System.out.println("Something went wrong");
            }
        }
    }
}
