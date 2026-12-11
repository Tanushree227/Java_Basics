public class Arrays {
    public static void main(String[] args)
    {
        //primitive array
        int[] id = {10, 20, 30, 40, 50, 60};
        System.out.print("Primitive Array: ");
        for(int n: id)
        {
            System.out.print(n+ " ");
        }
        System.out.println();

        //reference array
        String[] avengers = {"Hulk", "Thor", "IronMan", "Captain America", "Black Widow", "Hawkeye"};
        System.out.print("Reference Array: ");
        for(String s: avengers)
        {
            System.out.print(s+ " ");
        }
    }
}
