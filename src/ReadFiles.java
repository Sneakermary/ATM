import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadFiles {

  private File file_;
  private Scanner fileReader_;

  public ReadFiles(String filename) throws FileNotFoundException {
    file_ = new File(filename);
    fileReader_ = new Scanner(file_);
  }


}
