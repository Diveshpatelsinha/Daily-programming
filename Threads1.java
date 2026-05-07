public class Thread1{
  public static void main(String[] args){
    System.out.println("main start");
    T1 t = new T1();
    t.start();
    System.out.println("main end");
  }
}
class T1 extends Thread{
  @Override
  public void run(){
    for(int i = 0; i<=10;i++){
      System.out.println(i);
    }
  }
