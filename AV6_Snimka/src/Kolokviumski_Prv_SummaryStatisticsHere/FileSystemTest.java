package Kolokviumski_Prv_SummaryStatisticsHere;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class IndentPrinter{
    public static String printIndentation(int level){
        return IntStream.range(0, level).mapToObj(i -> "\t").collect(Collectors.joining());
    }
}

interface IFile {
    String getFileName();
    long getFileSize();
    String getFileInfo(int indent);
    void sortBySize();
    long findLargestFile();
}

class File implements IFile{
    protected String fileName;
    protected long fileSize;

    public File(String fileName) {
        this.fileName = fileName;
    }

    public File(String fileName, long fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    @Override
    public String getFileName() {
        return fileName;
    }

    @Override
    public long getFileSize() {
        return fileSize;
    }

    @Override
    public String getFileInfo(int indent) {
        return String.format("%sFile name: %10s File size: %10d\n", IndentPrinter.printIndentation(indent), fileName, fileSize);
    }

    @Override
    public void sortBySize() {

    }

    @Override
    public long findLargestFile() {
        return 0;
    }
}

class FileNameExistsException extends Exception{
    public FileNameExistsException(String fileName, String folderName) {
        super(String.format("There is already a file named %s in the folder %s", fileName, folderName));
    }
}

class Folder extends File implements IFile {
    private List<IFile> files;

    public Folder(String fileName) {
        super(fileName);
        files = new ArrayList<>();
    }

    private boolean ifNameExists(String fileName){
        return files.stream().map(IFile::getFileName).anyMatch(name -> name.equals(fileName));
    }

    public void addFile(String fileName, long fileSize) throws FileNameExistsException {
        if (ifNameExists(fileName)){
            throw new FileNameExistsException(fileName, this.fileName);
        }
    }

    @Override
    public String getFileName() {
        return fileName;
    }

    @Override
    public long getFileSize() {
        return files.stream().mapToLong(IFile::getFileSize).sum();
    }

    @Override
    public String getFileInfo(int indent) {
        return "";
    }

    @Override
    public void sortBySize() {

    }

    @Override
    public long findLargestFile() {
        return 0;
    }
}



class FileSystem {

}

public class FileSystemTest {

    public static Folder readFolder(Scanner sc){
        Folder folder = new Folder(sc.nextLine());
        int totalFiles = Integer.parseInt(sc.nextLine());

        for (int i=0; i<totalFiles; i++){
            String line = sc.nextLine();

            if (line.startsWith("0")){
                String fileInfo = sc.nextLine();
                String[] parts = fileInfo.split("\\s+");
                folder.addFile(parts[0], Long.parseLong(parts[1]));
            } else {
                folder.addFolder(readFolder(sc));
            }
        }
        return folder;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===READING FILES FROM INPUT ===");
        FileSystem fileSystem = new FileSystem();
        fileSystem.addFolder(readFolder(sc));

        System.out.println("===READING FILE SYSTEM INFO===");
        System.out.println(fileSystem.toString());

        System.out.println("===PRINTING FILE SYSTEM INFO AFTER SORTING===");
        fileSystem.sortBySize();
        System.out.println(fileSystem.toString());

        System.out.println("===PRINTING THE SIZE OF THE LARGEST FILE IN THE FILE SYSTEM===");
        System.out.println(fileSystem.findLargestFile());
    }
}
