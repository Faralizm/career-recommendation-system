# AI Based Career Recommendation System

A Java project that recommends IT careers.
The user rates 7 skills and interests from 1 to 5.
The program shows the 3 best careers with a percent score.

## Careers

- AI / Machine Learning Engineer
- Cybersecurity Specialist
- Software Developer
- Data Scientist
- Web Developer

## Java concepts used

- Abstract class (`Career`) and inheritance (5 career classes)
- Polymorphism (`calculateScore` works differently in each class)
- Encapsulation (`User` has private fields with getters and setters)
- Input check with `try-catch`
- Lambda sort in `getTop`
- `HttpServer` for the website

## Files

| File | Description |
|---|---|
| `CareerRecommendationSystem.java` | Main class, all other classes, console version |
| `WebServer.java` | Java server for the website |
| `index.html` | Website page (HTML, CSS, JavaScript) |

## How to run

You need JDK 21 or newer.

Console version:

    javac *.java
    java CareerRecommendationSystem

Website version:

    javac *.java
    java WebServer

Then open localhost in your browser.

## How the score works

Each career gives a weight to each skill. For AI:

    (programming*3 + mathematics*3 + problemSolving*2 + aiInterest*3 + dataInterest*2) / 13.0 * 20

All ratings 5 give 100%. All ratings 1 give 20%.

## Author

[Name Surname]