/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pt.ipp.estg.pp.trab_final;

import enums.Models;
import enums.Origin;
import static enums.Origin.NONE;

/**x
 *
 * @author deboc
 */
public class CampaignsPromotions {
    private String name;
    private double originalPrice;
    private double percentage;
    private Models model;
    private int year;
    //Número de sinistros
    private int claimNumber;
    private Origin origin;
    private String endDate;
    
    public CampaignsPromotions(String name,double originalPrice, double percentage, String endDate){
        this.name = name;
        this.originalPrice = originalPrice;
        this.percentage = percentage;
        this.endDate = endDate;
        this.model = Models.NONE;
        this.year = 0;
        this.claimNumber = -1;
        this.origin = NONE;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the model
     */
    public Models getModel() {
        return model;
    }

    /**
     * @param model the model to set
     */
    public void setModel(Models model) {
        this.model = model;
    }

    /**
     * @return the year
     */
    public int getYear() {
        return year;
    }

    /**
     * @param year the year to set
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * @return the claimNumber
     */
    public int getClaimNumber() {
        return claimNumber;
    }

    /**
     * @param claimNumber the claimNumber to set
     */
    public void setClaimNumber(int claimNumber) {
        this.claimNumber = claimNumber;
    }

    /**
     * @return the origin
     */
    public Origin getOrigin() {
        return origin;
    }

    /**
     * @param origin the origin to set
     */
    public void setOrigin(Origin origin) {
        this.origin = origin;
    }

    /**
     * @return the endDate
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * @return the percentage
     */
    public double getPercentage() {
        return percentage;
    }

    /**
     * @return the originalPrice
     */
    public double getOriginalPrice() {
        return originalPrice;
    }
    
}
