void main() {
    int number = 12345;
    Path textPath = Path.of("data_text.txt");
    Path binPath = Path.of("data_bin.bin");

    try{
        Files.writeString(textPath,
                String.valueOf(number));
        System.out.println("Размер текстового файла: "
        + Files.size(textPath));
    } catch (IOException e){
        System.out.println("Ошибка текстового файла: "
                + e.getMessage());
    }

    try (DataOutputStream out = new DataOutputStream(
            Files.newOutputStream(binPath)
    )) {
        out.writeInt(number);
        System.out.println("Размер бинарного файла: "
                + Files.size(binPath));
    } catch (IOException e){
        System.out.println("Ошибка бинарного файла: "
                + e.getMessage());
    }

    System.out.println("Чтение из бинарного файла");
    try (DataInputStream in = new DataInputStream(
            Files.newInputStream(binPath)
    )){
        int readNumber = in.readInt();
        System.out.println("Прочитано: " + readNumber);
    }catch (IOException e){
        System.out.println("Ошибка чтения бинарного файла: "
                + e.getMessage());
    }
    System.out.println("Чтение из бинарного файла в виде текста");
    try{
        String binContent = Files.readString(binPath);
        System.out.println("Прочитано: " + binContent);
    }catch (IOException e){
        System.out.println("Ошибка чтения бинарного файла: "
                + e.getMessage());
    }
}