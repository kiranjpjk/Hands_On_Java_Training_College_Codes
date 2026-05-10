// Create a custom exception InvalidFileFormatException.
// Throw it if the uploaded file is not .txt.
class InvalidFileFormatException extends Exception{
    public InvalidFileFormatException(String name){
        super(name);
    }
}

class FileUploadDemo{
    public static void show(String file) throws InvalidFileFormatException{
        if(!file.endsWith(".txt")){
            throw new InvalidFileFormatException("Invalid file format: Only .txt files are allowed.");
        }else {
            System.out.println("File accepted: " + file);
        }
    }
}
public class Except_Handle_4 {
    public static void main(String[] args) {
        String file1 = "File1.txt";
        String file2 = "File2.png";

        try {
            FileUploadDemo.show(file1);
            FileUploadDemo.show(file2);
        }catch (InvalidFileFormatException e){
            System.out.println("Exception caught: " + e);
        }
    }
}
