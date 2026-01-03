package ua.nure.pz2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class OtpServer {

    public static void main(String[] args) {
        int port = 5000;
        System.out.println("OTP Server стартує на порту " + port + "...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Очікування підключення клієнта...");

            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader in = new BufferedReader(
                         new InputStreamReader(clientSocket.getInputStream()))
            ) {
                System.out.println("Клієнт підключився: " + clientSocket.getInetAddress());

                // 1-й рядок - шифртекст в Base64
                String cipherBase64 = in.readLine();
                // 2-й рядок - ключ в Base64
                String keyBase64 = in.readLine();

                System.out.println("Отриманий шифртекст (Base64): " + cipherBase64);
                System.out.println("Отриманий ключ (Base64):      " + keyBase64);

                String decrypted = OneTimePad.decrypt(cipherBase64, keyBase64);
                System.out.println("Розшифроване повідомлення:    " + decrypted);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

