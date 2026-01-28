
package BackRoom;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BackendScrip {
    
    
    static ArrayList<Account> server = new ArrayList<>();
    static ArrayList<Product> products = new ArrayList<>();

    public static Account myAC;
    
    public static void readDataBase(){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("DataBase.txt"));
            String readuser,readpassword, readfirstname, readlastname;
            while(true){
                if((readuser = reader.readLine()) != null){
                    readpassword = reader.readLine();
                    readfirstname = reader.readLine();
                    readlastname = reader.readLine();
                    server.add(new Account(readuser, readpassword, readfirstname, readlastname));
                }
                else{
                    reader.close();
                    break;
                }
            }
        }
        catch(IOException e){
            System.out.println("ready to create new data file");
        }
    }
    
    public static void creatAccount(String name, String password, String firstname, String lastname){
        
        server.add(new Account(name, password, firstname, lastname));
        
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter("DataBase.txt"));
            for(Account data : server){
                writer.write(data.getAcc_data() + "\n");
            }
            writer.close();
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
    
    public static boolean haveThisName(String name){
        
        for(Account data : server){
            if(name.equals(data.getUsername())){
                return true;
            }
        }
        return false;
    }
    
    public static boolean check_id(String name, String pass){
        
        for(Account data : server){
            if(name.equals(data.getUsername())){
                if(pass.equals(data.getPassword())) return true;
            }
        }
        return false;
    }
    
    public static void login(String id){
        
        for(Account data : server){
            if(id.equals(data.getUsername())){
                myAC = data;
            }
        }
    }
    
    public static String getfullName(){
        return myAC.getfullname();
    }
    
    public static void addToList(String product, double price){
        products.add(new Product(product, price));
    }
    
    public static double sumprice(){
        double total = 0;
        for(Product cago : products){
            total += cago.getPrice();
        }
        return total;
    }
    
    public static String sendList(){
        String textList = "";
        String name;
        Double price;
        
        for(int round = 0; round < products.size(); round++){
            
            name = products.get(round).getName();
            price = products.get(round).getPrice();
            
            if(name.length() > 12){
                textList += (round + 1) + ". " + name + "\t" + price + "\n";
            }
            else if(name.equals("RAM DDR4 8GB") || name.equals("RAM DDR5 8GB")){
                textList += (round + 1) + ". " + name + "\t" + price + "\n";
            }
            else{
                textList += (round + 1) + ". " + name + "\t\t" + price + "\n";
            }
        }
        return textList;
    }
    
    public static void clearList(){
        products.clear();
    }
    
    public static void delete(int row){
        if(products.size() > row && row >= 0){
            products.remove(row);
        }
    }
    
    public static int productSize(){
        return products.size();
    }
    
    public static boolean haveSymbol(String text){
        String symbols = "0123456789+-*/!@#$%^&\";:<>?()_-=|\\{}[]\'";
        
        for(int symbol = 0; symbol < symbols.length(); symbol++){
            for(int c = 0; c < text.length(); c++){
                if(symbols.charAt(symbol) == text.charAt(c)) return true;
            }
        }
        return false;
    }
}
