package padroesestruturais.facade;

public class ReprodutorFacade {

    private SistemaAudio audio;
    private SistemaVideo video;
    private SistemaArquivos arquivos;

    public ReprodutorFacade() {
        audio = new SistemaAudio();
        video = new SistemaVideo();
        arquivos = new SistemaArquivos();
    }

    public void reproduzir() {
        arquivos.carregar();
        audio.ligar();
        audio.ajustarVolume();
        video.ligar();

        System.out.println("Reprodução iniciada");
    }
}