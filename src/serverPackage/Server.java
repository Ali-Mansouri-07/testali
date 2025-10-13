package serverPackage;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Server {
public static void main(String[] args) {
int x=12346;
try {

ServerSocket socketserveur = new ServerSocket(12346);
System.out.print("Je suis un serveur en attente la connexion d'un client ");

Socket socket=socketserveur.accept();
System.out.print("un client est connecté \n");
DataInputStream s= new DataInputStream(socket.getInputStream());
DataOutputStream os= new DataOutputStream(socket.getOutputStream());
int nb;
   do {
       nb = s.readInt(); // lire entier du client
   if (nb != 0) {
       int resultat = nb * 5;
       os.writeInt(resultat); // envoyer le résultat
   System.out.println("Reçu: " + nb + " → envoyé: " + resultat);
   } else {
       System.out.println("Client a saisi 0 → fin de communication");
       }
   } while (nb != 0);
System.out.println(nb);
s.close();
os.close();
socket.close();
}
catch(IOException e) {
e.printStackTrace();
}

}
}