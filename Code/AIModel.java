/**
*The AIModel class is the parent (superclass) for all subscription plans.
*It stores common properties like modelName, price, parameter count, and 
*context window size.
*
*Both PersonalPlan and ProPlan inherits form this class.
*
*@author(Kritika Rouniyar)
*/


public abstract class AIModel {
    protected String modelName;
    protected double price;
    protected int parameterCount;
    protected int contextWindow;

    public AIModel(String modelName, double price, int parameterCount, int contextWindow) {
        this.modelName = modelName;
        this.price = price;
        this.parameterCount = parameterCount;
        this.contextWindow = contextWindow;
    }

    public String getModelName()   { 
        return modelName; 
    }
    public double getPrice()       { 
        return price; 
    }
    public int getParameterCount() { 
        return parameterCount; 
    }
    public int getContextWindow()  { 
        return contextWindow; 
    }

    // Shared token calculation logic
    public int calculateTokens(String promptText, int responseLength) {
        int promptTokens = (int) Math.ceil(promptText.length() / 4.0);
        return promptTokens + responseLength;
    }

    
    //Displaying method
    public abstract String display();
    public abstract String enterPrompt(String promptText, int responseLength);
}
