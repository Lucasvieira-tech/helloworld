public class Exercicio {
    //Atributos

    String nome;

    String musculo;

    String descricao;

    String imagem;

    int serie;

    int repeticao;

    double carga;

    double dificuldade;

    //Métodos => Ações
    //Escrevo um trecho de código,esse metodo pode ser usado várias vezes.
    //public =>  metodo público
    //void => é um tipo (vazio) de retorno | É um metodo SEM RETORNO
    //Nome de metodo: começa com letra minúscula,usa padrão camelCase,não pode conter carac. especiais;

    public  void  exibir(){ //Assinatura de um metodo
        System.out.println("Descrição do exercício");
        System.out.println(exercicio1.nome + "\n" +
                exercicio1.musculo);
        System.out.println(exercicio1.descricao);
        System.out.println("Séries:" + exercicio1.serie);
        System.out.println("Repetições:" + exercicio1.repeticao);
        System.out.println("Carga:" + exercicio1.carga);

    }


}
