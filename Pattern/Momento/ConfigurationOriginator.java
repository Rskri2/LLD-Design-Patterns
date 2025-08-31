package Pattern.Momento;

public class ConfigurationOriginator {
    int width;
    int height;
    public ConfigurationOriginator(int width, int height){
        this.height = height; this.width = width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    public ConfigurationMomento createConfigurationMomento(){
        return new ConfigurationMomento(width, height);
    }
    public void restoreMomento(ConfigurationMomento momento){
        this.height = momento.height;
        this.width = momento.width;
    }

}
