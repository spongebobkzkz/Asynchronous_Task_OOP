import java.util.ArrayList;
import java.time.Year;

// Task 2.3
class AllInOne {
    static void main(String[] args) {
        int currentYear = Year.now().getValue();
        ArrayList<ContentItem> list = new ArrayList<>();

        list.add(new VideoLecture("Java OOP", 2025, 60, "HD"));
        list.add(new VideoLecture("Spring Boot", 2023, 45, "4K"));
        list.add(new PodcastEpisode("Tech Talk", 2024, 30, "Alice"));
        list.add(new PodcastEpisode("Code Chat", 2010, 50, "Bob"));

        for (ContentItem item : list) {
            System.out.println(item);
            System.out.println("License Cost: " + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable d) {
                d.download();
                System.out.println("Max Downloads/Day: " + d.getMaxDownloadsPerDay());
            }

            System.out.println("------------------------------------------------");
        }
    }
}

// Task 1.1
abstract class ContentItem {
    private static int idGen = 1;
    private final int id;
    private String title;
    private int year;
    private int durationMinutes;

    public ContentItem(String title, int year, int durationMinutes) {
        this.id = idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty!");
        }
        this.title = title;
    }

    public void setYear(int year) {
        int now = Year.now().getValue();
        if (year < 1990 || year > now) {
            throw new IllegalArgumentException("Year must be between 1990 and " + now);
        }
        this.year = year;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be > 0");
        }
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    public int getAge(int currentYear) {
        return currentYear - year;
    }

    public abstract double getLicenseCost(int currentYear);

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " (" + year + ")";
    }
}

// Task 1.2 + Task 2.2
class VideoLecture extends ContentItem implements Downloadable {
    private final String quality;

    public VideoLecture(String title, int year, int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        this.quality = quality;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        double baseCost = 0.05 * getDurationMinutes();
        return (age <= 2) ? baseCost + 5 : baseCost + 2;
    }

    @Override
    public void download() {
        System.out.println("Downloading video in " + quality + " quality...");
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() + " [Video: " + quality + "]";
    }
}

// Task 1.3 + Task 2.2
class PodcastEpisode extends ContentItem implements Downloadable {
    private final String hostName;

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        this.hostName = hostName;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        double baseCost = 0.03 * getDurationMinutes();
        return (age <= 2) ? baseCost + 3 : baseCost + 1;
    }

    @Override
    public void download() {
        System.out.println("Downloading podcast hosted by " + hostName + "...");
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 10;
    }

    @Override
    public String toString() {
        return super.toString() + " [Podcast: " + hostName + "]";
    }
}

// Task 2.1
interface Downloadable {
    void download();
    int getMaxDownloadsPerDay();
}
