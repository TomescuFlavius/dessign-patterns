package app.creational.builderPattern;

public class Car implements Comparable<Car> {
    private int id;
    private String model;
    private String color;
    private int km;

    public Car(){
        this.id=0;
        this.model=null;
        this.color=null;
        this.km=0;
    }

    public Car (Builder builder){
        this.id=builder.id;
        this.model=builder.model;
        this.color=builder.color;
        this.km=builder.km;
    }

    public Car(int id, String model, String color, int km){
        this.id=id;
        this.model=model;
        this.color=color;
        this.km=km;
    }


    public  static Builder builder(){
        return  new Builder();
    }

    @Override
    public String toString(){
        return id+","+model+","+color+","+km;
    }

    @Override
    public boolean equals(Object o){
        Car car=(Car) o;

        return this.id==car.id;
    }

    @Override
    public int compareTo(Car o) {

        if (this.km>o.km){
            return 1;
        }
        else if (this.km< o.km){
            return -1;
        }
        return 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getKm() {
        return km;
    }

    public void setKm(int km) {
        this.km = km;
    }




    public static class Builder{
        private int id;
        private String model;
        private String color;
        private int km;

        public Builder id(int id){
            this.id=id;
            return this;
        }

        public Builder model(String model){
            this.model=model;
            return this;
        }

        public Builder color(String color){
            this.color=color;
            return this;
        }

        public Builder km(int km){
            this.km=km;
            return this;
        }

        public Car build(){
            return new Car(this);
        }




    }
}
