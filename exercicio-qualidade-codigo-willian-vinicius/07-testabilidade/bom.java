class Servico {
    public String buscar(){
        return "dados";
    }
}

public class bom {

    private Servico servico;

    public bom(Servico servico){
        this.servico = servico;
    }

    public void executar(){
        System.out.println(servico.buscar());
    }

}