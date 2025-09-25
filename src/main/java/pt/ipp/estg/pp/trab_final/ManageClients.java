package pt.ipp.estg.pp.trab_final;

import enums.Origin;
import java.util.ArrayList;
import java.io.*;
import java.io.Serializable;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * A classe ManageClients representa um gestor para uma lista de clientes.
 * Fornece métodos para obter e definir a lista de clientes. Esta classe é
 * Serializable para suportar a serialização de objetos.
 */
public class ManageClients implements Serializable {

    
    /**
     * A lista de clientes gerenciada por esta classe.
     */
    private ArrayList<Client> clientList;
    private int count;

    /**
     * Constrói uma nova instância de ManageClients com uma lista de clientes
     * vazia e uma contagem definida como 1.
     */
    public ManageClients() {
        this.clientList = new ArrayList<>();
        this.count = 1;
    }

    /**
     * Obtém a lista de clientes gerenciada por esta classe.
     *
     * @return A lista de clientes.
     */
    public ArrayList getClients() {
        return this.clientList;
    }

    
    /**
     * Define a lista de clientes gerenciada por esta classe.
     *
     * @param clientes A lista de clientes a ser definida.
     */
    public void setClients(List<Client> clients) {
    this.clientList = new ArrayList<>(clients);
}

    /**
     * Função para adicionar um novo cliente
     *
     * @param name
     * @param address
     * @param contact
     */
    public void addClient(String name, String address, int contact) {
        Client newClient = new Client(name, address, contact, this.count++);
        this.clientList.add(newClient);
        System.out.println("O seu Id de cliente é: " + newClient.getCode());
        System.out.println("Cliente registado com sucesso!");
    }

    /**
     * Função para descobrir se os dados inseridos são de um cliente já
     * existente
     *
     * @param name
     * @param adress
     * @param contact
     * @return true se existir/ false se não existir
     */
    public boolean alreadyExists(String name, String adress, int contact) {
        boolean alreadyExists = false;

        for (int i = 0; i < this.clientList.size(); i++) {
            if (name == this.clientList.get(i).getName() && adress == this.clientList.get(i).getAddress()
                    && contact == this.clientList.get(i).getContact()) {
                alreadyExists = true;
            }
        }
        return alreadyExists;
    }

    /**
     * Função para descobrir se o cliente com o code introducido existe
     *
     * @param code
     * @return
     */
    public boolean clientExits(int code) {
        boolean exists = false;
        for (int i = 0; i < this.clientList.size(); i++) {
            if (code == this.getClient(i).getCode()) {
                exists = true;
            }
        }
        return exists;
    }

    /**
     * Função para encontrar a localização de um cliente no array clientList
     *
     * @param code código do cliente
     * @return -1 se o código não existir, ou a posição no array
     */
    public int findClient(int code) {
        int pos = -1;
        for (int i = 0; i < clientList.size(); i++) {
            if (clientList.get(i).getCode() == code) {
                pos = i;
            }
        }
        return pos;
    }

    /**
     *
     * @param pos
     * @return
     */
    public Client getClient(int pos) {
        return this.clientList.get(pos);
    }

    /**
     * Função para eliminar um cliente no clientList
     *
     * @param pos posição do cliente no array
     */
    public void removeClient(int pos) {
        clientList.remove(pos);
    }

    /**
     * Função para editar um nome de um cliente
     *
     * @param pos posição na clientList do cliente
     * @param name novo nome do cliente
     */
    public void editName(int pos, String name) {
        clientList.get(pos).setName(name);
    }

    /**
     * Função para editar o endereço de um cliente
     *
     * @param pos posição na clientList do cliente
     * @param address novo endereço do cliente
     */
    public void editAdress(int pos, String address) {
        clientList.get(pos).setAddress(address);
    }

    /**
     * Função para editar o endereço de um cliente
     *
     * @param pos posição na clientList do cliente
     * @param contact novo contacto do cliente
     */
    public void editContact(int pos, int contact) {
        clientList.get(pos).setContact(contact);
    }

    public void clientsToString() {
        for (int i = 0; i < this.clientList.size(); i++) {
            clientList.get(i).clientToString();
        }
    }

    /**
     *
     * @param pos
     * @param vehicle
     */
    public void addVehicleToClient(int pos, Vehicle vehicle) {
        this.clientList.get(pos).addVehicle(vehicle);
    }

    /**
     *
     * @param pos
     * @param vehicle
     */
    public void removeVehicleToClient(int pos, Vehicle vehicle) {
        this.clientList.get(pos).removeVehicle(vehicle);
    }

    /**
     * Função para descobrir se o veiculo com o code introducido existe
     *
     * @param clientCode
     * @param code
     * @return
     */
    public int vehicleExits(int clientCode, int code) {
        int exists = -1;
        ArrayList<Vehicle> vehicles = this.clientList.get(clientCode).getVehicles();
        for (int i = 0; i < vehicles.size(); i++) {
            if (code == vehicles.get(i).getCode()) {
                exists = i;
            }
        }
        return exists;
    }
    
    /**
     * Obtém uma lista de todos os veículos de todos os clientes.
     *
     * @return Uma lista contendo todos os veículos de todos os clientes.
     */
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> allVehicles = new ArrayList<>();

        for (Client client : clientList) {
            allVehicles.addAll(client.getVehicles());
        }

        return allVehicles;
    }
}
