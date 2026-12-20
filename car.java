class Vehicle 
{
  void get(){
    int speed = 50;
    System.out.println("get "+speed);
  }
}
class bike extends Vehicle
{
  void getx(){
    super.get();
  }
  int speed = 70;
  
}
class car extends bike
{
  int speed = 100;
  void display()
  {
    System.out.println(speed);
  }
  public static void main(String[] args)
  {
    car cr = new car();
    cr.getx();
  }
}



