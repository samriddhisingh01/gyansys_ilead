import java.time.LocalDateTime;
import java.util.*;

// ✅  Reusable design: Abstract base class for all library items
abstract class LibraryItem {
    protected int id;
    protected String title;
    protected String author;
    protected boolean available = true;

    public LibraryItem(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    // ✅ Common operations: Borrow / Return / Availability check
    public void borrow(int userId, String duration) throws Exception {
        if (!available) {
            // ✅ Error handling: prevents double borrowing
            throw new Exception("Item " + id + " is already borrowed.");
        }
        available = false;
        int hours = parseDuration(duration);
        System.out.println("👤 User " + userId + " borrowed item " + id + " for " + hours + " hours.");
    }

    public void returnItem() {
        if (available) {
            // ✅ Error handling: prevents returning an already available item
            System.out.println("⚠️ Item " + id + " was not borrowed.");
        } else {
            available = true;
            System.out.println("✅ Item " + id + " returned successfully.");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    // ✅ Strong data management: parsing durations safely
    protected int parseDuration(String duration) {
        try {
            if (duration.toLowerCase().contains("hour")) {
                return Integer.parseInt(duration.split(" ")[0]);
            } else if (duration.toLowerCase().contains("day")) {
                return Integer.parseInt(duration.split(" ")[0]) * 24;
            }
        } catch (Exception e) {
            System.out.println("⚠️ Failed to parse duration, defaulting to 0.");
        }
        return 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[id=" + id + ", title=" + title + ", author=" + author + ", available=" + available + "]";
    }
}

// ✅ Extensibility: Interface for playable items (can be reused for podcasts, videos later)
interface Playable {
    void play();
    void pause();
    boolean isPlaying();
}

// ✅ Specialization: Book with unique property (pageCount)
class Book extends LibraryItem {
    private int pageCount;

    public Book(int id, String title, String author, int pageCount) {
        super(id, title, author);
        this.pageCount = pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }
}

// ✅ Specialization + Extensibility: Audiobook supports playback
class Audiobook extends LibraryItem implements Playable {
    private int durationMinutes;
    private boolean playing = false;

    public Audiobook(int id, String title, String author, int durationMinutes) {
        super(id, title, author);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public void play() {
        playing = true;
        System.out.println("🎧 Playing audiobook '" + title + "' (" + durationMinutes + " minutes).");
    }

    @Override
    public void pause() {
        playing = false;
        System.out.println("⏸️ Paused audiobook '" + title + "'.");
    }

    @Override
    public boolean isPlaying() {
        return playing;
    }
}

// ✅ Specialization: E-Magazine with unique behavior
class EMagazine extends LibraryItem {
    private int issueNumber;

    public EMagazine(int id, String title, String author, int issueNumber) {
        super(id, title, author);
        this.issueNumber = issueNumber;
    }

    public void archiveIssue() {
        System.out.println("📰 Archived " + title + " (Issue #" + issueNumber + ") at " + LocalDateTime.now());
    }
}

// ✅ Data Handling: Fine stored as object with structured details
class Fine {
    private int userId;
    private int itemId;
    private double amount;
    private String reason;
    private LocalDateTime at;

    public Fine(int userId, int itemId, double amount, String reason) {
        this.userId = userId;
        this.itemId = itemId;
        this.amount = amount;
        this.reason = reason;
        this.at = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Fine[user=" + userId + ", item=" + itemId + ", amount=" + String.format("%.2f", amount) +
                ", at=" + at + ", reason=" + reason + "]";
    }
}

// ✅ Demonstration class
public class LibraNetDemo {
    public static void main(String[] args) {
        System.out.println("=== 📚 LibraNet Demo Run ===\n");

        // ✅ Data setup
        Book book = new Book(1, "Design Patterns", "Gamma et al.", 395);
        Audiobook audiobook = new Audiobook(2, "Clean Code (Audio)", "Robert C. Martin", 600);
        EMagazine emag = new EMagazine(3, "Tech Monthly", "Editorial", 45);

        Map<Integer, List<Fine>> userFines = new HashMap<>();

        try {
            book.borrow(101, "3 days");    // borrow book
            audiobook.borrow(102, "10 hours");  // borrow audiobook
            book.borrow(103, "2 days");   // should fail (error handling)
        } catch (Exception e) {
            System.out.println("⚠️ Expected failure: " + e.getMessage());
        }

        // ✅ Add fine for demo
        userFines.computeIfAbsent(101, k -> new ArrayList<>())
                .add(new Fine(101, 1, 20.0, "Late return (demo)"));

        // ✅ Print fines cleanly
        List<Fine> fines = userFines.get(101);
        if (fines != null) {
            System.out.println("\n💰 Fines for user 101:");
            fines.forEach(System.out::println);
            double total = fines.stream().mapToDouble(f -> Double.parseDouble(f.toString().split("amount=")[1].split(",")[0])).sum();
            System.out.println(">> Total Due: ₹" + total);
        }

        // ✅ Audiobook specialized behavior
        audiobook.play();
        System.out.println("Is playing? " + audiobook.isPlaying());
        audiobook.pause();
        System.out.println("Is playing? " + audiobook.isPlaying());

        // ✅ E-Magazine unique behavior
        emag.archiveIssue();

        // ✅ Current library status
        System.out.println("\n📊 Current Library Status:");
        System.out.println("- All Audiobooks: [" + audiobook + "]");
        System.out.println("- All Books: [" + book + "]");

        System.out.println("\n=== ✅ Demo Complete ===");
    }
}
