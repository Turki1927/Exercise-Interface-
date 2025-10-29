public class Main {
    public static void main(String[] args) {
        System.out.println("**********q1************");

        Book b1 = new Book("java learn",90,"Majd");

        System.out.println("The book name is:"+b1.getName()+" Price:"+b1.getPrice()+" The Author is "+b1.getAuthor()+"\n"
       + "Price After Discount :"+b1.getDiscount());
        Movie m1 = new Movie("Interstellar",200,"Christopher Nolan");

        System.out.println("The Movie name is:"+m1.getName()+" Price:"+m1.getPrice()+" The Author is "+m1.getDirector()+"\n"
                + "Price After Discount :"+m1.getDiscount());


        System.out.println("**********q2************");

        MovablePoint movable = new MovablePoint(12,5,6,8);
        System.out.println("X will move "+movable.getxSpeed() +" where X ="+movable.getX() +" to right ");
        movable.moveRight();
        System.out.println("Now X ="+movable.getX());
        System.out.println("X will move "+movable.getxSpeed() +" where X ="+movable.getX() +" to left ");
        movable.moveLeft();
        System.out.println("Now X ="+movable.getX());


        System.out.println("Y will move "+movable.getySpeed() +" where Y ="+movable.getY() +" to up ");
        movable.moveUp();
        System.out.println("Now Y ="+movable.getY());
        System.out.println("Y will move "+movable.getySpeed() +" where Y ="+movable.getY() +" to Down ");
        movable.moveDown();
        System.out.println("Now Y ="+movable.getY());










    }
}
