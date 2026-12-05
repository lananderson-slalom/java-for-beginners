package records;

// not called parameters here, called components of the record
public record CarRecord(int year, String make, String model) {
    // accessor methods are not get: eg year() instead of getYear()
}
