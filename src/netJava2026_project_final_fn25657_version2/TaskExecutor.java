package netJava2026_project_final_fn25657_version2;

import java.io.*;
import java.net.URL;
import java.util.zip.*;

public class TaskExecutor {

    public static String execute(TaskStore.TaskInfo task) throws Exception {

        switch (task.type) {

            case "zip":
                return createZip();

            case "unzip":
                return unzip(task.outputFile);

            case "merge":
                return mergeFiles(task.outputFile);

            case "picture":
                return downloadPicture();

            case "read":
                return readText();

            default:
                return "Unknown task type";
        }
    }

    private static String createZip() throws Exception {
        String zipName = "Zip.zip";

        FileOutputStream fos = new FileOutputStream(zipName);
        ZipOutputStream zipOut = new ZipOutputStream(fos);

        String[] files = {"zip1.txt", "zip2.txt", "zip3.txt"};

        for (String srcFile : files) {
            File fileToZip = new File(srcFile);
            FileInputStream fis = new FileInputStream(fileToZip);
            ZipEntry zipEntry = new ZipEntry(fileToZip.getName());
            zipOut.putNextEntry(zipEntry);

            byte[] bytes = new byte[1024];
            int length;
            while ((length = fis.read(bytes)) >= 0) {
                zipOut.write(bytes, 0, length);
            }
            fis.close();
        }

        zipOut.close();
        fos.close();
        return zipName;
    }

    private static String unzip(String zipFile) throws Exception {

        if (zipFile == null)
            throw new Exception("No ZIP file created yet");

        String folderName = "Unzip";

        File destDir = new File(folderName);
        destDir.mkdirs();

        byte[] buffer = new byte[1024];
        ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile));
        ZipEntry zipEntry = zis.getNextEntry();

        while (zipEntry != null) {
            File newFile = new File(destDir, zipEntry.getName());
            newFile.getParentFile().mkdirs();

            FileOutputStream fos = new FileOutputStream(newFile);
            int len;
            while ((len = zis.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }
            fos.close();
            zipEntry = zis.getNextEntry();
        }

        zis.closeEntry();
        zis.close();
        return folderName;
    }

    private static String mergeFiles(String folderName) throws Exception {

        if (folderName == null)
            throw new Exception("No folder from unzip");

        File folder = new File(folderName);
        File[] files = folder.listFiles();

        String mergedName = "merged.txt";
        PrintWriter pw = new PrintWriter(new FileOutputStream(mergedName));

        for (File f : files) {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                pw.println(line);
            }
            br.close();
        }

        pw.close();
        return mergedName;
    }

    private static String downloadPicture() throws Exception {
        String fileName = "flower.jpg";
        String urlString = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/49/Flower_jtca001.jpg/640px-Flower_jtca001.jpg";

        try {
            URL url = new URL(urlString);
            InputStream in = url.openStream();
            FileOutputStream out = new FileOutputStream(fileName);

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            in.close();
            out.close();

            return fileName;

        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Failed to download picture: " + e.getMessage());
        }
    }


    private static String readText() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("Text.txt"));
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            sb.append(line).append("\n");
        }

        br.close();
        return sb.toString();
    }
}
