/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pt.ipp.estg.pp.trab_final;

import enums.Brands;
import enums.CarType;
import enums.Models;
import enums.Origin;
import java.time.LocalDate;

/**
 *
 * @author deboc
 */
public class Motorcycle extends Vehicle {
    private int numberOfWheels;
    
    public Motorcycle(CarType carType, String carPlate, Models model, LocalDate date, Brands brand, String chassisNumber, Origin origin, double basePrice){
        super(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
    }
    
    /**
     * Devolove o valor mensal de depreciação
     * @return valor mensal de depreciação
     */
    @Override
    public double getDepreciationFactor() {
        double depreciation = this.getBasePrice() * 0.01;
        return depreciation;
    }

    /**
     * Devolve o valor atual do motociclo
     * @return 
     */
    @Override
    public double getCurrentValue() {
        double depreciation = this.getDepreciationFactor();
        LocalDate date = this.getDate();
        LocalDate today = LocalDate.now();
        int months = today.getMonthValue() - date.getMonthValue();
        int years = today.getYear() - date.getYear();
        
        double finalValue = this.getBasePrice() - (depreciation * months);
        finalValue = finalValue - (years * (depreciation * 12));
        return finalValue;
    }

    /**
     * @return the numberOfWheels
     */
    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    /**
     * @param numberOfWheels the numberOfWheels to set
     */
    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    
    /**
     * Mostra mais alguns dados específicos dos motociclos
     * 
     */
    @Override
    public void thisVehicleToString() {
        this.vehicleToString();
        System.out.println("Número de rodas: " + this.numberOfWheels);
        System.out.println("Valor de depreciação (mensal): " + this.getDepreciationFactor());
        System.out.println("Valor atual do veículo: " + this.getCurrentValue());
        System.out.println("---------------------------------------------");
        System.out.println();
    }
    
}
