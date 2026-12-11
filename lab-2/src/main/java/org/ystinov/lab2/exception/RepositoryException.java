package org.ystinov.lab2.exception;

public class RepositoryException extends RuntimeException { // наследование

    public RepositoryException(String message) {
        super(message);
    } // super(message) вызывает конструктор родительского класса RuntimeException.
    public RepositoryException(String message, Throwable cause) { // Throwable — тип: общий родительский класс для исключений и ошибок Java;
        super(message, cause); // cause - причина
    }
}
