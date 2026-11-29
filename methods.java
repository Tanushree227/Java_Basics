public class methods {
    public void display()
    {
        System.out.println("Methods: Block of code that performs specific task.");
    }

    //Types of methods in Java
    //1. No parameters No return value
    //2. Parameters No return value
    //3. No parameters but return value
    //4. Parameters and returns a value
    public static void greet()
    {
        System.out.println("Hakuna Matata");
    }

    public static void displayName(String name)
    {
        System.out.println("Hola " +name);
    }

    public static int getID()
    {
        int id = 101;
        return id;
    }

    public static int efficiency(int power, int days)
    {
        return power * days;
    }

    //Static Methods: a method which uses "static" keyword and belongs to the class rather than a individual object.
    public static void displayStatic()
    {
        System.out.println("I'm invincible");
    }

    public static void main(String[] args)
    {
        methods m = new methods();
        m.display();
        greet();
        displayName("Thor");
        int id = getID();
        System.out.println("Your ID is: " +id);
        int eff = efficiency(3500, 30);
        System.out.println("Hits with efficiency: " +eff);

        //static methods can be called without creating any objects.
        displayStatic();

        //we can call a static method directly from another staic method in the same class.
        methods.displayStatic();
    }
}
