// CLASS: myTimeUnitInstant
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: implements TimeUnitInstant
//
//-----------------------------------------
public class myTimeUnitInstant implements TimeUnitInstant{
    private int time;
    public myTimeUnitInstant()
    {
        time = 0;
    }
    @Override
    public void increment() {
        time++;
    }

    @Override
    public int asInteger() {
        return time;
    }

    @Override
    public TimeUnitInstant fromInteger(int value) {
        myTimeUnitInstant temp = new myTimeUnitInstant();
        temp.time = value;
        return temp;
    }

    @Override
    public TimeUnitInstant instant() {

        return fromInteger(time);
    }
}
