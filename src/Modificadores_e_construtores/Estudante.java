public class Estudante{
    
    private static String faculdade = "UFG";
    private String nome;
    private String matricula;
    private int periodo;

    Estudante(){
        this.nome ="Indefinido";
        this.matricula = "0";
        this.periodo = 1;
    }

    Estudante(String nome){
        this();
        this.nome = nome;
    }

    Estudante(String nome, String matricula, int periodo){
        this.nome = nome;
        this.matricula = matricula;
        this.setPeriodo(periodo);
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getPeriodo() {
        return periodo;
    }

    public String getFaculdade() {
        return faculdade;
    }

    public static void setFaculdade(String faculdade) {
        Estudante.faculdade = faculdade;
        System.out.println("Transferindo de Faculdade...");
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPeriodo(int periodo) {
        if (periodo > 0){
            this.periodo = periodo;
        } else {
            System.out.println("Erro: O período deve ser maior que zero.");
        }
    }

    public void status(){
        System.out.println("Nome: "+this.getNome());
        System.out.println("Matricula: "+this.getMatricula());
        System.out.println("Periodo: "+this.getPeriodo());
        System.out.println("Faculdade: "+this.getFaculdade()+"\n");
    }
}