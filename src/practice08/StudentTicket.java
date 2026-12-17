package practice08;

import java.util.Locale;

public class StudentTicket extends Ticket {
    private String studentCardNumber;

    public StudentTicket(String eventName, double basePrice, String studentCardNumber) {
        super(eventName, basePrice);
        this.studentCardNumber = studentCardNumber;
    }

    @Override
    public double getFinalPrice() {
        return super.getFinalPrice() * 0.5;
    }

    public String getStudentCardNumber() {
        return studentCardNumber;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "StudentTicket{%s, card='%s', finalPrice=%.2f}",
                super.toString(), studentCardNumber, getFinalPrice());
    }
}
