import java.util.ArrayList;
import java.util.Scanner;

public class Arena {
    private ArrayList<Personagem> listaPersonagens = new ArrayList<Personagem>();
    Scanner sc =  new Scanner(System.in);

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
        System.out.println("-----BUSCA POR NOME------");
        System.out.println("Resultados: ");
         for(int i = 0; i < listaPersonagens.size(); i++){
            if(listaPersonagens.get(i).getNome().equalsIgnoreCase(nome)){ //Se o nome do indice for igual o nome de busca
                return listaPersonagens.get(i);
            }
        }
        return null;
    }

    public void editarPersonagem(int id){
         System.out.println("Editando o Personagem: " + listaPersonagens.get(id).getNome());
         
         System.out.print("Novo nome: " );
         String novoNome = sc.nextLine();
         listaPersonagens.get(id).setNome(novoNome);

         System.out.print("Nova vida: " );
         int novaVida = sc.nextInt();
         listaPersonagens.get(id).setVida(novaVida);
    
         System.out.print("Novo dano: " );
         int novoDano = sc.nextInt();
         listaPersonagens.get(id).setDano(novoDano);
   }
}
