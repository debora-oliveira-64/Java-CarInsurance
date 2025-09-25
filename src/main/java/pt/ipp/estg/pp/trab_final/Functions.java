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
import static enums.Origin.NATIONAL;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
//Fazer download do gson
//import com.google.gson.Gson;

/**
 *
 * @author deboc
 */
public class Functions {

    /**
     * Função para adicionar cliente do menu
     *
     * @param manageClients
     */
    public void addClient(ManageClients manageClients) {
        int MIN_STRING = 3;
        int MAX_STRING = 20;
        int MIN_CONTACT = 900000000;
        int MAX_CONTACT = 999999999;

        boolean valid = false;
        Scanner myObj = new Scanner(System.in);
        String name;
        String address;
        int contact = 0;

        do {
            System.out.println("Por favor insira o nome do cliente");
            name = myObj.nextLine();
            if (name.length() < 1 || name.length() > 30) {
                System.out.println("Nome inválido");
            }
        } while (name.length() < 1 || name.length() > 30);

        do {
            System.out.println("Por favor insira o endereço do cliente");
            address = myObj.nextLine();
            if (address.length() < 1 || address.length() > 30) {
                System.out.println("Endereço inválido");
            }
        } while (address.length() < 1 || address.length() > 30);
        do {
            System.out.println("Por favor insira o novo contacto");
            try {
                Scanner myObj2 = new Scanner(System.in);
                contact = myObj2.nextInt();
                if (contact < 900000000 || contact > 999999999) {
                    System.out.println("Contacto inválido");
                } else {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                valid = false;
            }
        } while (valid == false || (contact < 900000000 || contact > 999999999));

        boolean alreadyExists = manageClients.alreadyExists(name, address, contact);
        if (alreadyExists == true) {
            System.out.println("O cliente já existe");
        } else {
            manageClients.addClient(name, address, contact);
        }
    }

    /**
     * Função para remover o cliente no menu
     *
     * @param manageClients
     */
    public void removeClient(ManageClients manageClients) {
        Scanner myObj = new Scanner(System.in);

        int code = 0;
        try {
            System.out.println("Por favor insira o código do cliente a remover");
            code = myObj.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("An InputMismatchException occurred.");
        }
        int pos = manageClients.findClient(code);
        if (pos != -1) {
            manageClients.removeClient(pos);
        } else {
            System.out.println("Não foi encontrado nenhum cliente com o código inserido");
        }
    }

    /**
     * Função para ediatr o cliente no menu
     *
     * @param manageClients
     */
    public void editClient(ManageClients manageClients) {
        Scanner myObj = new Scanner(System.in);
        System.out.println("Por favor insira o código do cliente a editar");

        int code = myObj.nextInt();
        int pos = manageClients.findClient(code);
        if (pos != -1) {
            int op = 0;
            boolean valid = false;

            do {
                System.out.println("Por favor indique o que pretende editar");
                System.out.println("1 - Nome: " + manageClients.getClient(pos).getName());
                System.out.println("2 - Endereço: " + manageClients.getClient(pos).getAddress());
                System.out.println("3 - Contacto: " + manageClients.getClient(pos).getContact());
                try {
                    op = myObj.nextInt();
                    if (op < 1 || op > 3) {
                        System.out.println("Opção inválida");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
            } while (valid == false || (op < 1 || op > 3));

            switch (op) {
                case 1:
                    System.out.println("Por favor insira o novo nome");
                    //Adicionei este buffer pois antes o name apanhava o enter e saltava para a próxima operação
                    String buffer = myObj.nextLine();
                    String name = myObj.nextLine();
                    manageClients.editName(pos, name);
                    break;
                case 2:
                    System.out.println("Por favor insira o novo endereço");
                    //Adicionei este buffer pois antes o address apanhava o enter e saltava para a próxima operação
                    String buffer2 = myObj.nextLine();
                    String address = myObj.nextLine();
                    manageClients.editAdress(pos, address);
                    break;
                case 3:
                    int contact = 0;
                    do {
                        System.out.println("Por favor insira o novo contacto");
                        try {
                            Scanner myObj2 = new Scanner(System.in);
                            contact = myObj2.nextInt();
                            if (contact < 900000000 || contact > 999999999) {
                                System.out.println("Contacto inválido");
                            } else {
                                valid = true;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                            valid = false;
                        }
                    } while (valid == false || (contact < 900000000 || contact > 999999999));
                    manageClients.editContact(pos, contact);
                    break;

            }
        } else {
            System.out.println("Não foi encontrado nenhum cliente com o código inserido");
        }
    }

    /**
     * Função para lisstar os clientes no menu
     *
     * @param manageClients
     */
    public void clientsList(ManageClients manageClients) {
        System.out.println("Lista de clientes:");
        manageClients.clientsToString();
    }

    //!Veiculos!
    /**
     * Função para adicionar um veiculo
     *
     * @param manageClients
     */
    public void addVehicle(ManageClients manageClients) {
        int MIN_STRING = 3;
        int MAX_STRING = 20;
        int MIN_CAR_PLATE = 7;
        int MAX_CAR_PLATE = 8;
        int CHASSIS_NUMBER = 17;
        double MIN_PRICE = 1;
        double MAX_PRICE = 100000000;
        //GoodsVehicle
        int MIN_CARGO = 1;
        int MAX_CARGO = 500;
        //HeavyVehicle
        int MAX_CARGO_HEAVY = 3000;
        //Car
        int MIN_SEATS = 1;
        int MAX_SEATS = 9;

        boolean valid = true;
        int clientNumber = -1;
        CarType carType = null;
        String carPlate = null;
        Brands brand = null;
        Models model = null;
        LocalDate date = null;
        String chassisNumber = null;
        //nenhuma por default
        Origin origin = null;
        double basePrice = -1;
        Vehicle vehicle = null;

        System.out.println("Digite o código do cliente do qual o veiculo pertence:");
        do {
            try {
                Scanner myObj = new Scanner(System.in);
                clientNumber = myObj.nextInt();
                //Número máximo de clientes, sem este if caso houvesse uma exceção o programa entrava num loop
                if (clientNumber < 100) {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                valid = false;
            }
        } while (valid == false);
        valid = true;

        boolean exists = manageClients.clientExits(clientNumber);
        if (exists == true) {
            int opType = -1;
            do {
                System.out.println("Por favor indique qual é o tipo do veiculo.");
                System.out.println("1- Veiculo pesado");
                System.out.println("2- Ligeiro de mercadorias");
                System.out.println("3- Ligeiro de passageiros");
                System.out.println("4- Motociclo");

                try {
                    Scanner myObj = new Scanner(System.in);
                    opType = myObj.nextInt();
                    if (opType < 1 && opType > 4) {
                        System.out.println("Opção inválida");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
            } while (valid == false || (opType < 1 || opType > 4));

            switch (opType) {
                case 1:
                    carType = CarType.HEAVY_VEHICLE;
                    break;
                case 2:
                    carType = CarType.GOODS_VEHICLE;
                    break;
                case 3:
                    carType = CarType.CAR;
                    break;
                case 4:
                    carType = CarType.MOTORCYCLE;
                    break;
            }

            do {
                System.out.println("Por favor insira a matricula do veiculo");
                try {
                    Scanner myObj = new Scanner(System.in);
                    carPlate = myObj.nextLine();
                    if (carPlate.length() < 3 || carPlate.length() > 8) {
                        System.out.println("Matricula inválida");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo String");
                    valid = false;
                }
            } while (valid == false || (carPlate.length() < 3 || carPlate.length() > 8));

            do {
                System.out.println("Por favor indique qual é a marca do veiculo.");
                System.out.println("1- BMW");
                System.out.println("2- Mercedes");
                System.out.println("3- Ford");

                try {
                    Scanner myObj = new Scanner(System.in);
                    opType = myObj.nextInt();
                    if (opType < 1 || opType > 3) {
                        System.out.println("Opção inválida");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
                switch (opType) {
                    case 1:
                        brand = Brands.BMW;
                        break;
                    case 2:
                        brand = Brands.MERCEDES;
                        break;
                    case 3:
                        brand = Brands.FORD;
                        break;
                }
            } while (valid == false || (opType < 1 || opType > 3));

            int op = -1;
            do {
                System.out.println("Por favor indique qual é o modelo do veiculo.");
                System.out.println("1- X");
                System.out.println("2- Y");
                System.out.println("3- Z");
                try {
                    Scanner myObj = new Scanner(System.in);
                    op = myObj.nextInt();
                    if (op < 1 || op > 3) {
                        System.out.println("Opção inválida");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
            } while (valid == false || (op < 1 || op > 3));

            switch (opType) {
                case 1:
                    model = Models.X;
                    break;
                case 2:
                    model = Models.Y;
                    break;
                case 3:
                    model = Models.Z;
                    break;
            }

            int day = 0;
            int month = 0;
            int year = 0;
            do {
                System.out.println("Por favor insira a data do veiculo");
                System.out.println("Dia:");
                try {
                    Scanner myObj = new Scanner(System.in);
                    day = myObj.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
                System.out.println("Mês:");
                try {
                    Scanner myObj = new Scanner(System.in);
                    month = myObj.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um número inteiro");
                    valid = false;
                }
                System.out.println("Ano:");
                try {
                    Scanner myObj = new Scanner(System.in);
                    year = myObj.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
                    valid = false;
                }

                valid = readDate(day, month, year);
                if (valid == false) {
                    System.out.println("Data inválido");
                }
            } while (valid == false);
            date = LocalDate.of(year, month, day);

            do {
                System.out.println("Por favor insira o número de chassis do veiculo (17 caracteres obrigatórios)");
                try {
                    Scanner myObj = new Scanner(System.in);
                    chassisNumber = myObj.nextLine();
                    if (chassisNumber.length() != 17) {
                        System.out.println("Número de chassis inválido");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo String");
                    valid = false;
                }
            } while (valid == false || chassisNumber.length() != 17);

            do {
                System.out.println("Por favor explicite qual a origem do veiculo:");
                System.out.println("1- Nacional");
                System.out.println("2- Importado");
                op = -1;
                try {
                    Scanner myObj = new Scanner(System.in);
                    op = myObj.nextInt();
                    if (op < 1 || op > 2) {
                        System.out.println("Opção inválida");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
                    valid = false;
                }
                if (op == 1) {
                    origin = NATIONAL;
                } else {
                    origin = IMPORTED;
                }

            } while (valid == false || (op < 1 || op > 2));

            do {
                System.out.println("Por favor o preço base");
                try {
                    Scanner myObj = new Scanner(System.in);
                    basePrice = myObj.nextDouble();
                    if (basePrice < MIN_PRICE || basePrice > MAX_PRICE) {
                        System.out.println("Preço inválido");
                    } else {
                        valid = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo double");
                    valid = false;
                }
            } while (valid == false || (basePrice < MIN_PRICE || basePrice > MAX_PRICE));

            if (carType == CarType.CAR) {
                int numberOfSeats = -1;

                do {
                    System.out.println("Por favor insira o número de assentos");
                    try {
                        Scanner myObj = new Scanner(System.in);
                        numberOfSeats = myObj.nextInt();
                        if (numberOfSeats < MIN_SEATS || numberOfSeats > MAX_SEATS) {
                            System.out.println("Número de assentos inválido");
                        } else {
                            valid = true;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
                        valid = false;
                    }
                    if (valid == false || (numberOfSeats < MIN_SEATS || numberOfSeats > MAX_SEATS)) {
                        System.out.println("Número de assentos inválido");
                    }
                } while (valid == false);

                vehicle = new Car(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
                ((Car) vehicle).setNumberOfSeats(numberOfSeats);
            }
            if (carType == CarType.GOODS_VEHICLE) {
                int cargo = -1;

                do {
                    System.out.println("Por favor insira a carga em kilos");
                    try {
                        Scanner myObj = new Scanner(System.in);
                        cargo = myObj.nextInt();
                        if (cargo < MIN_CARGO || cargo > MAX_CARGO) {
                            System.out.println("Opção inválida");
                        } else {
                            valid = true;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
                        valid = false;
                    }
                    if (valid == false) {
                        System.out.println("Carga inválido");
                    }
                } while (valid == false || (cargo < MIN_CARGO || cargo > MAX_CARGO));

                vehicle = new GoodsVehicle(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
                ((GoodsVehicle) vehicle).setCapacity(cargo);
            }
            if (carType == CarType.HEAVY_VEHICLE) {
                int cargo = -1;

                do {
                    System.out.println("Por favor insira a carga em kilos");
                    try {
                        Scanner myObj = new Scanner(System.in);
                        cargo = myObj.nextInt();
                        if (cargo < MIN_CARGO || cargo > MAX_CARGO_HEAVY) {
                            System.out.println("Opção inválida");
                        } else {
                            valid = true;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
                        valid = false;
                    }
                    if (valid == false) {
                        System.out.println("Carga inválido");
                    }
                } while (valid == false || (cargo < MIN_CARGO || cargo > MAX_CARGO_HEAVY));

                vehicle = new HeavyVehicle(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
                ((HeavyVehicle) vehicle).setCapacity(cargo);
            }
            if (carType == CarType.MOTORCYCLE) {

                int numberOfWheels = -1;

                do {
                    System.out.println("Por favor insira o número de rodas");
                    try {
                        Scanner myObj = new Scanner(System.in);
                        numberOfWheels = myObj.nextInt();
                        if (numberOfWheels < 2 || numberOfWheels > 3) {
                            System.out.println("Opção inválida");
                        } else {
                            valid = true;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
                        valid = false;
                    }
                    if (valid == false) {
                        System.out.println("Número de rodas inválido");
                    }
                } while (valid == false || (numberOfWheels < 2 || numberOfWheels > 3));

                vehicle = new Motorcycle(carType, carPlate, model, date, brand, chassisNumber, origin, basePrice);
                ((Motorcycle) vehicle).setNumberOfWheels(numberOfWheels);
            }

            manageClients.getClient(--clientNumber).addVehicle(vehicle);
        } else {
            System.out.println("Não existe nenhum cliente com o código " + clientNumber);
        }
    }

    /**
     * Função para listar todos os veiculos existentes no sistema
     *
     * @param manageClients
     */
    public void vehiclesList(ManageClients manageClients) {
        for (int i = 0; i < manageClients.getClients().size(); i++) {
            manageClients.getClient(i).vehiclesToString();
        }
    }

    /**
     * Futura função para guardar as estatisticas num ficheiro
     */
    public void statics(ManageClients manageClients) {
        
    }

    /**
     * Função para eliminar um veiculo
     *
     * @param manageClients
     */
    public void removeVehicle(ManageClients manageClients) {
        Scanner myObj = new Scanner(System.in);

        System.out.println("Digite o código do cliente do qual o carro pertence:");
        manageClients.clientsToString();
        int clientNumber = 0;
        try {
            clientNumber = myObj.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
        }
        boolean exists = manageClients.clientExits(clientNumber);

        if (exists == true) {

            manageClients.getClient(--clientNumber).vehiclesToString();
            System.out.println("Digite o código do carro que pretende remover");
            int vehicleCode = myObj.nextInt();
            int vehicleExists = manageClients.vehicleExits(clientNumber, vehicleCode);

            if (vehicleExists != -1) {
                int pos = vehicleExists;
                Vehicle vehicle = manageClients.getClient(clientNumber).getVehicle(pos);
                manageClients.getClient(clientNumber).removeVehicle(vehicle);
                System.out.println("Veiculo removido com sucesso");
            } else {
                System.out.println("Não existe nenhum veiculo com o código inserido.");
            }
        } else {
            System.out.println("Não existe nenhum cliente com o código inserido.");
        }
    }

    public void campaignsToString(ManageCampaignsPromotions manageCampaignsPromotions) {
        manageCampaignsPromotions.campaignsToString();
    }

    /**
     *
     * @param manageClients
     * @param manageCampaignsPromotions
     */
    public void availableCampaigns(ManageClients manageClients, ManageCampaignsPromotions manageCampaignsPromotions) {
        Scanner myObj = new Scanner(System.in);

        System.out.println("Introduza o código do cliente no qual o carro pertence:");
        int clientNumber = 0;
        try {
            clientNumber = myObj.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
        }
        manageClients.clientsToString();
        boolean exists = manageClients.clientExits(clientNumber);

        if (exists == true) {
            manageClients.getClient(--clientNumber).vehiclesToString();
            System.out.println("Digite o código do carro do qual se aplicará a campanha/promoção");
            int vehicleCode = 0;
            try {
                vehicleCode = myObj.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An InputMismatchException occurred: Por favor insira um elemento do tipo inteiro");
            }
            int vehicleExists = manageClients.vehicleExits(clientNumber, vehicleCode);
            if (vehicleExists != -1) {
                int pos = vehicleExists;
                Vehicle vehicle = manageClients.getClient(clientNumber).getVehicle(pos);
                ArrayList<CampaignsPromotions> campaigns = manageCampaignsPromotions.getCampaigns();
                for (int i = 0; i < campaigns.size(); i++) {
                    boolean applies = manageCampaignsPromotions.campaignApplies(vehicle, campaigns.get(i).getModel(),
                            campaigns.get(i).getYear(), campaigns.get(i).getOrigin(), campaigns.get(i).getClaimNumber());
                    if (applies == true) {
                        manageCampaignsPromotions.campaignToString(i);
                    }
                }
            } else {
                System.out.println("Não existe nenhum veiculo com o código inserido.");
            }
        } else {
            System.out.println("Não existe nenhum cliente com o código inserido.");
        }
    }

    /**
     * Função para avaliar se uma data está num intervalo válido
     *
     * @param date
     * @return
     */
    public boolean confirmDate(LocalDate date) {
        LocalDate today = LocalDate.now();
        if (date.isBefore(today)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean readDate(int day, int month, int year) {
        LocalDate today = LocalDate.now();
        if (day <= 31 && month <= 12 && year <= today.getYear() && year >= 1950) {
            LocalDate date = LocalDate.of(year, month, day);
            if (this.confirmDate(date) == true) {
                return true;
            }
        }
        return false;
    }

    public void backup(ManageClients manageClients, String filePath) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(filePath))) {
            // Salvando informações dos clientes e veículos no arquivo
            outputStream.writeObject(manageClients);
            System.out.println("Backup realizado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao realizar backup: " + e.getMessage());
        }
    }

    public void loadBackup(ManageClients manageClients, String filePath) {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(filePath))) {
            // Carregando dados do arquivo para o objeto ManageClients
            ManageClients loadedClients = (ManageClients) inputStream.readObject();

            // Substituindo os clientes e veículos existentes pelos carregados do backup
            manageClients.setClients(loadedClients.getClients());

            System.out.println("Dados do backup carregados com sucesso!");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar backup: " + e.getMessage());
        }
    }

    public void displayVehicleStatistics(ManageClients manageClients) {
    List<Vehicle> allVehicles = manageClients.getAllVehicles();

    System.out.println("Estatísticas de Veículos:");
    displayOriginStatistics(allVehicles);
    displayCarTypeStatistics(allVehicles);
    displayTotalAndAverageValues(allVehicles);
}

private void displayOriginStatistics(List<Vehicle> allVehicles) {
    int countNational = 0;
    int countImported = 0;

    for (Vehicle vehicle : allVehicles) {
        if (vehicle.getOrigin() == Origin.NATIONAL) {
            countNational++;
        } else {
            countImported++;
        }
    }

    System.out.println("Veículos por Origem:");
    System.out.println("Nacional: " + countNational);
    System.out.println("Importado: " + countImported);
    System.out.println();
}

private void displayCarTypeStatistics(List<Vehicle> allVehicles) {
    int countCar = 0;
    int countMotorcycle = 0;
    int countGoodsVehicle = 0;
    int countHeavy_Vehicle = 0;

    for (Vehicle vehicle : allVehicles) {
        switch (vehicle.getCarType()) {
            case CAR:
                countCar++;
                break;
            case MOTORCYCLE:
                countMotorcycle++;
                break;
            case GOODS_VEHICLE:
                countGoodsVehicle++;
                break;
            case HEAVY_VEHICLE:
                countHeavy_Vehicle++;
                break;                
        }
    }
        
    System.out.println("Veículos por Tipo:");
    System.out.println("Pesado: " + countHeavy_Vehicle);
    System.out.println("2- Ligeiro de mercadorias" +countGoodsVehicle);
    System.out.println("3- Ligeiro de passageiros" +countCar);
    System.out.println("4- Motociclo" +countMotorcycle);
}

private void displayTotalAndAverageValues(List<Vehicle> allVehicles) {
    double totalValue = 0;
    int totalCount = 0;

    for (Vehicle vehicle : allVehicles) {
        totalValue += vehicle.getCurrentValue();
        totalCount++;
    }

    double averageValue = totalCount > 0 ? totalValue / totalCount : 0;

    System.out.println("Valor Total dos Veículos: " + totalValue);
    System.out.println("Valor Médio dos Veículos: " + averageValue);
    System.out.println();
}
    
    
}
