import java.io.FileNotFoundException;

public class Main {
  public static void main(String[] args) {
    // Defining the filename
    // ******************************************************
    // Choose one of the following:
    String filename = "files/config_01.txt";
    // String filename = "files/config_02.txt";
    // String filename = "files/bad_config.txt";
    // ******************************************************
    // Creating the database
    DataBase db = new DataBase();
    // Creating a command
    Command command = null;
    // Reading the file, the constructor has already been filled correctly
    try {
      ReadFiles rf = new ReadFiles(filename);
      if(!rf.read()) {
        System.exit(1);
      }
    } catch (FileNotFoundException fnfe) {
      System.out.println("ERROR: File not found!");
      System.exit(1);
    }
    // Reading the commands and executing them
    while(true){
      command = CommandLine.readCommand();
      if(command.executeCommand(command) == -1) {
        // Exiting the program if the function "executeCommand" returns -1
        System.out.println("INFO: Exiting program...");
        System.exit(0);
      }
    }
  }
}
