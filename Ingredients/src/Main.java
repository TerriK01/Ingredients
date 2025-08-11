import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Scanner scanner= new Scanner(System.in);
        System.out.println("ENTER INGREDIENTS: ");
        String ingredients = scanner.next();
        System.out.println("ENTER TIME TO MAKE(IN MIN): ");
        int time = scanner.nextInt();
        System.out.println("Enter difficulty level: ");
        int difficultyLevel = scanner.nextInt();

        System.out.println();

        ProcessesRecipes Recipes = new ProcessesRecipes(ingredients,time,difficultyLevel);
        Recipes.PrintRecipes();

        scanner.close();

        }
    }
