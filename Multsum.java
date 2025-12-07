
import java.util.*;
class multsum{ 
   public  static void main(String []arg){
int row,col;
Scanner sc=new Scanner(System.in);
System.out.println("enter a number of row");
row=sc.nextInt();
System.out.println("enter a number of column");
col=sc.nextInt();
int [][]A=new int[row][col];
int [][]B=new int[row][col];
int [][]sum=new int[row][col]; 
System.out.println("Enter a element of first array");
for(int i=0;i<row;i++)
{
for(int j=0;j<col;j++)
{
A[i][j]=sc.nextInt();
}}
System.out.println("Enter a element of Second array");
for(int i=0;i<row;i++)
{
for(int j=0;j<col;j++)
{
B[i][j]=sc.nextInt();
}}

for(int i=0;i<row;i++)
{
for(int j=0;j<col;j++)
{
sum[i][j]=B[i][j]+A[i][j];
}}
System.out.println("the sum of two array ");
for(int i=0;i<row;i++)
{
for(int j=0;j<col;j++)
{
System.out.print(sum[i][j]+" ");
}
System.out.print("\n");
}}}



