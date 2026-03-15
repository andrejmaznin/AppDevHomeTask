package logic;

public class Dancer {
    private String name;
    private String style;

    public Dancer() {}

    public Dancer(String name, String style) {
        this.name = name;
        this.style = style;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public boolean validate() {
        return name != null && !name.trim().isEmpty() &&
               style != null && !style.trim().isEmpty();
    }

    @Override
    public String toString() {
        return "Dancer{Имя:'" + name + "', Стиль:'" + style + "'}";
    }
}
