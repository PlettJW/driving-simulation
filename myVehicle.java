// CLASS: myVehicle
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: implements Vehicle, is also a queue item
//
//-----------------------------------------
import java.util.Random;

public class myVehicle implements Vehicle, Queue.QueueItem {
    private int speed;
    private int pos;
    private boolean coward;
    private char symbol;
    public myVehicle() {
        speed = 0;
        pos = 0;
        //randomly generate the other traits
        Random rng = new Random();
        //1 of 10 is coward
        int r = rng.nextInt(10);
        if(r == 0) {
            coward = true;
            //now for the character
            r = rng.nextInt(8);
            setSymbolCoward(r);

        }
        else {
            coward = false;
            //now for the character
            r = rng.nextInt(36);
            setSymbolReg(r);
        }

    }
    //helper to keep it clean
    //sets the non coward symbols
    private void setSymbolReg(int r) {
        if(r == 0)
            symbol = 'a';
        else if(r == 1)
            symbol = 'b';
        else if(r == 2)
            symbol = 'c';
        else if(r == 3)
            symbol = 'd';
        else if(r == 4)
            symbol = 'e';
        else if(r == 5)
            symbol = 'f';
        else if(r == 6)
            symbol = 'g';
        else if(r == 7)
            symbol = 'h';
        else if(r == 8)
            symbol = 'i';
        else if(r == 9)
            symbol = 'j';
        else if(r == 10)
            symbol = 'k';
        else if(r == 11)
            symbol = 'l';
        else if(r == 12)
            symbol = 'm';
        else if(r == 13)
            symbol = 'n';
        else if(r == 14)
            symbol = 'o';
        else if(r == 15)
            symbol = 'p';
        else if(r == 16)
            symbol = 'q';
        else if(r == 17)
            symbol = 'r';
        else if(r == 18)
            symbol = 's';
        else if(r == 19)
            symbol = 't';
        else if(r == 20)
            symbol = 'u';
        else if(r == 21)
            symbol = 'v';
        else if(r == 22)
            symbol = 'w';
        else if(r == 23)
            symbol = 'x';
        else if(r == 24)
            symbol = 'y';
        else if(r == 25)
            symbol = 'z';
        else if(r == 26)
            symbol = '0';
        else if(r == 27)
            symbol = '1';
        else if(r == 28)
            symbol = '2';
        else if(r == 29)
            symbol = '3';
        else if(r == 30)
            symbol = '4';
        else if(r == 31)
            symbol = '5';
        else if(r == 32)
            symbol = '6';
        else if(r == 33)
            symbol = '7';
        else if(r == 34)
            symbol = '8';
        else if(r == 35)
            symbol = '9';

    }

    //sets the coward symbols
    private void setSymbolCoward(int r) {
        if(r == 0)
            symbol = '!';
        else if(r == 1)
            symbol = '@';
        else if(r == 2)
            symbol = '#';
        else if(r == 3)
            symbol = '$';
        else if(r == 4)
            symbol = '%';
        else if(r == 5)
            symbol = '^';
        else if(r == 6)
            symbol = '&';
        else if(r == 7)
            symbol = '*';
    }
    @Override
    public void increaseSpeed(int by) {
        //dont know the speed limit here so that will be controlled elsewhere
        if(by >= 0) {
            speed += by;
        }
    }

    @Override
    public void decreaseSpeed(int by) {
        //will not go negative
        if(by >=speed )
            speed = 0;
        else
            speed -= by;
    }

    @Override
    public int currentSpeed() {
        return speed;
    }

    @Override
    public int getPosition() {
        return pos;
    }

    @Override
    public boolean willCrashWithOnMove(Vehicle other) {
        if(other.getPosition() <= pos + speed)
            return true;

        return false;
    }

    @Override
    public void move() {
        //cowards will randomly slow down when moved sometimes
        if(coward) {
            Random rng = new Random();
            int r = rng.nextInt(4);

            //cowards slow down by a random amount including stopping
            if (r == 0) {
                r = rng.nextInt(currentSpeed() + 1);
                decreaseSpeed(r);
            }
        }
        //we dont have accesss to lots of stuff here so we just gotta trust
        //that it will only be moved when its okay
        pos +=speed;
    }

    @Override
    public boolean nervous() {
        return coward;
    }

    @Override
    public char asChar() {
        return symbol;
    }
}
