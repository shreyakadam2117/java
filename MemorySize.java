public class MemorySize{
public static void main(String[] args)
{
int Val=Integer.SIZE;
System.out.println((Val/8)+"byte");
System.out.println((Val/8)+"bits");

Val=Float.SIZE;
System.out.println((Val/8)+"byte");
System.out.println((Val/8)+"bits");

Val=Character.SIZE;
System.out.println((Val/8)+"byte");
System.out.println((Val/8)+"bits");

Val=Byte.SIZE;
System.out.println("Boolean="+(val/8)+"byte");
System.out.println("Boolean="+(val/8)+"bits");
}
}