void main() {
    System.out.println("Нормальная работа");
    try(DemoResource a = new DemoResource("A");
        DemoResource b = new DemoResource("B")) {
        System.out.println("тело try");
        a.work();
        b.work();
    }
    System.out.println("после try");

    System.out.println("\nИсключение");
    try(DemoResource a = new DemoResource("A");
        DemoResource b = new DemoResource("B")) {
        System.out.println("тело try");
        throw new RuntimeException("Сбой");
    }catch(RuntimeException e){
        System.out.println("catch: " + e.getMessage());
    }
    System.out.println("после try");
}