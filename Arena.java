import java.util.ArrayList;

public class Arena {
    private ArrayList<Personagem> listaPersonagems = new ArrayList<Personagem>();

    public void cadastrarPersonagem(Personagem personagem){
        listaPersonagems.add(personagem);
    }

    public void listaPersonagems(){
        System.out.println("-----LISTA DE PERSONAGENS-----");
        for(int i = 0; i < listaPersonagems.size(); i++){
            System.out.println(i+1 + ". "+ listaPersonagems.get(i).getNome());
        }
    }
    
}
