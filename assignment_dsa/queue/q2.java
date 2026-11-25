package assignment_dsa.queue;

import java.util.*;

public class q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String s=sc.next();
        int n=s.length();
        int m=sc.nextInt();

        Queue<Character> q=new LinkedList<>();

        for(int i=0;i<n;i++){
            q.add(s.charAt(i));
        }
        for(int k=0;k<m;k++){
            int position=sc.nextInt();
            Queue<Character> temp=new LinkedList<>();

            for(int i=1;i<=s.length();i++){
                char ch=q.poll();
                if(i==position){
                    if(ch=='0'){
                        ch='1';
                    }
                    else{
                        ch='0';
                    }
                }
                temp.add(ch);
            }
            q=temp;
            int current=0;
            int longest=0;
            char previous=' ';

            for(char ch:q){
                if(ch==previous){
                    current++;
                }
                else{
                    current=1;
                    previous=ch;
                }
                 longest=Math.max(longest,current);
            }
            System.out.println(longest + " ");
           
        }
    }
}
