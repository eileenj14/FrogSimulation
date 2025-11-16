public class Main
{
    public static void main(String[] args)
    {
        FrogSimulation f = new FrogSimulation(24, 5);
        for(int i = 0; i < 5; i++)
        {
            System.out.println(f.simulate());
        }
        System.out.println(f.runSimulations(400));
    }
}
