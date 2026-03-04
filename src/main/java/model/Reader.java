package model;

import java.util.Objects;

public class Reader {
    private String readerId;
    private String fullName;

    public Reader(String readerId, String fullName) {
        setReaderId(readerId);
        setFullName(fullName);
    }

    public String getReaderId() {
        return readerId;
    }

    public void setReaderId(String readerId) {
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Помилка: Номер читацького квитка не може бути порожнім.");
        }
        this.readerId = readerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().length() < 3) {
            throw new IllegalArgumentException("Помилка: Ім'я читача має містити хоча б 3 символи.");
        }
        this.fullName = fullName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader) o;
        return Objects.equals(readerId, reader.readerId) &&
                Objects.equals(fullName, reader.fullName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(readerId, fullName);
    }

    @Override
    public String toString() {
        return "Читач [Квиток №: " + readerId + ", Ім'я: '" + fullName + "']";
    }
}
