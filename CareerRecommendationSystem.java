import java.util.*;

public class CareerRecommendationSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println(" AI BASED CAREER RECOMMENDATION SYSTEM");
        System.out.println("========================================");

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.println("\nPlease, rate your skills from 1 to 5.");
        System.out.println("1 = Very Low | 5 = Excellent\n");

        User user = new User(name);

        user.setProgramming(readRating(input,
                "Programming skills"));

        user.setMathematics(readRating(input,
                "Mathematics skills"));

        user.setProblemSolving(readRating(input,
                "Problem-solving skills"));

        user.setAIInterest(readRating(input,
                "Interest in Artificial Intelligence"));

        user.setCyberInterest(readRating(input,
                "Interest in Cybersecurity"));

        user.setDataInterest(readRating(input,
                "Interest in Data Science"));

        user.setWebInterest(readRating(input,
                "Interest in Web Development"));

        RecommendationEngine engine = new RecommendationEngine();

        engine.recommend(user);

        input.close();
    }

    public static int readRating(Scanner input, String question) {

        while (true) {

            try {

                System.out.print(question + " (1-5): ");

                int rating = Integer.parseInt(input.nextLine());

                if (rating >= 1 && rating <= 5) {
                    return rating;
                }

                System.out.println("Please enter a number between 1 and 5.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number.");

            }
        }
    }
}

// user 

class User {

    private String name;

    private int programming;
    private int mathematics;
    private int problemSolving;

    private int aiInterest;
    private int cyberInterest;
    private int dataInterest;
    private int webInterest;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setProgramming(int programming) {
        this.programming = programming;
    }

    public void setMathematics(int mathematics) {
        this.mathematics = mathematics;
    }

    public void setProblemSolving(int problemSolving) {
        this.problemSolving = problemSolving;
    }

    public void setAIInterest(int aiInterest) {
        this.aiInterest = aiInterest;
    }

    public void setCyberInterest(int cyberInterest) {
        this.cyberInterest = cyberInterest;
    }

    public void setDataInterest(int dataInterest) {
        this.dataInterest = dataInterest;
    }

    public void setWebInterest(int webInterest) {
        this.webInterest = webInterest;
    }

    public int getProgramming() {
        return programming;
    }

    public int getMathematics() {
        return mathematics;
    }

    public int getProblemSolving() {
        return problemSolving;
    }

    public int getAIInterest() {
        return aiInterest;
    }

    public int getCyberInterest() {
        return cyberInterest;
    }

    public int getDataInterest() {
        return dataInterest;
    }

    public int getWebInterest() {
        return webInterest;
    }
}

// carreer

abstract class Career {

    protected String name;

    public Career(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateScore(User user);

    public abstract String getDescription();
}

// ai 

class AICareer extends Career {

    public AICareer() {
        super("AI / Machine Learning Engineer");
    }

    public double calculateScore(User user) {

        return (user.getProgramming() * 3
                + user.getMathematics() * 3
                + user.getProblemSolving() * 2
                + user.getAIInterest() * 3
                + user.getDataInterest() * 2) / 13.0 * 20;
    }

    public String getDescription() {
        return "Suitable for people interested in AI and machine learning.";
    }
}

// cyber 

class CyberCareer extends Career {

    public CyberCareer() {
        super("Cybersecurity Specialist");
    }

    public double calculateScore(User user) {

        return (user.getProgramming() * 2
                + user.getMathematics()
                + user.getProblemSolving() * 3
                + user.getCyberInterest() * 3) / 9.0 * 20;
    }

    public String getDescription() {
        return "Suitable for people interested in security and problem-solving.";
    }
}

// software  

class SoftwareCareer extends Career {

    public SoftwareCareer() {
        super("Software Developer");
    }

    public double calculateScore(User user) {

        return (user.getProgramming() * 3
                + user.getProblemSolving() * 2
                + user.getWebInterest()) / 6.0 * 20;
    }

    public String getDescription() {
        return "Suitable for people who enjoy programming and building software.";
    }
}

// data science 

class DataCareer extends Career {

    public DataCareer() {
        super("Data Scientist");
    }

    public double calculateScore(User user) {

        return (user.getProgramming() * 2
                + user.getMathematics() * 3
                + user.getProblemSolving() * 2
                + user.getDataInterest() * 3
                + user.getAIInterest()) / 11.0 * 20;
    }

    public String getDescription() {
        return "Suitable for people interested in mathematics and data analysis.";
    }
}

// web 

class WebCareer extends Career {

    public WebCareer() {
        super("Web Developer");
    }

    public double calculateScore(User user) {

        return (user.getProgramming() * 2
                + user.getProblemSolving()
                + user.getWebInterest() * 3) / 6.0 * 20;
    }

    public String getDescription() {
        return "Suitable for people interested in web technologies.";
    }
}

//recommend. 

class RecommendationEngine {

    private ArrayList<Career> careers;

    public RecommendationEngine() {

        careers = new ArrayList<>();

        careers.add(new AICareer());
        careers.add(new CyberCareer());
        careers.add(new SoftwareCareer());
        careers.add(new DataCareer());
        careers.add(new WebCareer());
    }

    public List<Career> getTop(User user, int n) {
        List<Career> sorted = new ArrayList<>(careers);
        sorted.sort((a, b) -> Double.compare(b.calculateScore(user), a.calculateScore(user)));
        return sorted.subList(0, Math.min(n, sorted.size()));
    }

    public void recommend(User user) {

        careers.sort((c1, c2) ->
                Double.compare(
                        c2.calculateScore(user),
                        c1.calculateScore(user)
                ));

        System.out.println("\n========================================");
        System.out.println("         YOUR CAREER RESULTS");
        System.out.println("========================================");

        System.out.println("Hello, " + user.getName() + "!\n");

        for (int i = 0; i < 3; i++) {

            Career career = careers.get(i);

            System.out.printf("%d. %s - %.2f%%\n",
                    i + 1,
                    career.getName(),
                    career.calculateScore(user));

            System.out.println("   " + career.getDescription());
            System.out.println();
        }

        System.out.println("THANK YOU FOR USING OUR SYSTEM !");
        System.out.println("Dou you want to try again?");
    }
}