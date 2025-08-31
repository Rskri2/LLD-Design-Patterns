package Pattern.Momento;

import java.util.Stack;

public class ConfigurationCareTaker {
    Stack<ConfigurationMomento> history = new Stack<>();
    public void addMomento(ConfigurationMomento momento){
        history.push(momento);
    }
    public ConfigurationMomento undo(){
        if(history.empty())return null;
        ConfigurationMomento momento = history.peek();
        history.pop();
        return momento;
    }
}
