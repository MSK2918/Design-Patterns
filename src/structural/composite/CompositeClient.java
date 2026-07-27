package structural.composite;


import java.util.ArrayList;
import java.util.List;

interface FileSystemItem {
    void ls(int indent);

    void openAll(int indent);

    int getSize();

    FileSystemItem cd(String name);

    String getName();

    Boolean isFolder();
}

class File implements FileSystemItem {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void ls(int indent) {
        System.out.println(name);
    }

    @Override
    public void openAll(int indent) {
        System.out.println("- " + name);
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public FileSystemItem cd(String name) {
        return null;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Boolean isFolder() {
        return false;
    }
}

class Folder implements FileSystemItem {

    private String name;
    private List<FileSystemItem> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public Folder(List<FileSystemItem> children) {
        this.children = children;
    }

    public void add(FileSystemItem item) {
        children.add(item); // add either file or folder in file system
    }

    @Override
    public void ls(int indent) {
        for (FileSystemItem child : children) {
            if (child.isFolder())
                System.out.println("+ " + child.getName());
            else
                System.out.println("- " + child.getName());
        }
    }

    @Override
    public void openAll(int indent) {
        System.out.println("+ " + name);
        for (FileSystemItem child : children) {
            child.openAll(indent + 4);
        }
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemItem child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }

    @Override
    public FileSystemItem cd(String targetName) {
        for (FileSystemItem child : children) {
            if (child.isFolder() && child.getName().equals(targetName))
                return child;
        }
        // not found folder or file name with targetName
        return null;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Boolean isFolder() {
        return true;
    }
}


public class CompositeClient {

    public static void execute() {
        // build root directory
        Folder root = new Folder("root");
        root.add(new File("file1.txt", 1));
        root.add(new File("file2.txt", 1));

        Folder docs = new Folder("docs");
        docs.add(new File("doc1.doc", 1));
        docs.add(new File("doc2.doc", 1));

        // add folder2 in root
        root.add(docs);

        Folder images = new Folder("images");
        images.add(new File("image1.jpg", 1));
        images.add(new File("image2.jpg", 1));

        root.add(images);


        // open all files and folders under root , go in depth
//        root.openAll(0);

        // open al files and folders under root, dont go in depth
//        root.ls(1);

        // gets total size of root (size of root will be calculated based on files)
        System.out.println(root.getSize());

        // get root directory name
//        System.out.println(root.getName());

        // cd command to change directory and list all files from that directory
//        FileSystemItem cwd = root.cd("docs");
//
//        if (cwd != null)
//            cwd.ls(1);
//        else
//            System.out.println("cant do cd");

    }
}
