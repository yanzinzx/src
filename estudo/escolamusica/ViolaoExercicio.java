package ucb.estudo.escolamusica;

public class ViolaoExercicio extends InstrumentoMusical {
    private int numeroCordas;

    public ViolaoExercicio(String nome, String material, int numeroCordas) {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando uma melodia suave no " + nome + " com " + numeroCordas + " cordas.");
    }
}
