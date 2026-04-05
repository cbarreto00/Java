public class Programa{

    public static void main(String[] args){

        Estudante aluno1 = new Estudante();

        System.out.println("\nConstrutor Padrão:");
        aluno1.status();

        Estudante aluno2 = new Estudante("Cauã");
        
        System.out.println("\nConstrutor com Nome:");
        aluno2.status();

        Estudante aluno3 = new Estudante("Vicente","202400317",6);
        
        System.out.println("\nConstrutor completo:");
        aluno3.status();

        Estudante.setFaculdade("UNB");

        System.out.println("\nConstrutor Padrão:");
        aluno1.status();

        System.out.println("\nConstrutor com Nome:");
        aluno2.status();

        System.out.println("\nConstrutor completo:");
        aluno3.status();
    }
}