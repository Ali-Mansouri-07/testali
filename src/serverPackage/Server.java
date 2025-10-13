package serverPackage;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class Server {
    public static void main(String[] args) {
        try {
            InetAddress bindAddress = InetAddress.getByName("0.0.0.0");
            InetSocketAddress socketAddress = new InetSocketAddress(bindAddress, 12347);
            ServerSocket socketserveur = new ServerSocket();
            socketserveur.bind(socketAddress);

            System.out.println("Serveur en attente...");
            Socket socket = socketserveur.accept();
            System.out.println("Client connecté : " + socket.getInetAddress());

            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            while (true) {
                int choix = in.readInt();
                if (choix == 0) {
                    System.out.println("Fin de la communication.");
                    break;
                }

                int x = in.readInt();
                int resultat = 0;

                switch (choix) {
                    case 1:
                        resultat = x + 5;
                        break;
                    case 2:
                        resultat = x - 5;
                        break;
                    case 3:
                        resultat = x * 5;
                        break;
                    case 4:
                        if (5 != 0) {
                            resultat = x / 5;
                        }
                        break;
                    default:
                        resultat = 0;
                }

                out.writeInt(resultat);
                System.out.println("Operation " + choix + ": " + x + " -> " + resultat);
            }

            in.close();
            out.close();
            socket.close();
            socketserveur.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}