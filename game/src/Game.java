import java.time.Year;
import java.util.Objects;

enum Platform { PC, PLAYSTATION, XBOX, NINTENDO, MOBILE }

public class Game {
    // 1) Atributos privados (encapsulamento)
    private String title;
    private String genre;
    private double price;
    private int ageRating;      // 0 a 18
    private int releaseYear;    // intervalo razoável
    private Platform platform;

    // 2) Construtor padrão (sem parâmetros)
    public Game() {
        // valores default seguros
        this("Untitled", "Unknown", 0.0, 0, Year.now().getValue(), Platform.PC);
    }

    // 3) Construtor básico (título e preço)
    public Game(String title, double price) {
        this(title, "Unknown", price, 0, Year.now().getValue(), Platform.PC);
    }

    // 4) Construtor completo (todos os campos)
    public Game(String title, String genre, double price,
                int ageRating, int releaseYear, Platform platform) {
        setTitle(title);
        setGenre(genre);
        setPrice(price);                // valida preço negativo aqui
        setAgeRating(ageRating);
        setReleaseYear(releaseYear);
        setPlatform(platform);
    }

    // 5) Getters
    public String getTitle()       { return title; }
    public String getGenre()       { return genre; }
    public double getPrice()       { return price; }
    public int getAgeRating()      { return ageRating; }
    public int getReleaseYear()    { return releaseYear; }
    public Platform getPlatform()  { return platform; }

    // 6) Setters com validação
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Título não pode ser vazio.");
        this.title = title.trim();
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty())
            throw new IllegalArgumentException("Gênero não pode ser vazio.");
        this.genre = genre.trim();
    }

    public void setPrice(double price) {
        if (price < 0)
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        this.price = price;
    }

    public void setAgeRating(int ageRating) {
        if (ageRating < 0 || ageRating > 18)
            throw new IllegalArgumentException("Classificação indicativa deve estar entre 0 e 18.");
        this.ageRating = ageRating;
    }

    public void setReleaseYear(int releaseYear) {
        int current = Year.now().getValue();
        if (releaseYear < 1970 || releaseYear > current + 1)
            throw new IllegalArgumentException("Ano de lançamento inválido.");
        this.releaseYear = releaseYear;
    }

    public void setPlatform(Platform platform) {
        this.platform = Objects.requireNonNull(platform, "Plataforma não pode ser nula.");
    }

    @Override
    public String toString() {
        return "Game{" +
                "title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", price=" + price +
                ", ageRating=" + ageRating +
                ", releaseYear=" + releaseYear +
                ", platform=" + platform +
                '}';
    }

    // 7) Pequeno teste local
    public static void main(String[] args) {
        // a) Padrão
        Game g1 = new Game();
        System.out.println(g1);

        // b) Básico
        Game g2 = new Game("Celeste", 59.90);
        g2.setGenre("Plataforma");
        g2.setAgeRating(10);
        g2.setReleaseYear(2018);
        g2.setPlatform(Platform.NINTENDO);
        System.out.println(g2);

        // c) Completo
        Game g3 = new Game("Forza Horizon 5", "Corrida", 299.99,
                12, 2021, Platform.XBOX);
        System.out.println(g3);

        // d) Teste dos setters (válidos e inválidos)
        g1.setPrice(150.0); // válido
        System.out.println("Novo preço g1: " + g1.getPrice());

        try {
            g1.setPrice(-10.0); // inválido: dispara exceção
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao definir preço: " + e.getMessage());
        }

        try {
            g2.setAgeRating(25); // inválido
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na classificação: " + e.getMessage());
        }

        try {
            g3.setReleaseYear(1960); // inválido
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no ano: " + e.getMessage());
        }
    }
}
