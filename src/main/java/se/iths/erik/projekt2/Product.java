package se.iths.erik.projekt2;

abstract class Product {
    private int articleID;
    private String title;
    private double price;
    private String description;

    abstract String category();

    public int getArticleID() {
        return articleID;
    }
    public String getTitle() {
        return title;
    }
    public double getPrice() {
        return price;
    }
    public String getDescription() {
        return description;
    }

    public void setArticleID(int articleID) {
        this.articleID = articleID;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}

class Apparel extends Product {
    @Override
    String category() {
        return "Apparel";
    }
}

class Accessories extends Product {
    @Override
    String category() {
        return "Accessories";
    }
}

class Music extends Product {
    @Override
    String category() {
        return "Music";
    }
}
