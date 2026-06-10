
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer(){
        return (clientSocket)->{//this is accept method ,the accept method in the Consumer is getting overrided here
            try {
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello From The Server");
                // BufferedReader fromClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                // fromClient.close();
                toClient.close();
                clientSocket.close();
            } 
            catch (IOException e) {
                e.printStackTrace();
            }
        };
    }
    public static void main(String[] args) {
        int port=8010;
        Server server=new Server();
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(10000);
            System.out.println("Server Is Listening On Port :"+port);
            while (true) { 
                Socket acceptedSocket=serverSocket.accept();
                Thread thread = new Thread(()->server.getConsumer().accept(acceptedSocket));
                thread.start();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
