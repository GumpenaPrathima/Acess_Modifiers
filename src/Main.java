import java.util.Scanner;

class Main{
    public int add(int a,int b){
        return a+b;
    }
    protected String clgName="Kmec";
    public static void main(String[] args){
        Main obj=new Main();
        System.out.println(obj.clgName);
        int c=obj.add(13,22);
        System.out.println("sum is"+c);

    }
}