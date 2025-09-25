package pt.ipp.estg.pp.trab_final;
import java.io.Serializable;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import enums.CarType;
import enums.Origin;
import java.util.ArrayList;
/**
 *
 * @author joseventura
 */
public class Client implements Serializable{
    private int code;
    private String name;
    private String address;
    private int contact;
    private ArrayList<Vehicle> vehicles;
    private int vehiclesCount = 1;
    
    
    /**
     * Construtor da classe Client.
     *
     * @param name O nome do cliente.
     * @param address O endereço do cliente.
     * @param contact O número de contato do cliente.
     * @param code O código único atribuído ao cliente.
     */
    public Client(String name, String address, int contact, int code) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.code = code;
        this.vehicles = new ArrayList<>();
    }
    
    /**
     * Obtém o código do cliente.
     *
     * @return O código do cliente.
     */
    public int getCode() {
        return code;
    }

    /**
     * Obtém o nome do cliente.
     *
     * @return O nome do cliente.
     */
    public String getName() {
        return name;
    }

    /**
     * Define o nome do cliente.
     *
     * @param name O novo nome do cliente.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtém o endereço do cliente.
     *
     * @return O endereço do cliente.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Define o endereço do cliente.
     *
     * @param address O novo endereço do cliente.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Obtém o número de contato do cliente.
     *
     * @return O número de contato do cliente.
     */
    public int getContact() {
        return contact;
    }

    /**
     * Define o número de contato do cliente.
     *
     * @param contact O novo número de contato do cliente.
     */
    public void setContact(int contact) {
        this.contact = contact;
    }
    
    /**
     * Converte as informações básicas do cliente para uma representação de
     * string. Esta função exibe o código, nome, endereço e contato do cliente
     * no console.
     */
    public void clientToString() {
        System.out.println();
        System.out.println("---------------------------------------------");
        System.out.println("Id: " + this.code);
        System.out.println("Nome: " + this.name);
        System.out.println("Endereço: " + this.address);
        System.out.println("Contacto: " + this.contact);
        System.out.println("---------------------------------------------");
        System.out.println();
    }

    /**
     * Obtém a lista de veículos associada ao cliente.
     *
     * @return A lista de veículos do cliente.
     */
    public ArrayList getVehicles() {
        return vehicles;
    }
    
    /**
     * Obtém um veículo específico com base no código fornecido.
     *
     * @param code O código do veículo desejado.
     * @return O veículo correspondente ao código fornecido.
     */
    public Vehicle getVehicle(int code){
        int pos = code - 1;
        return this.vehicles.get(pos);
    }
    
   /**
     * Adiciona um novo veículo à lista de veículos do cliente.
     *
     * @param vehicle O veículo a ser adicionado.
     */
    public void addVehicle(Vehicle vehicle){
        vehicle.setCode(this.vehiclesCount);
        this.vehicles.add(vehicle);
        this.vehiclesCount++;
    }
    
    /**
     * Remove um veículo específico da lista de veículos do cliente.
     *
     * @param vehicle O veículo a ser removido.
     */
    public void removeVehicle(Vehicle vehicle){
        this.vehicles.remove(vehicle);
    }
    
    /**
     * Converte as informações detalhadas de todos os veículos do cliente para
     * uma representação de string. Esta função chama o método
     * {@code thisVehicleToString} para cada veículo na lista e exibe no
     * console.
     */
    public void vehiclesToString(){
        for(int i=0; i<this.vehicles.size(); i++){
            this.vehicles.get(i).thisVehicleToString();
        }
    }
}
