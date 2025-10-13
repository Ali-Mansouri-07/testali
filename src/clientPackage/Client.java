package clientPackage;

import java.net.ServerSocket;

import java.net.Socket;

import java.io.DataInputStream;

import java.io.DataOutputStream;

import java.io.IOException;

import java.io.InputStream;

import java.io.OutputStream;

import java.util.Scanner;



public class Client {

	public static void main(String[] args) throws Exception {

		try {

			System.out.print("Je suis un client pas encore connecté…");

			Socket socket =new Socket("localhost",12346);

			System.out.print("un client est connecté \n");

			DataOutputStream os= new DataOutputStream(socket.getOutputStream());

			DataInputStream s= new DataInputStream(socket.getInputStream());

			Scanner scanner= new Scanner(System.in);

			int nb;

			do {

				System.out.print("entrez un entier:");

				nb=scanner.nextInt();

				os.writeInt(nb);

				if(nb !=0) {

					int resultat=s.readInt();

					System.out.println("resultat reçu:"+resultat);

				}

			}while(nb !=0);

			System.out.println("fin de communication");

			scanner.close();

			os.close();

			s.close();

			socket.close();

		}

		catch(IOException e) {

			System.err.println("impossible de se connecter au serveur");

			e.printStackTrace();

		}

		

		}



}