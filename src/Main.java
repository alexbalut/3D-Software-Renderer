public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world");
        Display display = new Display(800, 600, "Software Rendering");
        while(true){
            display.SwapBuffers();
        }
    }
}