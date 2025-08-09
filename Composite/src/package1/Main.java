package package1;

public class Main {
    public static void main(String[] args) {
        FileLeaf fileLeaf1 = new FileLeaf("abc.txt");
        FileLeaf fileLeaf2 = new FileLeaf("def.txt");
        FolderComposite folderComposite = new FolderComposite();
        folderComposite.add(fileLeaf1);
        folderComposite.add(fileLeaf2);
        FileLeaf fileLeaf3 = new FileLeaf("ghi.txt");
        FolderComposite folderComposite1 = new FolderComposite();
        folderComposite1.add(folderComposite);
        folderComposite1.add(fileLeaf3);
        folderComposite1.showDetails();
    }
}