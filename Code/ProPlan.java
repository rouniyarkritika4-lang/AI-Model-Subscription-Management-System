/**
 * The ProPlan class is a subclass of AIModel.
 * It represents a subscription plan designed for team collaboration.
 * 
 * In this class team member can be added and remove where limited number of 
 * avilable slots are there.
 * 
 * This class demostrates inheritance, polymorphism, and use of ArrayList.
 * 
 * @author(Kritika Rouniyar)
 */

import java.util.ArrayList;

public class ProPlan extends AIModel {
    private int availableSlots;
    private ArrayList<String> teamMembers;

    public ProPlan(String modelName, double price, int parameterCount, int contextWindow, int availableSlots) {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
        this.teamMembers = new ArrayList<>();
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public ArrayList<String> getTeamMembers() {
        return teamMembers;
    }

    // addTeamMember: check slots > 0, add member, decrement slots
    public String addTeamMember(String memberName) {
        if (availableSlots <= 0) {
            return "Error: No available slots. Cannot add more team members.";
        }
        teamMembers.add(memberName);
        --availableSlots;
        return "Team member \"" + memberName + "\" added. Slots remaining: " + availableSlots;
    }

    // removeTeamMember: remove member, increment slots
    public String removeTeamMember(String memberName) {
        if (teamMembers.remove(memberName)) {
            ++availableSlots;
            return "Team member \"" + memberName + "\" removed. Slots available: " + availableSlots;
        } else {
            return "Error: Team member \"" + memberName + "\" not found.";
        }
    }

    // enterPrompt: unlimited prompts; only validate tokens <= contextWindow
    @Override
    public String enterPrompt(String promptText, int responseLength) { 
        int tokens = calculateTokens(promptText, responseLength);
        if (tokens > getContextWindow()) {
            return "Error: Token count (" + tokens + ") exceeds context window ("
                    + getContextWindow() + " tokens). Please shorten your prompt or response length.";
        }
        return "Prompt executed successfully!\n"
                + "Prompt: \"" + promptText + "\"\n"
                + "Tokens used: " + tokens + "\n"
                + "(Pro Plan - Unlimited prompts)";
    }

    @Override
    public String display() {
        String members = teamMembers.isEmpty() ? "None" : String.join(", ", teamMembers);
        return "---- Pro Plan ----\n"
                + "Model Name     : " + modelName + "\n"
                + "Price          : NPR " + price + " per 1 Lakh tokens\n"
                + "Parameters     : " + parameterCount + " billion\n"
                + "Context Window : " + contextWindow + " tokens\n"
                + "Slots Left     : " + availableSlots + "\n"
                + "Team Members   : " + members;
    }
}
