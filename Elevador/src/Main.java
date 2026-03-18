public class Main {
    public static void main(String[] args) {

        // puxa todas as funções criadas do elevador

        Elevador elevador = new Elevador(6);

        elevador.mostrarAndar();
        elevador.abrirPorta();
        elevador.subir(); // não sobe se a porta estiver aberta
        elevador.fecharPorta();

        elevador.subir(); // não sobe mais do que o total de andares
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.mostrarAndar();

        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.mostrarAndar();

        elevador.statusPorta(); // mostra se a porta esta aberta ou fechada
    }
}