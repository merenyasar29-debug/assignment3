import javax.swing.*;

void main() {
    // Instance of this class
    VehicleFactory SaabFactory = new SaabFactory() ;
    VehicleFactory VolvoFactory = new VolvoFactory();
    CarModel model = new CarModel(700, 500, SaabFactory);
    CarController cc = new CarController(model);
    Vehicle saab = SaabFactory.createVehicle();
    Vehicle volvo = VolvoFactory.createVehicle();
    model.addCar(saab);
    model.addCar(volvo);
    CarView frame = new CarView("CarView", cc);
    saab.setPositionX(200);
    saab.setPositionY(200);
    // Start a new view and send a reference to the controlle
    frame.drawPanel.addCar(volvo, frame.drawPanel.volvoImage);
    frame.drawPanel.addCar(saab,frame.drawPanel.saab95Image);
    model.addObserver(frame.drawPanel);
    cc.startTimer();
}