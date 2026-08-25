package DesignPatterns_Decorator_Composite_Singleton;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class FileNameExistsException extends Exception {
    public FileNameExistsException(String name, String folderName) {
        super(String.format("There is already a file named %s in the folder %s", name, folderName));
    }
}

interface IFile {
    String getFileName();

    long getFileSize();

    String getFileInfo(int indent);

    void sortBySize();
    long findLargestFile();
}

class File implements IFile {
    String name;
    long size;

    public File(String name, long size) {
        this.name = name;
        this.size = size;
    }


    @Override
    public String getFileName() {
        return name;
    }

    @Override
    public long getFileSize() {
        return size;
    }

    @Override
    public String getFileInfo(int indent) {
        StringBuilder indentString = new StringBuilder();
        for (int i = 0; i < indent; i++) {
            indentString.append("\t");
        }
        return String.format("%sFile name: %10s File size: %10d\n", indentString, name, size);
    }

    @Override
    public void sortBySize() {
        //do nothing
    }

    @Override
    public long findLargestFile() {
        return size;
    }
}

class Folder implements IFile {
    String name;
    List<IFile> files;

    public Folder(String name) {
        this.name = name;
        files = new ArrayList<>();
    }

    public void addFile(IFile file) throws FileNameExistsException {
        String filename = file.getFileName();
        if (!files.stream().map(IFile::getFileName).collect(Collectors.toList()).contains(filename)) {
            files.add(file);
        } else throw new FileNameExistsException(filename, name);
    }


    @Override
    public String getFileName() {
        return name;
    }

    @Override
    public long getFileSize() {
        return files.stream()
                .mapToLong(IFile::getFileSize)
                .sum();
    }

    @Override
    public String getFileInfo(int indent) {
        StringBuilder indentString = new StringBuilder();
        for (int i = 0; i < indent; i++) {
            indentString.append("\t");
        }
        StringBuilder finalSb = new StringBuilder();
        finalSb.append(String.format("%sFolder name: %10s Folder size: %10d\n", indentString, name, getFileSize()));

        files.forEach(f -> finalSb.append(f.getFileInfo(indent + 1)));
        return finalSb.toString();
    }

    @Override
    public void sortBySize() {
        files = files.stream()
                .sorted(Comparator.comparing(IFile::getFileSize))
                .collect(Collectors.toList());
        files.forEach(IFile::sortBySize);
    }

    @Override
    public long findLargestFile() {
        return files.stream()
                .mapToLong(IFile::findLargestFile)
                .max()
                .orElse(0L);
    }
}

class FileSystem {
    Folder rootDirectory;

    public FileSystem() {
        rootDirectory = new Folder("root");
    }

    public void addFile(IFile file) throws FileNameExistsException {
        rootDirectory.addFile(file);
    }

    public long findLargestFile() {
        return rootDirectory.findLargestFile();
    }

    public void sortBySize() {
        rootDirectory.sortBySize();
    }

    @Override
    public String toString() {
        return rootDirectory.getFileInfo(0);
    }
}

public class FileSystemTest {

    public static Folder readFolder(Scanner sc) {

        Folder folder = new Folder(sc.nextLine());
        int totalFiles = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < totalFiles; i++) {
            String line = sc.nextLine();

            if (line.startsWith("0")) {
                String fileInfo = sc.nextLine();
                String[] parts = fileInfo.split("\\s+");
                try {
                    folder.addFile(new File(parts[0], Long.parseLong(parts[1])));
                } catch (FileNameExistsException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                try {
                    folder.addFile(readFolder(sc));
                } catch (FileNameExistsException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        return folder;
    }

    public static void main(String[] args) {

        //file reading from input

        Scanner sc = new Scanner(System.in);

        System.out.println("===READING FILES FROM INPUT===");
        FileSystem fileSystem = new FileSystem();
        try {
            fileSystem.addFile(readFolder(sc));
        } catch (FileNameExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("===PRINTING FILE SYSTEM INFO===");
        System.out.println(fileSystem.toString());

        System.out.println("===PRINTING FILE SYSTEM INFO AFTER SORTING===");
        fileSystem.sortBySize();
        System.out.println(fileSystem.toString());

        System.out.println("===PRINTING THE SIZE OF THE LARGEST FILE IN THE FILE SYSTEM===");
        System.out.println(fileSystem.findLargestFile());


    }
}