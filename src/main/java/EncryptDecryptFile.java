import java.io.*;
import java.util.Scanner;

class EncryptingWriter extends FilterWriter {
    private final int keyCode;

    public EncryptingWriter(Writer out, char key) {
        super(out);
        this.keyCode = key;
    }

    @Override
    public void write(int c) throws IOException {
        super.write(c + keyCode);
    }
}

class DecryptingReader extends FilterReader {
    private final int keyCode;

    public DecryptingReader(Reader in, char key) {
        super(in);
        this.keyCode = key;
    }

    @Override
    public int read() throws IOException {
        int c = super.read();
        if (c == -1) return -1;
        return c - keyCode;
    }
}

class CipherStreamDemo {
    public static void encrypt(String inputFile, String outputFile, char key) throws IOException {
        try (
                FileReader fr = new FileReader(inputFile);
                FileWriter fw = new FileWriter(outputFile);
                EncryptingWriter ew = new EncryptingWriter(fw, key)
        ) {
            int ch;
            while ((ch = fr.read()) != -1) {
                ew.write(ch);
            }
        }
    }

    public static void decrypt(String inputFile, String outputFile, char key) throws IOException {
        try (
                FileReader fr = new FileReader(inputFile);
                DecryptingReader dr = new DecryptingReader(fr, key);
                FileWriter fw = new FileWriter(outputFile)
        ) {
            int ch;
            while ((ch = dr.read()) != -1) {
                fw.write(ch);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Шлях до файлу: ");
        String inputFile = sc.nextLine();
        System.out.print("Шлях зашифрованого файлу: ");
        String encryptedFile = sc.nextLine();
        System.out.print("Шлях дешифрованого файлу: ");
        String decryptedFile = sc.nextLine();
        System.out.print("Ключ шифрування: ");
        char key = sc.next().charAt(0);

        // input C:\Users\JA JA\Desktop\Books.txt
        // encrypted C:\Users\JA JA\Desktop\encrypted.txt
        // decrypted C:\Users\JA JA\Desktop\decrypted.txt

        try {
            encrypt(inputFile, encryptedFile, key);
            decrypt(encryptedFile, decryptedFile, key);
            System.out.println("Файли створено.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}