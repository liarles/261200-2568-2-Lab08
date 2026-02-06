public class Bob implements Runnable{

    String color;
    double x;
    double y;
    int width;
    String dot;

    public Bob(String color, double x, double y, int width, String dot){
        this.color = color;
        this.x = x;
        this.y = y;
        this.width = width;
        this.dot = dot;
    }
    public void run() {
        Turtle bob = new Turtle();
        bob.up();
        bob.penColor(color);
        bob.width(width);
        bob.setPosition(x,y);
        bob.speed(1);
        bob.down();
        for(int j = 0; j < 36; j++){
            for (int i = 0; i < 150; i++) {
                bob.down();
                bob.forward(5);
                bob.width(4);
                if (i % (150 / 3) == 0) {
                    bob.left(120);
                    bob.dot(dot, 20);
                }
            }
            bob.left(10);
        }
        bob.up();
        bob.setPosition(-100,100);

    }


}


