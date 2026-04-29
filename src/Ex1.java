void main() {
    Scanner sc=new Scanner(System.in);
    IO.println("Digite um número que você deseja ver o resultado ");
  int n = sc.nextInt();
 int m =1;
 for (int i=1; i<=n; i++){
     m*=i;
     IO.println(m);
 }


}