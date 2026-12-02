package edu.gcu.cst239.sharma.saniya.milestone_app.server;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import edu.gcu.cst239.sharma.saniya.milestone_app.services.ProductCommandService;
import edu.gcu.cst239.sharma.saniya.milestone_app.services.InventoryService;
public class ProductStoreServerWorker implements Runnable {

   
    private final Socket clientSocket;


    private final ProductCommandService productCommandService;


    public ProductStoreServerWorker(
        Socket clientSocket, InventoryService inventoryService){

      
    this.clientSocket = clientSocket;
    this.productCommandService = new ProductCommandService(inventoryService);
}
   /**
 * Handles communication with a connected client.
 */
@Override
public void run() {
    Socket socket = clientSocket;
        System.out.println("Client connected: " + socket.getRemoteSocketAddress());
        try (socket;
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {

            String message;
            while ((message = input.readLine()) != null) {

                System.out.println("Received: " + message);
                
                if (message.equals(".")) {
                    output.println("Goodbye");
                    break;
                }
                output.println(productCommandService.processMessage(message));
            }
        } catch (IOException ex) {
            System.err.println("Client error: " + ex.getMessage());
        }
        System.out.println("Client disconnected");
    }
}

    

