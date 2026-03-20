public class Vetor {
    int[] vetor;
    int tamanho;
    int numElementos = 0;

    public Vetor(int tamanho) {
        this.tamanho = tamanho;
        vetor = new int[tamanho];

    }

    public boolean inserir(int valor){
        if(numElementos == tamanho){
            System.out.println("vetor cheio");
            return false;
        }

        vetor[numElementos] = valor;
        numElementos++;

        return true;

        /*for (int i = 0; i < tamanho; i++){
            if (vetor[i] == 0){
                vetor[i] = valor;
                numElementos++;
                return true;
            }
        }

        return false;*/

    }
    public boolean remover(int posicao){
        return false;

    }
    public int buscar(int valor){
        return -1;
    }

    public int getNumElementos(){
        return numElementos;
    }
}
