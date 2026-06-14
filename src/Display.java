import java.util.Arrays;
import java.util.Scanner;

public class Display {
    private Board displayBoard;

    public Display(Board board){
        System.out.println("do the thingies bro");
        this.displayBoard = board;
    }

    private void display(){
        System.out.println(this.displayBoard);
    }

    private boolean inputCommand(String str){
        str = str.toUpperCase();
        String[] commandLine = str.split(" ", -1);
        String command = commandLine[0];
		boolean lengthy = commandLine.length > 1;
        switch(command){
            case "TICK":
                if(lengthy){
                    try{
                        for(int i = 0; i < Integer.parseInt(commandLine[1]); i++) this.displayBoard.tick();
                        return true;
                    }
                    catch(NumberFormatException e){
                        return false;
                    }
                }
                this.displayBoard.tick();
                this.display();
                return true;

        	case "":
                this.displayBoard.tick();
                this.display();
                return true;
            
            case "MODIFY":
                if(lengthy){
					if(commandLine[1].equals("TRUE")){
                        // System.out.println(Arrays.toString(str.substring(11).split(" ")));MOD
						this.displayBoard.modify(str.substring(11).trim().split(" "), true);
                        this.display();
						return true;       
					}
					if(commandLine[1].equals("FALSE")){
                        this.displayBoard.modify(str.substring(12).trim().split(" "), false);
                        this.display();
						return true;
					}
				}
				return false;
            case "RESUME":
                return false;
            case "PAUSE":
                return false;
		}
		return false;
    }

	public void requestCommands(Scanner s){
        
        System.out.println("Command options:\n MODIFY [BOOLEAN] [COORDINATES(letter then number for row/col) 1-N] \n TICK [STEPS(int)] \n TICK with no args ticks once.");
        System.out.println("Enter Command: ");
        inputCommand(s.nextLine());
    }

    public static void main(String[] args) {
        Display d = new Display(new Board(10));
        Scanner s = new Scanner(System.in);
        while (true) {
            d.requestCommands(s);
        }
    }

}
