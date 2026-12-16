import java.util.ArrayList;

public class Arena {
    private ArrayList<Personagem> listaPersonagens = new ArrayList<Personagem>();

    public void cadastrarPersonagem(Personagem personagem){
        listaPersonagens.add(personagem);
    }

    public void listarPersonagens(){ //LISTA TODOS OS PERSONAGENS
        System.out.println("-----LISTA DE PERSONAGENS-----");
        for(int i = 0; i < listaPersonagens.size(); i++){
            System.out.println(i + ". "+ listaPersonagens.get(i).getNome());
        }
    }

    public void excluirPersonagem(int numeroId){ //TIRA UM PERSONAGEM DA LISTA
        System.out.println("O personagem " + listaPersonagens.get(numeroId).getNome() + " foi removido.");
        System.out.println("Consulte a lista de personagens para obter indices atualizados.");
        listaPersonagens.remove(numeroId);
    }

    public Personagem buscarPorNome(String nome){
         for(int i = 0; i < listaPersonagens.size(); i++){
            if(listaPersonagens.get(i).getNome().equalsIgnoreCase(nome)){ //Se o nome do indice for igual o nome de busca
                return listaPersonagens.get(i);
            }
        }
    }
}
