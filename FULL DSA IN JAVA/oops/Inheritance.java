public class Inheritance {
    public static void main(String[] args) {
        fish f1 = new fish();
        f1.swimSpeed();
    }
}

//parent ya base class 
class Animal{
    String nameOfAnimal;
    void eat(){
        System.out.println("I am not eat any thing because rohan eats me");
    }
    void papaName(){
        System.out.println("rohan is my father.");
    }
}
//child class ya derived class and also subclass
class fish extends Animal{
    void swimSpeed(){
        System.out.println("speed of light se 1000 time less");
    }
}