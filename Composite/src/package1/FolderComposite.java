package package1;

import java.util.ArrayList;
import java.util.List;

public class FolderComposite implements FileComponent{
    private final List<FileComponent> children;

    public FolderComposite() {
        children = new ArrayList<>();
    }

    public void add(FileComponent fileComponent) {
        children.add(fileComponent);
    }

    public void remove(FileComponent fileComponent) {
        children.remove(fileComponent);
    }
    @Override
    public void showDetails() {
        for (FileComponent fileComponent : children) {
            fileComponent.showDetails();
        }
    }
}
