public class InheritancanceTypeHybrid {
    public static void main(String[] args) {
        bird bi = new bird();
        bi.fly();
        bi.eat();
    }
}
class Animal{
    String nameOfAnimal;
    void eat(){
        System.out.println("I am not eat any thing because rohan eats me");
    }
    void papaName(){
        System.out.println("rohan is my father.");
    }
}
    class fish extends Animal{
        void swimSpeed(){
            System.out.println("speed of light se 1000 time less");
        }
    }
        class shark extends fish{
            void kill(){
                System.out.println("very harmful");
            }
        }
class bird extends Animal{
    void fly(){
        System.out.println("fly");
    }
}
class mammal extends Animal{
    void wake(){
        System.out.println("waking not so fast but it's brain very fast");
    }
}
