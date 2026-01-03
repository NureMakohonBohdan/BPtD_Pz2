package ua.nure.pz2;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class OtpClient {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть повідомлення для шифрування: ");
        String message = scanner.nextLine();

        // Шифруємо повідомлення
        OneTimePad.OtpResult result = OneTimePad.encrypt(message);

        String cipherBase64 = result.getCipherBase64();
        String keyBase64 = result.getKeyBase64();

        System.out.println("Зашифроване повідомлення (Base64): " + cipherBase64);
        System.out.println("Ключ (Base64):                      " + keyBase64);

        // Відправляємо їх на сервер
        try (Socket socket = new Socket(host, port);
             BufferedWriter out = new BufferedWriter(
                     new OutputStreamWriter(socket.getOutputStream()))
        ) {
            out.write(cipherBase64);
            out.newLine();
            out.write(keyBase64);
            out.newLine();
            out.flush();

            System.out.println("Дані відправлено на сервер.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

