package Pattern.FileSystem;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystem{
    List<FileSystem> fileSystemList;
    String directoryName;
    public Directory(String directoryName){
        this.directoryName = directoryName;
        fileSystemList = new ArrayList<>();
    }
    @Override
    public void ls() {
        System.out.println("The directory name is:"+directoryName);
        for(FileSystem fs:fileSystemList){
            fs.ls();
        }
    }
    public void add(FileSystem fileSystemObj){
        fileSystemList.add(fileSystemObj);
    }
}
