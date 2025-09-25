/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pt.ipp.estg.pp.trab_final;

import enums.Models;
import enums.Origin;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author deboc
 */
public class ProjectDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ManageClients manageClients = new ManageClients();
        Functions functions = new Functions();
        ManageCampaignsPromotions manageCampaignsPromotions = new ManageCampaignsPromotions();

        //exemplos campanhas
        double PRECO_SEGURO = 300;
        CampaignsPromotions campaign1 = new CampaignsPromotions("Promoção para bmws de 1999",
                PRECO_SEGURO, 20, "29-09-24");
        campaign1.setModel(Models.X);
        campaign1.setYear(1999);
        manageCampaignsPromotions.addCampaign(campaign1);
        CampaignsPromotions campaign2 = new CampaignsPromotions("Promoção para carros sem sinistro",
                PRECO_SEGURO, 5, "31-12-23");
        campaign2.setClaimNumber(0);
        manageCampaignsPromotions.addCampaign(campaign2);
        CampaignsPromotions campaign3 = new CampaignsPromotions("Promoção para carros de origem nacional",
                PRECO_SEGURO, 15, "31-12-25");
        campaign3.setOrigin(Origin.NATIONAL);
        manageCampaignsPromotions.addCampaign(campaign3);

        int op = -1;
        do {
            System.out.println();
            System.out.println("======== Menu ========");
            System.out.println("1 - Cadastro de um novo cliente");
            System.out.println("2 - Remover cliente");
            System.out.println("3 - Editar cliente");
            System.out.println("4 - Listar os clientes");
            System.out.println("5 - Cadastro de um novo veículo");
            System.out.println("6 - Remover veículo");
            System.out.println("7 - Listar os veículos");
            System.out.println("8 - Consulta de campanhas e promoções que se aplicam ao veículo do cliente");
            System.out.println("9 - Listar todas as campanhas e promoções disponiveis.");
            System.out.println("10 - Guardar ou importar dados.");
            System.out.println("11 - Estatísticas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            System.out.println();

            boolean valid = true;
            do {
                System.out.println("Por favor insira a opção que deseja, escolha de 1 a 11 ou 0 para sair do programa");
                try {
                    Scanner myObj = new Scanner(System.in);
                    op = myObj.nextInt();
                    if (op < 0 || op > 11) {
                        System.out.println("Opção inválida");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
            } while (valid == false || (op < 0 || op > 11));

            switch (op) {
                case 1:
                    functions.addClient(manageClients);
                    break;
                case 2:
                    functions.removeClient(manageClients);
                    break;
                case 3:
                    functions.editClient(manageClients);
                    break;
                case 4:
                    functions.clientsList(manageClients);
                    break;
                case 5:
                    functions.addVehicle(manageClients);
                    break;
                case 6:
                    functions.removeVehicle(manageClients);
                    break;
                case 7:
                    functions.vehiclesList(manageClients);
                    break;
                case 8:
                    functions.availableCampaigns(manageClients, manageCampaignsPromotions);
                    break;
                case 9:
                    functions.campaignsToString(manageCampaignsPromotions);
                    break;
                case 10:
                    int subOp = -1;
                    do {
                        System.out.println();
                        System.out.println();
                        System.out.println("======== Opções de Dados ========");
                        System.out.println("1 - Guardar dados (realizar backup)");
                        System.out.println("2 - Carregar dados (importar backup)");
                        System.out.println("0 - Voltar ao menu principal");
                        System.out.print("Escolha uma opção: ");

                        boolean subValid = true;
                        do {
                            System.out.println();
                            System.out.println("Por favor insira a opção que deseja, escolha de 1 a 2 ou 0 para voltar ao menu principal");
                            try {
                                Scanner subObj = new Scanner(System.in);
                                subOp = subObj.nextInt();
                                if (subOp < 0 || subOp > 2) {
                                    System.out.println("Opção inválida");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                                subValid = false;
                            }
                        } while (subValid == false || (subOp < 0 || subOp > 2));

                        switch (subOp) {
                            case 1:
                                String backupFilePath = "./backup.dat";
                                functions.backup(manageClients, backupFilePath);
                                System.out.println();
                                System.out.println("Backup guardado com sucesso no caminho: " + backupFilePath);
                                break;
                            case 2:
                                String restoreFilePath = "./backup.dat";
                                functions.loadBackup(manageClients, restoreFilePath);
                                System.out.println();
                                System.out.println("Backup carregado com sucesso do caminho: " + restoreFilePath);
                                break;
                            case 0:
                                break;
                        }
                    } while (subOp != 0);
                    break;
                 
                case 11: 
                    functions.displayVehicleStatistics(manageClients);
                    break;
                    
                case 0:
                    System.out.println("A encerrar o sistema");
                    break;
            }
        } while (op != 0);
    }

}
