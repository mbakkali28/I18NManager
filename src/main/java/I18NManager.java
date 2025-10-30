import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class I18NManager {

    private static I18NManager instance;

    public static I18NManager getInstance() {
        if (instance == null) {
            instance = new I18NManager();
        }
        return instance;
    }

    public String getText(String lenguage, String key) {

        try {
            ResourceBundle rb = ResourceBundle.getBundle(lenguage);
            return rb.getString(key);
        } catch (MissingResourceException f) {
            throw f;
        }
    }

    public void clear() {
        instance = null;
    }
}