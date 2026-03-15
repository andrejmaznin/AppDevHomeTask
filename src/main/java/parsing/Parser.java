package parsing;

import logic.Dancer;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class Parser {
    
    public List<Dancer> parse(InputStream inputStream) {
        Yaml yaml = new Yaml();
        Map<String, Object> data = yaml.load(inputStream);
        
        if (data == null || !data.containsKey("dancers")) {
            return Collections.emptyList();
        }

        Object dancersObj = data.get("dancers");
        if (!(dancersObj instanceof List)) {
            return Collections.emptyList();
        }

        List<?> list = (List<?>) dancersObj;
        List<Dancer> dancers = new ArrayList<>();
        
        for (Object item : list) {
            if (item instanceof Map) {
                Map<?, ?> map = (Map<?, ?>) item;
                Object nameObj = map.get("name");
                Object styleObj = map.get("style");
                
                String name = nameObj != null ? nameObj.toString() : null;
                String style = styleObj != null ? styleObj.toString() : null;
                
                dancers.add(new Dancer(name, style));
            }
        }
        
        return dancers;
    }

    public List<Dancer> parseFile(String filePath) throws IOException {
        try (InputStream inputStream = new FileInputStream(filePath)) {
            return parse(inputStream);
        }
    }

    public List<Dancer> parseFromClasspath(String resourcePath) {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                return Collections.emptyList();
            }
            return parse(inputStream);
        } catch (IOException e) {
            return Collections.emptyList();
        }
    }
}
