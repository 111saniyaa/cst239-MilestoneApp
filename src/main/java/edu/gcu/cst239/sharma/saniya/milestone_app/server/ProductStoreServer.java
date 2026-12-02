package edu.gcu.cst239.sharma.saniya.milestone_app.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import edu.gcu.cst239.sharma.saniya.milestone_app.services.InventoryManager;
import edu.gcu.cst239.sharma.saniya.milestone_app.services.InventoryService; 


/**
 * 
 * ProductStoreServer is a simple server application that listens for client connections and processes commands related to product inventory management.
 * It uses the ProductCommandService to handle incoming commands and manage the inventory through the InventoryManager.
 * 
 */
public class ProductStoreServer{
private final InventoryService inventoryService;

/**
 * Initializes the server with the shared inventory.
 *
 * @param inventoryService the shared inventory service
 */
public ProductStoreServer(InventoryService inventoryService) {
    this.inventoryService = inventoryService;
}
    /**
     * 
     * Starts the server and listens for incoming client connections on the specified port.
     * For each connected client, it creates a new thread to handle communication.
     * @param port
     */
    public void start(int port) {
        System.out.println("Server listening on port " + port);
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();

ProductStoreServerWorker worker =
    new ProductStoreServerWorker(clientSocket, inventoryService);

Thread thread = new Thread(worker);
thread.start();

            }
        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
        }
    }

    /**
     * 
     * Handles communication with a connected client.
     * @param socket the client socket
     */
   

    /**
     * 
     * The main method initializes the InventoryManager and ProductCommandService, then starts the ProductStoreServer on port 5050.
     * @param args
     */
    public static void main(String[] args) {
    System.out.println("Product Store Server - Saniya Sharma");

    InventoryService inventoryService = new InventoryManager();

    new ProductStoreServer(inventoryService).start(5050);
}
}



