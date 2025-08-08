package aluno;

public class aluno {
    public double nota1, nota2, nota3;
    public String nome;
    public double total(){
        return nota1+nota2+nota3;
    }
    public String result(){
        if (total()>=60){
            return "\nPASS";
        }else {
            return "\nFIALED\nMISSING %.2f POINTS";
        }
    }

}
