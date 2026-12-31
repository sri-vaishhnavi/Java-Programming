class Box<T>{
    T value;

    Box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("value :" + value);
    }
}
public class geneticsclassex1{
    public static void main(String[]args){
        Box<Integer> obj1 = new Box<>(100);
         Box<String> obj2 = new Box<>("java");
          Box<Double> obj3 = new Box<>(100.88);

          obj1.display();
          obj2.display();
          obj3.display();
    }
}