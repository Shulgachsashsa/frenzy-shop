package shop.demo.exceptions;

public class FileStorageException extends RuntimeException {

     public FileStorageException(String fileName) {
        super("Не удалось загрузить файл: " + fileName);
    }
    
}
