package ar.edu.itba.eda.search;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LuceneUtils {

    private static Properties properties = new Properties();

    static
    {
        try  {
                // opcion 1
                properties.load(LuceneUtils.class.getResourceAsStream("/config.txt") );

                // opcion 2
//              properties.load(LuceneUtils.class.getClassLoader().getResourceAsStream("config.txt"));

                // opcion 3
//              properties.load(Class.forName("core.LuceneUtils").getResourceAsStream("/config.txt") );

        }
        catch (Exception e) {
             System.err.println(e);
        }
    }

    public static String getPrefixDir() {
        return properties.getProperty("prefixDir");
    }

    // Ex: listFilesAbsolutePath( "/user/docs", Arrays.asList("txt", "pdf")
    // if subdir does not exist throws IOException
    public static List<String> listFilesAbsolutePath(String dir, List<String> extension) throws IOException {
        try (Stream<Path> stream = Files.list(Paths.get(dir))) {
            return stream
              .filter(file -> !Files.isDirectory(file) && file.toString().contains("."))
              .filter(file -> extension.contains( file.toString().substring(file.toString().lastIndexOf(".") + 1) ) )
              .map(Path::toFile)
              .map(f -> f.getAbsolutePath() )
              .sorted()
              .collect(Collectors.toList());
        }
    }

    // Ex: listFilesRelativePath("docs", Arrays.asList("txt", "pdf")
    // if subdir does not exist throws IOException
    public static List<String> listFilesRelativePath(String subdir, List<String> extension) throws IOException {
        return listFilesAbsolutePath(getPrefixDir() + "/" + subdir, extension);
    }

    public static void main(String[] args) throws IOException {
        String auxi= LuceneUtils.getPrefixDir();
        System.out.println( auxi + "/docs"  );

        System.out.println("Absolute Path ----");
        for (String fileName : LuceneUtils.listFilesAbsolutePath(auxi+"/docs", Arrays.asList("txt", "pdf"))) {
            System.out.println(fileName);
        }

        System.out.println("Relative Path ----");
        for (String fileName : LuceneUtils.listFilesRelativePath("docs", Arrays.asList("txt", "pdf"))) {
            System.out.println(fileName);
        }
    }

}
