package se.iths.erik.projekt2;

public class Controller{
    InventoryManager im = new InventoryManager();
    UserInterface ui = new UserInterface();
    boolean isRunning = true;

    Product thisProduct;

    public void mainLoop(){
        im.readFile();
        im.readFromJsonFile();
        while (isRunning){
            ui.mainMenu();
            switch (ui.intPrompt("")){
                case 1-> {
                    selectCategory();
                    addProduct();
                }
                case 2-> displayInventory();
                case 3-> searchProduct();
                case 4-> isRunning = false;
                default-> System.out.println("Invalid input");
            }
        }
    }

    public void searchProduct(){
        int articleID = ui.intPrompt(ui.addProductPrints("articleid"));
        if(checkIfArticleIDExists(articleID)){
            for(Product product : im.allProducts){
                if(product.getArticleID() == articleID){
                    ui.printProductInfo(product);
                }
            }
        }
        else{
            System.out.println("Article not found...\n");
        }
    }

    public void selectCategory(){
        switch(ui.intPrompt(ui.addProductPrints("category"))){
            case 1->thisProduct = new Apparel();
            case 2->thisProduct = new Accessories();
            case 3->thisProduct = new Music();
            default->{
                System.out.println("Invalid input");
                selectCategory();
            }
        }
    }

    public void addProduct(){
        int articleID = ui.intPrompt(ui.addProductPrints("articleid"));
        if(!checkIfArticleIDExists(articleID)){
            thisProduct.setArticleID(articleID);
            thisProduct.setTitle(ui.stringPrompt(ui.addProductPrints("title")));
            thisProduct.setPrice(ui.intPrompt(ui.addProductPrints("price")));
            thisProduct.setDescription(ui.stringPrompt(ui.addProductPrints("description")));
            System.out.println("Product '" + thisProduct.getTitle() + "' successfully added.\n");
            im.allProducts.add(thisProduct);
            im.writeToFile();
            im.writeToJsonFile();
        }
        else{
            System.out.println("Article ID already exists. Try again!");
            addProduct();
        }
    }

    public void displayInventory(){
        switch(ui.intPrompt("1. Read from textfile\n2. Read from Json-file")){
            case 1->{
                for(Product product : im.allProducts){
                    ui.printProductInfo(product);
                }
            }
            case 2->{
                for(Product product : im.allProductsJson){
                    ui.printProductInfo(product);
                }
            }
            default->{
                System.out.println("Invalid input");
                displayInventory();
            }
        }
    }

    public boolean checkIfArticleIDExists(int articleID){
        for(Product product : im.allProducts){
            if(product.getArticleID() == articleID){
                return true;
            }
        }
        return false;
    }
}
