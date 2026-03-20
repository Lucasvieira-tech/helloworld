import javax.swing.text.Style;

public class teste02 {

    public static void main(String[] args) {
        //Instanciar um objeto => Criar um objeto
        //Classe (Tipo) objeto = cria efetivamente o objeto
        Exercicio exercicio1 = new Exercicio();
        exercicio1.nome = "Supino";
        exercicio1.musculo = "Peitoral";
        exercicio1.descricao = "é um exercicio . . .";
        exercicio1.serie = 3;
        exercicio1.repeticao = 15;
        exercicio1.carga = 70;
        exercicio1.dificuldade = 3;
        exercicio1.imagem = "imagemSupino.jpg";

    }
}
         //METODO COM RETORNO
         //public TIPO RETORNO nomeMetodo(){}
         // SEMPRE devemos retornar o tipo solicitando e usamos a palavra return valor/variável

        public  String exibirComRetorno(){
            String mensagem = "\nDescrição do exercício\n" + "nome" + "\n" +
                    "musculo" + "\n" +
                    "descricao" + "\n" +
                    "Series:" +  "\n" +
                    "Repetições:" + "\n" +
                    "Carga:" + "\n" +
                    "Dificuldade:" + "\n" +
                    "========================================================";

            return  mensagem;
        }