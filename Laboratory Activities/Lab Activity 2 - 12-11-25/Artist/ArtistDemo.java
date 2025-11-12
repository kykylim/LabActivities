public class ArtistDemo {
    public static void main(String[] args) {
        Artist artist = new Artist("Elena Rivera", "Mexican", 30, "Performing Arts");
        artist.displayInfo();

        System.out.println();

        Singer singer = new Singer("Noah Bennett", "British", 26, "Music", Genre.ROCK);
        singer.displayInfo();

        System.out.println();

        Painter painter = new Painter("Isabella Moreno", "Italian", 38, "Visual Arts", Medium.OIL);
        painter.displayInfo();

        System.out.println();

        Writer writer = new Writer("Lucas Tan", "Malaysian", 25, "Creative Writing", WritingStyle.FICTION);
        writer.displayInfo();

        System.out.println();

        Dancer dancer = new Dancer("Ayaka Suzuki", "Japanese", 31, "Dance", DanceStyle.BALLET);
        dancer.displayInfo();
    }
}

