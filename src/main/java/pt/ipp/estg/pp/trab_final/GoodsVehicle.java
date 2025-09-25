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
public class GoodsVehicle extends Vehicle {

    private int capacity;

    /**
     * Construtor da classe GoodsVehicle.
     *
     * @param carType        O tipo de carro (CAR, MOTORCYCLE, GOODS_VEHICLE).
     * @param carPlate       A placa do carro.
     * @param model          O modelo do carro.
     * @param date           A data de fabricação do carro.
     * @param brand          A marca do carro.
     * @param chassisNumber  O número do chassi do carro.
     * @param origin         A origem do carro (NATIONAL, IMPORTED).
     * @param basePrice      O preço base do carro.
     */
    public GoodsVehicle(CarType carType, String carPlate, Models model, LocalDate date, Brands brand, String chassisNumber, Origin origin, double basePrice) {
        super(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
    }

    /**
     * Obtém a capacidade de carga do veículo.
     *
     * @return A capacidade de carga do veículo em quilogramas.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Define a capacidade de carga do veículo.
     *
     * @param capacity A nova capacidade de carga do veículo em quilogramas.
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    
    /**
     * Obtém o fator de depreciação com base no tipo de carro e idade em meses.
     *
     * @return O fator de depreciação do veículo.
     */
    @Override
    public double getDepreciationFactor() {
        int months = calculateAgeInMonths();

        switch (this.getCarType()) {
            case CAR:
                double annualDepreciation = 0.01 * months;
                double monthlyDepreciation = annualDepreciation / 12;
                return Math.max(0, monthlyDepreciation);
            case MOTORCYCLE:
                return 0.01 * months;
            case GOODS_VEHICLE:
                double baseDepreciation = 50 + 0.01 * months;
                return Math.max(0, baseDepreciation);
            default:
                return 0;
        }
    }
    
    
    /**
     * Obtém o valor atual do veículo, considerando o fator de depreciação.
     *
     * @return O valor atual do veículo em euros.
     */
    @Override
    public double getCurrentValue() {
        double depreciationFactor = getDepreciationFactor();
        if (this.getCarType() == CarType.CAR) {
            return Math.max(0, this.getBasePrice() - depreciationFactor);
        }

        return this.getBasePrice() - depreciationFactor;
    }
    
    
    /**
     * Calcula a idade do veículo em meses com base na data de fabricação.
     *
     * @return A idade do veículo em meses.
     */
    private int calculateAgeInMonths() {
        LocalDate date = this.getDate();
        LocalDate today = LocalDate.now();
        return (today.getYear() - date.getYear()) * 12 + today.getMonthValue() - date.getMonthValue();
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

        System.out.println("Capacidade (kg): " + this.capacity);
        System.out.println("Valor de depreciação (mensal): " + this.getDepreciationFactor() + " euros.");
        System.out.println("Valor atual do veículo: " + this.getCurrentValue() + " euros.");
        System.out.println("---------------------------------------------");
        System.out.println();
    }

}
