/**
 * The PersonalPlan class is a subclass of AIModel.
 * It represents a subscription plan for individual users.
 * 
 * It also allows users to buy additional prompts.
 * 
 * @author(Kritika Rouniyar)
 */

public class PersonalPlan extends AIModel {
    private int promptsRemaining;

    public PersonalPlan(String modelName, double price, int parameterCount, int contextWindow, int promptsRemaining) {
        super(modelName, price, parameterCount, contextWindow);
        this.promptsRemaining = promptsRemaining;
    }

    public int getPromptsRemaining() {
        return promptsRemaining;
    }

    // buyPrompts: validate positive amount
    public String buyPrompts(int amount) {
        if (amount <= 0) {
            return "Error: Amount must be positive and greater than 0.";
        }
        promptsRemaining += amount;
        return "Successfully purchased" +amount+ "prompts. Total Prompts now: " +promptsRemaining;
    }

    // enterPrompt: check promptsRemaining > 0, check tokens <= contextWindow, then decrement
    @Override
    public String enterPrompt(String promptText, int responseLength) {
        if (promptsRemaining <= 0) {
            return "Error: No prompts remaining. Please buy more prompts or upgrade to Pro Plan.";
        }
        int tokens = calculateTokens(promptText, responseLength);
        if (tokens > getContextWindow()) {
            return "Error: Token count (" + tokens + ") exceeds context window ("
                    + getContextWindow() + " tokens). Please shorten your prompt or response length.";
        }
        promptsRemaining--;
        return "Prompt executed successfully!\n"
                + "Prompt: \"" + promptText + "\"\n"
                + "Tokens used: " + tokens + "\n"
                + "Prompts remaining: " + promptsRemaining;
    }

    @Override
    public String display() {
        return "---- Personal Plan ----\n"
                + "Model Name     : " + modelName + "\n"
                + "Price          : NPR " + price + " per 1 Lakh tokens\n"
                + "Parameters     : " + parameterCount + " billion\n"
                + "Context Window : " + contextWindow + " tokens\n"
                + "Prompts Left   : " + promptsRemaining;
    }
}
