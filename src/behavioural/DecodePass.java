package behavioural;

//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.util.Arrays;
//import java.util.Base64;
//import java.util.HexFormat;
//import java.util.zip.ZipEntry;
//import java.util.zip.ZipInputStream;


import module java.base;

public class DecodePass {

    public static void decodeAndLogPass(String base64Pass) throws IOException {

        // Step 1: Decode Base64 into ZIP bytes
        byte[] pkpassBytes = Base64.getDecoder().decode(base64Pass);

        System.out.println("Decoded PKPass size: " + pkpassBytes.length + " bytes");

        // Step 2: Extract ZIP entries
        try (ZipInputStream zipInputStream =
                     new ZipInputStream(new ByteArrayInputStream(pkpassBytes))) {

            ZipEntry entry;

            while ((entry = zipInputStream.getNextEntry()) != null) {

                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

                zipInputStream.transferTo(outputStream);

                byte[] fileBytes = outputStream.toByteArray();

                System.out.println("\n========================================");
                System.out.println("File name: " + entry.getName());
                System.out.println("File size: " + fileBytes.length + " bytes");

                // Step 3: Print file contents
                if (entry.getName().endsWith(".json")) {

                    System.out.println("File content:\n" +
                            new String(fileBytes, StandardCharsets.UTF_8));

                } else if ("signature".equals(entry.getName())) {

                    System.out.println("Signature (Base64):\n" +
                            Base64.getEncoder().encodeToString(fileBytes));

                } else {

                    System.out.println("Binary file detected: " + entry.getName());

                    String hex = HexFormat.of().formatHex(
                            Arrays.copyOf(fileBytes, Math.min(fileBytes.length, 20))
                    );

                    System.out.println("First 20 bytes (hex): " + hex);
                }

                zipInputStream.closeEntry();
            }
        }
    }

}
