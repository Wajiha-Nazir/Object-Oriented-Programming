// This interface defines a tax-related contract for any product type that needs tax calculation.
public interface Taxable {
    // This method forces implementing classes to provide their own tax calculation logic.
    double calculateTax();
}
