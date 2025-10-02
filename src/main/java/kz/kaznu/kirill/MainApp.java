package kz.kaznu.kirill;

public class MainApp {
    public static void main(String[] args) {
        Box box = new Box(4, 4, 2, "white", "Ничего", false);
        box.OpenBox();
        box.putItem("Laniakea");
        box.info();
        box.removeItem();
        box.CloseBox();
        box.info();
        box.changeColor("red");
        box.info();
    }
}
