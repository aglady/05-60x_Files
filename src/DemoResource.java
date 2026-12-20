public class DemoResource implements AutoCloseable{

    private final String name;

    public DemoResource(String name){
        this.name = name;
        System.out.println("Открыт " + name);
    }

    public void work(){
        System.out.println("Работа " + name);
    }

    @Override
    public void close() {
        System.out.println("Закрыт " + name);
    }
}