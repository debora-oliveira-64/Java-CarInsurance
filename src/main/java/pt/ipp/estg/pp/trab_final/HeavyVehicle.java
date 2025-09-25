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
* Representa um veículo pesado, estendendo a classe {@link Vehicle}.
 *
 * Esta classe adiciona a funcionalidade específica para veículos pesados,
 * incluindo o fator de depreciação e o cálculo do valor atual do veículo.
 *
 * @see Vehicle
 */
public class HeavyVehicle extends Vehicle{
    private int capacity;
    
    
    /**
     * Construtor da classe HeavyVehicle.
     *
     * @param carType        O tipo de carro (CAR, MOTORCYCLE, HEAVY_VEHICLE).
     * @param carPlate       A placa do carro.
     * @param model          O modelo do carro.
     * @param date           A data de fabricação do carro.
     * @param brand          A marca do carro.
     * @param chassisNumber  O número do chassi do carro.
     * @param origin         A origem do carro (NATIONAL, IMPORTED).
     * @param basePrice      O preço base do carro.
     */
    public HeavyVehicle(CarType carType, String carPlate, Models model, LocalDate date, Brands brand, String chassisNumber, Origin origin, double basePrice){
        super(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
    }
    
    
    /**
     * Obtém o fator de depreciação específico para veículos pesados.
     *
     * @return O fator de depreciação do veículo pesado.
     */
    @Override
    public double getDepreciationFactor() {
        double depreciation = this.getBasePrice() * 0.01;
        depreciation += 50;
        return depreciation;
    }
    
    
    /**
     * Obtém o valor atual do veículo pesado, considerando o fator de depreciação.
     *
     * @return O valor atual do veículo pesado.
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
     * @return the capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * @param capacity the capacity to set
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    
    /**
     * Converte as informações detalhadas do veículo de mercadorias para uma representação de string.
     * Esta função chama o método {@code thisVehicleToString} da superclasse {@link Vehicle}
     * para obter as informações básicas do veículo e adiciona informações específicas de um veículo de mercadorias.
     * A representação de string é formatada e exibida no console.
     */
    @Override
    public void thisVehicleToString() {
        this.vehicleToString();
        System.out.println("Capacidade de carga (kg): " + this.capacity);
        System.out.println("Valor de depreciação (mensal): " + this.getDepreciationFactor());
        System.out.println("Valor atual do veículo: " + this.getCurrentValue());
        System.out.println("---------------------------------------------");
        System.out.println();
    }
}
