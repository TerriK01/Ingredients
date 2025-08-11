public abstract class Recipe implements iRecipes {
    String ingredients;
    int time;
    int difficultyLevel;

     public Recipe(String ingredients,int time, int difficultyLevel){
        this.ingredients = ingredients;
        this.time = time;
        this.difficultyLevel = difficultyLevel;
    }

     @Override
    public String getIngredients(){
        return ingredients;
    }
    @Override
    public int getTime(){
        return time;
    }

    @Override
    public int getDifficultyLevel(){
        return difficultyLevel;
    }

}
