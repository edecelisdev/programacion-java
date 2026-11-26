package ud07.radiostation;

public class RadioStation {
    public static void main(String[] args) {
        AudioElement list40 = new PlaybackSequence("List 40");
        AudioElement salsa = new PlaybackSequence("Salsa");
        AudioElement program = new PlaybackSequence("Program");

        PlaybackSequence psList40 = (PlaybackSequence)list40;
        PlaybackSequence psSalsa = (PlaybackSequence)salsa;
        PlaybackSequence psProgram = (PlaybackSequence) program;

        psList40.add(new Song("Despacito", "despacito.mp3", 10));
        psList40.add(new Commercial("Movistar", "movistar.mp3", 30));
        psList40.add(new Song("Black summer", "black_summer.mp3", 8));
        psList40.add(new Commercial("Campofrío", "campofrio.mp3", 100));
        psList40.add(new Song("De perreo", "de_perreo.mp3", 7));
        psList40.add(new OwnAudio("Noticia local", "noticia_local001.mp3"));

        psSalsa.add(new Song("Gitana", "gitana.mp3", 5));
        psSalsa.add(new Commercial("Telepizza", "telepizza.mp3", 100));
        psSalsa.add(new OwnAudio("Noticia internacional", "noticia_internacional001.mp3"));
        psSalsa.add(new Song("Amores como el nuestro", "amores_como_el_nuestro.mp3", 5));

        psProgram.add(list40);
        psProgram.add(new Commercial("Coca Cola", "coca_cola.mp3", 120));
        psProgram.add(salsa);

        System.out.println(program);
        program.play();
        System.out.println("Duración: " + program.duration());
        System.out.println("Beneficio: " + program.profit());
    }
}
