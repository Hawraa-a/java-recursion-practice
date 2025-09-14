import java.io.File;

class FileFinder {
    /*public static void main(String[] args) {
        FileFinder file = new FileFinder();
        File root = new File("C:\\Users\\CodeLine\\code_creators_git\\from_Hawraa");
        String fileName = "NotString.java";
        System.out.println(file.findFileByName(root, fileName));
    }*/

    public File findFileByName(File rootDir, String fileName) {
        if (!rootDir.isDirectory()) {
            return null;
        }
        File[] files = rootDir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().equals(fileName)) {
                    return file;
                }
                if (file.isDirectory()) {
                    return findFileByName(file, fileName);
                }
            }
        }
        return null;
    }
}