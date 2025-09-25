/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pt.ipp.estg.pp.trab_final;

import enums.Models;
import enums.Origin;
import static enums.Origin.NONE;
import java.util.ArrayList;

/**
 *
 * @author deboc
 */
public class ManageCampaignsPromotions {
    private ArrayList<CampaignsPromotions> campaigns;
    
    
    /**
     * Construtor padrão que inicializa a lista de campanhas.
     */
    public ManageCampaignsPromotions(){
        this.campaigns = new ArrayList<>();
    }
    
    /**
     * Função para calcular o preço final após a campanha
     * @param inicialPrice preço inicial do seguro
     * @param percentage percentagem do desconto
     * @return 
     */
    public double finalValue(double inicialPrice, double percentage){
        percentage = percentage * 0.01;
        
        double finalPrice = inicialPrice - (inicialPrice * percentage);
        return finalPrice;
    }
    
    
    /**
     * Converte as informações detalhadas de todas as campanhas para uma representação de string e exibe no console.
     */
    public void campaignsToString(){
        for(int i=0; i< this.getCampaigns().size(); i++){
            System.out.println("-----------------------------------------------------------");
            System.out.println("Campanha/promoção - " + this.getCampaigns().get(i).getName());
            System.out.println("Aplicado a carros com:");
            if(this.getCampaigns().get(i).getModel() != Models.NONE){
                System.out.println("Modelo: " + this.getCampaigns().get(i).getModel());
            }
            if(this.getCampaigns().get(i).getYear() != 0){
                System.out.println("Ano: " + this.getCampaigns().get(i).getYear());
            }
            if(this.getCampaigns().get(i).getOrigin() != NONE){
                System.out.println("Origem: " + this.getCampaigns().get(i).getOrigin());
            }
            if(this.getCampaigns().get(i).getClaimNumber() != -1){
                System.out.println("Número de sinistros: " + this.getCampaigns().get(i).getClaimNumber());
            }
            System.out.println("Desconto de: " + this.getCampaigns().get(i).getPercentage() + "%");
            System.out.println("O valor final fica por: " + this.finalValue(this.campaigns.get(i).getOriginalPrice(), 
                    this.campaigns.get(i).getPercentage()));
            System.out.println("A campanha/promoção acaba em: " + this.getCampaigns().get(i).getEndDate());
            System.out.println("-----------------------------------------------------------");
        }
    }
    
    
    /**
     * Converte as informações detalhadas de uma campanha específica para uma representação de string e exibe no console.
     *
     * @param pos A posição da campanha na lista.
     */
    public void campaignToString(int pos){
        System.out.println("-----------------------------------------------------------");
            System.out.println("Campanha/promoção - " + this.getCampaigns().get(pos).getName());
            System.out.println("Aplicado a carros com:");
            if(this.getCampaigns().get(pos).getModel() != Models.NONE){
                System.out.println("Modelo: " + this.getCampaigns().get(pos).getModel());
            }
            if(this.getCampaigns().get(pos).getYear() != 0){
                System.out.println("Ano: " + this.getCampaigns().get(pos).getYear());
            }
            if(this.getCampaigns().get(pos).getOrigin() != NONE){
                System.out.println("Origem: " + this.getCampaigns().get(pos).getOrigin());
            }
            if(this.getCampaigns().get(pos).getClaimNumber() != -1){
                System.out.println("Número de sinistros: " + this.getCampaigns().get(pos).getClaimNumber());
            }
            System.out.println("Desconto de: " + this.getCampaigns().get(pos).getPercentage() + "%");
            System.out.println("O valor final fica por: " + this.finalValue(this.campaigns.get(pos).getOriginalPrice(), 
                    this.campaigns.get(pos).getPercentage()));
            System.out.println("A campanha/promoção acaba em: " + this.getCampaigns().get(pos).getEndDate());
            System.out.println("-----------------------------------------------------------");
    }
    
    /**
     * Função para perceber se a campanha se aplica ao veiculo em questão
     * @param vehicle
     * @param model
     * @param year
     * @param origin
     * @param claimNumber
     * @return true se aplicar/ false se não se aplicar
     */
    public boolean campaignApplies(Vehicle vehicle, Models model, int year, Origin origin, int claimNumber){
        boolean modelValid = false;
        boolean yearValid = false;
        boolean originValid = false;
        boolean claimNumberValid = false;
        
        if(model == vehicle.getModel() || model == Models.NONE){
            modelValid = true;
        }
        if(year == vehicle.getDate().getYear() || year == 0){
            yearValid = true;
        }
        if(origin == vehicle.getOrigin() || origin == NONE){
            originValid = true;
        }
        if(claimNumber == vehicle.getNumberOfClaims() || claimNumber == -1){
            claimNumberValid = true;
        }
        
        if(modelValid == true && yearValid == true && originValid == true && claimNumberValid == true){
            return true;
        }
        
        return false;
    }

    /**
     * @return the campaigns
     */
    public ArrayList<CampaignsPromotions> getCampaigns() {
        return campaigns;
    }
    
    /**
     * Função para adicionar campanha
     * @param campaign 
     */
    public void addCampaign(CampaignsPromotions campaign){
        this.campaigns.add(campaign);
    }
}
