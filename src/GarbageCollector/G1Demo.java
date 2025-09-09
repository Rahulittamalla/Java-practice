package GarbageCollector;

public class G1Demo {
    public static void main(String[] args)
    {
        for(int i=0;i<1000;i++)
        {
            Object obj= new Object();
        }
        System.gc();

        byte[] largeArray= new byte[150 * 1024 * 1024];
        for(int i=0;i<500;i++)
        {
            Object obj2=new Object();
        }
        System.gc();

    }
}
