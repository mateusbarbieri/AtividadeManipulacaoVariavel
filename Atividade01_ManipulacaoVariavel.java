public class Trabalho {

        public static void main(String[] args){

            String nome = "Mateus";
            String saudacao = "Ola" + nome+ " seja bem vindo";
            int idade = 18;
            int idade2 = 18;
            double altura = 1.78;
            double alturaTotal = altura*2;
            boolean estudante = true;


            int idadeTotal = idade + idade2;

            System.out.println(saudacao);
            System.out.println("Ola meu nome é: " + nome);
            System.out.println("Sou estudante ? " + estudante);
            System.out.println("Atualmente eu tenho : " + idade);
            System.out.println( "Daqui 18 anos eu vou ter : " + idadeTotal);
            System.out.println("Minha altura e de : " + altura);
            System.out.println("A minha altura dobrada seria " + alturaTotal);


        }
    }