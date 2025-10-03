package ucb.estudo.escolamusica;

public class PianoExercicio extends InstrumentoMusical {
    private int numeroTeclas;

    public PianoExercicio(String nome, String material, int numeroTeclas) {
        super(nome, material);
        this.numeroTeclas = numeroTeclas;
    }

    @Override
    public void tocar() {
        System.out.println("Executando uma peça clássica no " + nome + " com " + numeroTeclas + " teclas.");
    }
}
