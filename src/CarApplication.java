void main() {
    // Instance of this class
    CarController cc = new CarController();
    Saab95 saab95 = new Saab95();
    Volvo240 volvo240 = new Volvo240();
    saab95.setPositionX(200);
    saab95.setPositionY(80);

    // TODO uncomment, and adapt if necessary
    cc.cars.add(volvo240);
    cc.cars.add(saab95);



    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.frame.drawPanel.addCar(volvo240,cc.frame.drawPanel.volvoImage);
    cc.frame.drawPanel.addCar(saab95,cc.frame.drawPanel.saab95Image);
    cc.setPositionUpdater(cc.frame.drawPanel);
    cc.startTimer();
}