package dsa;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

class Stack{
    int[] stack;
    int top;
    int size;

    Stack(int size){
        this.size=size;
        stack=new int[size];
        top=-1;
    }

    void push(int data){
        if(top==size-1){
            System.out.println("Stack OverFlow !!!!!");
        }

        else{
            top++;
            stack[top]=data;

        }


    }


    void pop(){
        if(top==-1){
            System.out.println("Stack UnderFlow!!!!!");
        }
        else {
            System.out.println(stack[top]);
            top--;
        }


    }
    void peek(){
        System.out.println(stack[top]);
    }

    boolean isEmpty(){
        if(top==-1){
            return true;
        }
        return false;
    }

    public void display() {
        for(int i:stack){
            System.out.println(i+" ");
        }
    }
}

public class Stack_impleamentation_using_Array {
    public static void main(String[] args) {
        System.out.print("enter the size of array :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        Stack newStack=new Stack(a);
        int e=0;
        while(e!=5) {
            System.out.println("select choice\n 1)pop\n2)push\n3)peek\n4)isEmpty 5)Display\n6)exit");
            int chs=sc.nextInt();
            switch (chs){
                case 1:newStack.pop();break;
                case 2:
                    System.out.println("Enter data to add:");
                    int data=sc.nextInt();
                    newStack.push(data);break;
                case 4: newStack.isEmpty();break;
                case 3: newStack.peek();break;
                case 6:e=5;break;
                case 5:newStack.display();
                default:
                    System.out.println("Invalid Choice :::!!!");
            }
        }
    }

}
