package glenmode.lcude.practices;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;


public class DateTimeExample {
    public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now();
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDate dob = LocalDate.of(2004, 7, 31);
        Period age = Period.between(dob, date);

        System.out.println(age);
        System.out.println(age.getYears());
        System.out.println(now);
        System.out.println(date);
        System.out.println(time);
    }
}
