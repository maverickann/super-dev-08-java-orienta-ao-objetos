import javax.swing.JOptionPane;

public class fabricanteExecutor {
    public void executar(){

        fabricante lamborgini = new fabricante();
        lamborgini.nome="Lamborgini";
        lamborgini.CNPJ="000065";
        lamborgini.percentualLucro=450000;
        lamborgini.faturamento=4300.000;
        lamborgini.valorTotal=calcularLucro(lamborgini);

             JOptionPane.showMessageDialog(null,
                "=== DADOS DA FABRICANTE ===\n"
                + "Nome: " + lamborgini.nome + "\n"
                + "CNPJ: " + lamborgini.CNPJ + "\n"
                + "Percentual de Lucro: " + lamborgini.percentualLucro + "%\n"
                + "Faturamento: R$ " + lamborgini.faturamento + "\n"
                + "Valor Total: " + lamborgini.valorTotal);
    }
    
    private double calcularLucro (fabricante fabricante){
         double valorTotal=fabricante.percentualLucro/100;
         return valorTotal;
        }
   
}
