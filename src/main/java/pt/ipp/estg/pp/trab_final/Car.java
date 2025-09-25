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
public class Car extends Vehicle{
    private int numberOfSeats;
    
    /**
     * Construtor da classe Car.
     *
     * @param carType O tipo de carro (CAR, MOTORCYCLE, HEAVY_VEHICLE,
     * GOODS_VEHICLE).
     * @param carPlate A placa do carro.
     * @param model O modelo do carro.
     * @param date A data de fabricação do carro.
     * @param brand A marca do carro.
     * @param chassisNumber O número do chassi do carro.
     * @param origin A origem do carro (NATIONAL, IMPORTED).
     * @param basePrice O preço base do carro.
     */
    
    public Car(CarType carType, String carPlate, Models model, LocalDate date, Brands brand, String chassisNumber, Origin origin, double basePrice){
        super(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
        
    }
    
    /**
     * Obtém o fator de depreciação com base no tipo de carro e idade em meses.
     *
     * @return O fator de depreciação do carro.
     * @throws UnsupportedOperationException Se o tipo de veículo não estiver
     * definido.
     */
    public double getDepreciationFactor() {
        double depreciation;
        int ageInMonths = calculateAgeInMonths();
       
        switch (getCarType()) {
            case CAR:
                depreciation = ageInMonths * 0.01;
                break;
            case MOTORCYCLE:
                depreciation = ageInMonths * 0.01;
                break;
            case HEAVY_VEHICLE:
            case GOODS_VEHICLE:
                depreciation = Math.max(50 + ageInMonths * 0.01, 0);
                break;
            default:
                throw new UnsupportedOperationException("Tipo de veículo não definido");
        }
        return depreciation;
    }

    /**
     * Obtém o valor atual do carro, considerando o fator de depreciação.
     *
     * @return O valor atual do carro.
     */
    @Override
    public double getCurrentValue() {
        double depreciation = getDepreciationFactor();
        return getBasePrice() * (1 - depreciation);
    }

    /**
     * Calcula a idade do carro em meses com base na data de fabricação.
     *
     * @return A idade do carro em meses.
     */
    private int calculateAgeInMonths() {
        LocalDate date = getDate();
        LocalDate today = LocalDate.now();
        int months = (today.getYear() - date.getYear()) * 12 + today.getMonthValue() - date.getMonthValue();
        return Math.max(months, 1); 
    }

    /**
     * Obtém o número de assentos do carro.
     *
     * @return O número de assentos do carro.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Define o número de assentos do carro.
     *
     * @param numberOfSeats O número de assentos a ser definido.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Converte as informações deste veículo para uma representação de string
     * detalhada.
     *
     * Esta função chama o método {@code vehicleToString} da superclasse
     * {@link Vehicle} para obter as informações básicas do veículo e adiciona
     * informações específicas de um carro, como o número de assentos, o valor
     * de depreciação mensal e o valor atual do veículo. A representação de
     * string é formatada e exibida no console.
     */
    @Override
    public void thisVehicleToString() {
        this.vehicleToString();
        System.out.println("Número de assentos: " + this.numberOfSeats);
        System.out.println("Valor de depreciação (mensal): " + this.getDepreciationFactor());
        System.out.println("Valor atual do veículo: " + this.getCurrentValue());
        System.out.println("---------------------------------------------");
        System.out.println();
    }
    
}
