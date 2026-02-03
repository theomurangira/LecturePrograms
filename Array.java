import java.util.random.RandomGenerator;
public class Array{
   public static  int[] generate(int start, int end,int sz){
        RandomGenerator generator=RandomGenerator.getDefault();
        int[] numbers=new int[sz];
        for (int i=0;i<sz;++i)
            numbers[i]=generator.nextInt(start,end);

        return numbers;
        
    }
 public static void display(int[] numbers){
    for (int i:numbers)
        System.out.println(i);
 }
    public static void main(String[]args){
        int [] numbers=generate(1, 20, 50);
        display(numbers);


        System.out.println("Hello World");
    }
}