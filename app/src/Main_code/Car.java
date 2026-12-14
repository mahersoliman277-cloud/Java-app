package Main_code;
public abstract class Car {
  public Car(){
    System.out.println("hi");
  }
  int model;
  private String name;

  abstract int getmodel (int model);
  
  abstract void setmodel(int model);
  
  String getname(){
    return name;
  }
  
  void setname(String name){
    this.name=name;
  }
}