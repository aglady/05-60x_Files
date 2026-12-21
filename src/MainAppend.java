void main(String[] args) {
    System.out.println("*** Дозапись в файл ***");
    Path logFile = Path.of("log.txt");
    try {
        Files.writeString(logFile, "Первая запись");
        System.out.println("Содержимое:\n" +
                Files.readString(logFile));
    }catch(IOException e){
        System.out.println("Ошибка: " + e.getMessage());
    }

    try {
        Files.writeString(
                logFile,
                "\nВторая запись",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
        System.out.println("Содержимое:\n" +
                Files.readString(logFile));
    }catch(IOException e){
        System.out.println("Ошибка: " + e.getMessage());
    }

    try {
        Files.writeString(
                logFile,
                "\nТретья запись",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
        System.out.println("Содержимое:\n" +
                Files.readString(logFile));
    }catch(IOException e){
        System.out.println("Ошибка: " + e.getMessage());
    }

    System.out.println("*** Специфические исключения ***");
    try{
        Files.readString(Path.of("nonexistent.txt"));
    } catch (NoSuchFileException e){
        System.out.println("Поймали NoSuchFileException: "
        + e.getMessage());
    } catch (IOException e){
        System.out.println("Поймали IOException: "
                + e.getMessage());
    }
    Path readOnly = Path.of("readonly.txt");
    try {
        Files.writeString(readOnly, "Текст");
        readOnly.toFile().setReadOnly();
        Files.writeString(readOnly, "\nНовый текст");
    } catch (AccessDeniedException e){
        System.out.println("Поймали AccessDeniedException: "
                + e.getMessage());
    } catch (IOException e){
        System.out.println("Поймали IOException: "
                + e.getMessage());
    }
}