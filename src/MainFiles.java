void main() {
    System.out.println("**** Работа с путями ****");
    Path p1 = Path.of("matrix.txt");
    System.out.println("Исходный: " + p1);
    System.out.println("Абсолютный: " + p1.toAbsolutePath());
    System.out.println("Родитель: " + p1.getParent());

    Path p2 = Path.of("data", "files.txt");
    System.out.println("Исходный: " + p2);
    System.out.println("Абсолютный: " + p2.toAbsolutePath());
    System.out.println("Родитель: " + p2.getParent());
    System.out.println("Название: " + p2.getFileName());

    Path p3 = Path.of("/home/user/documents/report.txt");
    //Path p3 = Path.of("C:\\home\\user\\documents\\report.txt");
    System.out.println("Исходный: " + p3);
    System.out.println("Абсолютный: " + p3.toAbsolutePath());
    System.out.println("Родитель: " + p3.getParent());
    System.out.println("Название: " + p3.getFileName());

    System.out.println("**** Запись в файл ****");
    try {
        Files.writeString(Path.of("hello.txt"),
                "Привет, Мир!\nВторая строка\nТретья строка");
        System.out.println("Файл записан");
    }catch(IOException e){
        System.out.println("Ошибка: " + e.getMessage());
    }
    System.out.println("*** Чтение файла целиком ***");
    try{
        String content = Files.readString(Path.of("hello.txt"));
        System.out.println(content);
    }catch (IOException e){
        System.out.println("Ошибка: " + e.getMessage());
    }
    System.out.println("*** Построчное чтение файла ***");
    try(BufferedReader reader =
                Files.newBufferedReader(Path.of("hello.txt"))){
        String line;
        int lineNumber = 0;
        while ((line = reader.readLine()) != null){
            lineNumber++;
            System.out.println(lineNumber + ": " + line);
        }
    }catch (IOException e){
        System.out.println("Ошибка: " + e.getMessage());
    }
}