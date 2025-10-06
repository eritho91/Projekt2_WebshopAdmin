package se.iths.erik.projekt2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryManager {
    List<Product> allProducts = new ArrayList<>();

    List<Product> allProductsJson = new ArrayList<>();
    List<Product> apparel = new ArrayList<>();
    List<Product> accessories = new ArrayList<>();
    List<Product> music = new ArrayList<>();

    ObjectMapper objectMapper = new ObjectMapper();
    File jsonFile = new File("inventory.json");
    Path file = Path.of("inventory.txt");

    public void writeToJsonFile(){
        for(Product product : allProducts){
            if(product.category().equals("Apparel")){
                apparel.add(product);
            } else if (product.category().equals("Accessories")){
                accessories.add(product);
            } else if (product.category().equals("Music")){
                music.add(product);
            }
        }

        Map<String, List<Product>> category = new HashMap<>();
        category.put("Apparel", apparel);
        category.put("Accessories", accessories);
        category.put("Music", music);

        try{
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, category);
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    public void readFromJsonFile(){
        try{
            Map<String, List<Map<String, Object>>> category = objectMapper.readValue(
                    jsonFile,
                    new TypeReference<>(){}
            );
            for(Map.Entry<String, List<Map<String, Object>>> entry : category.entrySet()){
                String categoryName = entry.getKey();
                List<Map<String, Object>> productsInCategory = entry.getValue();

                for(Map<String, Object> data : productsInCategory){
                    Product thisProduct;

                    if(categoryName.equals("Apparel")){
                        thisProduct = new Apparel();
                    } else if(categoryName.equals("Accessories")){
                        thisProduct = new Accessories();
                    } else {
                        thisProduct = new Music();
                    }

                    thisProduct.setArticleID((Integer) data.get("articleID"));
                    thisProduct.setTitle((String) data.get("title"));
                    thisProduct.setPrice((Double) data.get("price"));
                    thisProduct.setDescription((String) data.get("description"));

                    allProductsJson.add(thisProduct);
                }
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public void writeToFile(){
        List<String> lines = new ArrayList<>();
        for (Product product : allProducts) {
            String line = product.getArticleID() + ";"
                        + product.getTitle() + ";"
                        + product.getPrice() + ";"
                        + product.getDescription() + ";"
                        + product.category();
            lines.add(line);
        }
        try{
            Files.write(file, lines);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readFile(){
        Product thisProduct;
        try {
            List<String> lines = Files.readAllLines(file);
            for(String line : lines){
                String[] parts = line.split(";");
                if(parts[4].equals("Apparel")){
                    thisProduct = new Apparel();
                } else if(parts[4].equals("Accessories")){
                    thisProduct = new Accessories();
                } else{
                    thisProduct = new Music();
                }
                thisProduct.setArticleID(Integer.parseInt(parts[0]));
                thisProduct.setTitle(parts[1]);
                thisProduct.setPrice(Double.parseDouble(parts[2]));
                thisProduct.setDescription(parts[3]);
                allProducts.add(thisProduct);
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
