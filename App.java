public class App {
    scanner scanner = new Scanner(System.in);
    static double valortotalestoque;    
    public static void main(String[] args) throws Exception {
       
        Produto produto = new Produto(); 
    
    Produto produto1 = new Produto("Coca-cola", 5.0);
    Produto produto2 = new Produto("Pepsi", 4.5);
produto1.preco = 5.0;
produto1.nome = "Coca-cola";
produto2.preco = 4.5;
produto2.nome = "Pepsi";
produto.quantidade = 10;

produto.vender();
produto1.vender();  
produto.exibirInformacoes();
produto1.exibirInformacoes();   
valortotalestoque = produto.calcularValorTotalEstoque();
System.out.println("Valor total do estoque: " + valortotalestoque); 
scanner.close();

}

}
