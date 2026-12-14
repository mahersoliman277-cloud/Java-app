package Main_code;
public class Bus extends Car{
  @Override
  int getmodel(int model){
    System.out.println("hilow");
    return model;
  }
  @Override
  void setmodel(int model){
    this.model=model;
  }
}