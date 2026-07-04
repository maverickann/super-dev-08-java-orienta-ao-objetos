import javax.swing.JOptionPane;

public class jogoExecutor {
    public void executar (){
        //classe nomeObjeto=new Classe ()
        //isntanciando (criar) um objeto da classe jpgp
       
 jogo counterStrike2 = new jogo();
        counterStrike2.nome="CS2";
        counterStrike2.preco=0;
        counterStrike2.parcelamentoDisponivel=0;
        counterStrike2.valorParcela = calcularValorParcela(counterStrike2);

         jogo redDeadRedemption2 = new jogo();
        redDeadRedemption2.nome="CS2";
        redDeadRedemption2.preco=34534;
        redDeadRedemption2.parcelamentoDisponivel=12;
        redDeadRedemption2.valorParcela = calcularValorParcela(redDeadRedemption2);
         jogo theWitcher3 = new jogo();
        theWitcher3.nome="CS2";
        theWitcher3.preco=300;
        theWitcher3.parcelamentoDisponivel=3;
        theWitcher3.valorParcela = calcularValorParcela(theWitcher3);
        
        JOptionPane.showMessageDialog(null,
    "=== Jogo 1 ===\n" +
    "Nome: " + counterStrike2.nome + "\n" +
    "Preço: R$ " + counterStrike2.preco + "\n" +
    "Parcelamento: " + counterStrike2.parcelamentoDisponivel + "x\n" +
    "Valor da Parcela: R$ " + counterStrike2.valorParcela + "\n\n" +

    "=== Jogo 2 ===\n" +
    "Nome: " + redDeadRedemption2.nome + "\n" +
    "Preço: R$ " + redDeadRedemption2.preco + "\n" +
    "Parcelamento: " + redDeadRedemption2.parcelamentoDisponivel + "x\n" +
    "Valor da Parcela: R$ " + redDeadRedemption2.valorParcela + "\n\n" +

    "=== Jogo 3 ===\n" +
    "Nome: " + theWitcher3.nome + "\n" +
    "Preço: R$ " + theWitcher3.preco + "\n" +
    "Parcelamento: " + theWitcher3.parcelamentoDisponivel + "x\n" +
    "Valor da Parcela: R$ " + theWitcher3.valorParcela
);
    }
    private double calcularValorParcela ( jogo jogo ){
        double valorParcela = jogo.preco / jogo.parcelamentoDisponivel ;
    return  valorParcela;  }
}
