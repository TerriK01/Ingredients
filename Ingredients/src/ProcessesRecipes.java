public class ProcessesRecipes extends Recipe implements iRecipes {
    public ProcessesRecipes (String ingredients, int time, int difficultyLevel){
        super(ingredients, time, difficultyLevel);
    }
   public void PrintRecipes(){
        System.out.println("***********************");
        System.out.println("INGREDIENTS: " + getIngredients());
        System.out.println("TIME TO MAKE: " + getTime());
        System.out.println("DIFFICULTY LEVEL: " + getDifficultyLevel());
   }
}
