/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pt.ipp.estg.pp.trab_final;
import enums.Brands;
import enums.CarType;
import enums.Models;
import enums.Origin;
import static enums.Origin.IMPORTED;
import java.io.Serializable;
import java.time.LocalDate;


/**
 * Classe abstrata que representa um veículo no sistema, contendo informações
 * como tipo, matrícula, modelo, data de matrícula, marca, número de chassis,
 * origem, número de sinistros, preço base, e código. Esta classe é serializável
 * para permitir a persistência dos dados.
 *
 * @see CarType
 * @see Models
 * @see Brands
 * @see Origin
 * @see Serializable
 */
public abstract class Vehicle implements Serializable{
    private int code;
    private CarType carType;
    private String carPlate;
    private Models model;
    private LocalDate date;
    private Brands brand;
    private String chassisNumber;
    private Origin origin;
    private int numberOfClaims;
    private double basePrice;
    
    
    /**
     * Construtor da classe Vehicle.
     *
     * @param carType O tipo de carro (CarType) do veículo.
     * @param carPlate A matrícula do veículo.
     * @param model O modelo do veículo.
     * @param date A data de matrícula do veículo.
     * @param brand A marca do veículo.
     * @param chassisNumber O número de chassis do veículo.
     * @param origin A origem do veículo (nacional ou importado).
     * @param basePrice O preço base do veículo.
     */
    public Vehicle(CarType carType, String carPlate, Models model, LocalDate date, Brands brand, String chassisNumber, Origin origin, double basePrice){
        this.carType = carType;
        this.carPlate = carPlate;
        this.model = model;
        this.date = date;
        this.brand = brand;
        this.chassisNumber = chassisNumber;
        this.origin = origin;
        this.numberOfClaims = 0;
        this.basePrice = basePrice;
    }

    /**
     * Retorna o código do veículo.
     *
     * @return O código do veículo.
     */
    public int getCode() {
        return code;
    }
    
    /**
     * Define o código do veículo.
     *
     * @param code O código do veículo.
     */
    public void setCode(int code){
        this.code = code;
    }

    /**
     * Retorna o número de chassis do veículo.
     *
     * @return O número de chassis do veículo.
     */
    public String getChassisNumber() {
        return chassisNumber;
    }

    /**
     * Define o número de chassis do veículo.
     *
     * @param chassisNumber O número de chassis do veículo.
     */
    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    /**
     * Retorna a origem do veículo.
     *
     * @return A origem do veículo.
     */
    public Origin getOrigin() {
        return origin;
    }

    /**
     * Define a origem do veículo.
     *
     * @param origin A origem do veículo.
     */
    public void setOrigin(Origin origin) {
        this.origin = origin;
    }
    
    
    /**
     * Converte as informações do veículo em uma representação de string
     * formatada.
     */
    public void vehicleToString(){
        System.out.println();
        System.out.println("---------------------------------------------");
        System.out.println("Código: " + this.code);
        switch(this.carType){
            case CAR: 
                System.out.println("Tipo: Ligeiro de passageiros");
                break;
                case MOTORCYCLE: 
                System.out.println("Tipo: Motociclo");
                break;
                case GOODS_VEHICLE: 
                System.out.println("Tipo: Ligeiro de mercadorias");
                break;
                case HEAVY_VEHICLE: 
                System.out.println("Tipo: Pesado");
                break;
        }
        System.out.println("Matricula: " + this.getCarPlate());
        System.out.println("Modelo: " + this.getModel());
        System.out.println("Data da matricula: " + this.date.toString());
        System.out.println("Marca: " + this.getBrand());
        System.out.println("Número de chassis: " + this.chassisNumber);
        if(this.origin == IMPORTED){
            System.out.println("Origem: importado");
        }else{
            System.out.println("Origem: nacional");
        }
        System.out.println("Preço base: " + this.basePrice);
    }
    
    
    /**
     * Método abstrato para converter as informações do veículo em uma
     * representação de string formatada.
     */
    public abstract void thisVehicleToString();

    /**
     * Retorna o número de sinistros do veículo.
     *
     * @return O número de sinistros do veículo.
     */
    public int getNumberOfClaims() {
        return numberOfClaims;
    }

    /**
     * @param numberOfClaims the numberOfClaims to set
     */
    public void setNumberOfClaims(int numberOfClaims) {
        this.numberOfClaims = numberOfClaims;
    }
    
    
     /**
     * Método abstrato para obter o fator de depreciação do veículo.
     *
     * @return O fator de depreciação do veículo.
     */
    public abstract double getDepreciationFactor();
    
    
    /**
     * Método abstrato para obter o valor atual do veículo.
     *
     * @return O valor atual do veículo.
     */
    public abstract double getCurrentValue();

    /**
     * @return the date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * @param date the date to set
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * @return the basePrice
     */
    public double getBasePrice() {
        return basePrice;
    }

    /**
     * @return the carType
     */
    public CarType getCarType() {
        return carType;
    }

    /**
     * @return the carPlate
     */
    public String getCarPlate() {
        return carPlate;
    }

    /**
     * @return the model
     */
    public Models getModel() {
        return model;
    }

    /**
     * @return the brand
     */
    public Brands getBrand() {
        return brand;
    }
    
}
