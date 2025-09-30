package kz.kaznu.kirill;

public class Box {
    private final int lenght;
    private final int width;
    private final int height;
    private String color;
    private String thing;
    private boolean open;

    public Box(int lenght, int width, int height, String color, String thing, boolean open) {
        this.lenght = 4;
        this.width = 4;
        this.height = 2;
        this.color = "white";
        this.thing = null;
        this.open = false;
    }
    public boolean OpenBox() {
        System.out.println("Коробка открыта");
        this.open = true;
        return true;
    }
    public boolean CloseBox() {
        System.out.println("Коробка закрыта");
        this.open = false;
        return false;
        //public void changeColor (String color){
          // this.color = newColor;
            //System.out.println("Коробка перекрашена в: " + newColor);
    }
    public void putItem(String newItem) {
        if (!open) {
            System.out.println("Нельзя положить предмет — коробка закрыта!");
            return;
        }
        if (thing != null) {
            System.out.println("В коробке уже лежит предмет: " + thing);
            return;
        }
        thing = newItem;
        System.out.println("В коробку положен предмет: " + newItem);
    }

    public void removeItem() {
        if (!open) {
            System.out.println("Нельзя вынуть предмет — коробка закрыта!");
            return;
        }
        if (thing == null) {
            System.out.println("Коробка пуста.");
            return;
        }
        System.out.println("Из коробки вынут предмет: " + thing);
        thing = null;
    }
    public void info() {
        System.out.println("Данная коробка цвета: " + color + ", в ней хранится: " + thing + " , она открыта?: " + open);
        System.out.println();
    }
}

