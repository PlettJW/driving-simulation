// CLASS: myTimeDrivenSimulation
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: implements TimeDrivenSimulation
//
//-----------------------------------------
public class myTimeDrivenSimulation implements TimeDrivenSimulation{
    private TimeUnitInstant currTime;
    //contains all settings, we dont need to store em here
    private RoadSimulatorSettings currSettings;
    private Road theRoad;
    int trafficFlow;
    public myTimeDrivenSimulation() {
        currSettings = new myRoadSimulatorSettings();
        currTime = new myTimeUnitInstant();
        trafficFlow = 0;
        theRoad = new myRoad();
    }

    //mega fucntion that drives the whole simulation
    //increments the time
    //moves all the cars
    //--makes sure they wont crash first by adjusting speed
    //--note: nervous cars will change there own speed
    //-------since they only decrease though they will never crash
    //adds more cars when there is space
    //removes and counts cars that leave the road
    @Override
    public void step() {
        //advance time
        currTime.increment();

        //go backwards down the road and move all the vehicles
        Vehicle front = null;
        Vehicle back = null;

        for (int i = currSettings.getRoadLength(); i >= 0; i--) {
            back = theRoad.getVehicleAt(i);

            //we found a car
            if( back != null) {
                //whats its speed reletive to limit/ how much could it speed up
                int belowLim = currSettings.getSpeedLimit() - back.currentSpeed();

                //there is no car infront speed up and move
                if(front == null) {
                    back.increaseSpeed(belowLim);
                    back.move();

                }
                else {
                    //we have a car infront of this one to worry about

                    //if the cars will not crash back can speed up
                    //speed back up to limit, make sure it doesnt crash in the next bit
                    if(!back.willCrashWithOnMove(front)) {
                       back.increaseSpeed(belowLim);
                    }

                    //if back was gonna crash front or its been sped up to much and now will...
                    //slow it down so it wont
                    while(back.willCrashWithOnMove(front)) {
                        back.decreaseSpeed(1); //slow down as little as possible
                    }
                    //now know we can move back without a crash, even if it means back is stopped
                    back.move();
                }
                //once done moving the back car it becomes the front car
                front = back;
                back = null;
            }
            //continue down the road till we find the next back car
        }

        //possibly add a new car
        if(theRoad.getVehicleAt(0) == null) {
            theRoad.addVehicle(new myVehicle());
        }

        //Road dos not include a way to remove a vehicle but myRoad uses a queue so i made it implement queue as well
        //can use queue methods to remove vehicles from the end of the road
        Vehicle temp = null;
        myRoad road = (myRoad) theRoad;

        boolean checkedEnd = false; //has the end of the road been checked yet
        while(!checkedEnd) {
            temp = (Vehicle) road.peekAtEnd();
            if(temp!= null) { //found a car, is it past the end
                if(temp.getPosition() > currSettings.getRoadLength()) {
                    //found a car thats past the end remove it
                    road.dequeue();
                    trafficFlow++;
                    //since we removed that car we need to check the next car
                    //not done checking and will loop
                }
                else //car was still on the road, have now checked
                    checkedEnd = true;
            }
            else //no car, well we checked
                checkedEnd = true;
        }
    }

    @Override
    public TimeUnitInstant currentTime() {
        return currTime.instant();
    }

    @Override
    public TimeUnitInstant maxTime() {
        return currSettings.getMaxTimeInstant();
    }

    @Override
    public void printState() {
        //need to print out all the vehicles and put the correct spaces between them
        Vehicle temp = null;
        System.out.print("\r");
        for (int i = 0; i < currSettings.getRoadLength(); i++) {
            temp = theRoad.getVehicleAt(i);
            if(temp == null)
                System.out.print("_");
            else
                System.out.print("" + temp.asChar());
        }

    }

    @Override
    public void printReport() {
        System.out.printf( "\nTraffic Flow: " + trafficFlow);
    }

    @Override
    public void applySettings(TimeDrivenSimulationSettings settings) {
        currSettings = (myRoadSimulatorSettings)settings;
    }
}
