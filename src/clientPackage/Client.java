package clientPackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) throws UnknownHostException, IOException {
		// TODO Auto-generated method stub
	
		System.out.println("Je suis un client pas encore connecté…");
		Socket socket = new Socket("localhost",1234);
		System.out.println("je suis un client connecté");
		
		
		Scanner s = new Scanner(System.in);
		System.out.println("donner un nbre : ");
		int x=s.nextInt();
		
		OutputStream os = socket.getOutputStream();
		os.write(x);
		InputStream is = socket.getInputStream();
		int nb=is.read();
		System.out.println(nb);
		
		socket.close();
		
		
	}

}
