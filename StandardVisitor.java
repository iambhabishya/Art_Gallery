/**
 * StandardVisitor
 * 
 * Subclass of ArtGalleryVisitor for standard ticket holders.
 * Includes additional attributes and methods specific to standard visitors
 * such as discount upgrade eligibility and visit-based benefits.
 * 
 * @author Bhabishya Koirala
 */
public class StandardVisitor extends ArtGalleryVisitor {
    private boolean isEligibleForDiscountUpgrade;
    private final int visitLimit;
    private float discountPercent;

    /**
     * Constructor creates new StandardVisitor objects with specified parameters
     * Initializes standard visitor-specific attributes with default values
     * 
     * @param visitorId unique identification number for the visitor
     * @param fullName complete name of the visitor
     * @param gender gender of the visitor
     * @param contactNumber contact information of the visitor
     * @param registrationDate date when the visitor registered with the gallery
     * @param ticketCost amount paid for the ticket
     * @param ticketType type of ticket purchased by visitor (Standard/Elite)
     */
    public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber,
                           String registrationDate, double ticketCost, String ticketType) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.visitLimit = 5;
        this.discountPercent = 0.10f;
        this.isEligibleForDiscountUpgrade = false;
    }

    /**
     * Accessor method to check discount upgrade eligibility
     * @return true if visitor is eligible for discount upgrade, false otherwise
     */
    public boolean isEligibleForDiscountUpgrade() { return isEligibleForDiscountUpgrade; }
    
    /**
     * Accessor method to retrieve the visit limit for upgrade eligibility
     * @return the minimum number of visits required for discount upgrade
     */
    public int getVisitLimit() { return visitLimit; }
    
    /**
     * Accessor method to retrieve the current discount percentage
     * @return the discount percentage applied to purchases
     */
    public float getDiscountPercent() { return discountPercent; }

    /**
     * Checks if the visitor is eligible for a discount upgrade based on visit count
     * If visit count meets or exceeds the limit, upgrades discount percentage to 15%
     * @return true if eligible for upgrade, false otherwise
     */
    public boolean checkDiscountUpgrade() {
        if (this.visitCount >= this.visitLimit) {
            this.isEligibleForDiscountUpgrade = true;
            this.discountPercent = 0.15f;
        }
        return this.isEligibleForDiscountUpgrade;
    }

    /**
     * Processes the purchase of an artwork by the standard visitor
     * Validates visitor activity and prevents duplicate purchases
     * @param artworkName the name of the artwork to purchase
     * @param artworkPrice the price of the artwork
     * @return string message indicating the result of the purchase operation
     */
    @Override
    public String buyProduct(String artworkName, double artworkPrice) {
        if (!this.isActive) {
            return "Visitor not active. Please log visit before buying.";
        }
        if (this.isBought && this.artworkName != null && this.artworkName.equals(artworkName)) {
            return "You have already purchased this artwork.";
        }
        this.artworkName = artworkName;
        this.artworkPrice = artworkPrice;
        this.isBought = true;
        this.buyCount++;
        calculateDiscount();
        return "Purchase successful.";
    }

    /**
     * Calculates the discount amount for the purchased artwork
     * Applies standard discount percentage (10% or 15% if upgraded)
     * @return the discount amount applied to the purchase
     */
    @Override
    public double calculateDiscount() {
        if (!this.isBought) {
            this.discountAmount = 0.0;
            this.finalPrice = 0.0;
            return 0.0;
        }
        checkDiscountUpgrade();
        this.discountAmount = this.artworkPrice * this.discountPercent;
        this.finalPrice = this.artworkPrice - this.discountAmount;
        return this.discountAmount;
    }

    /**
     * Calculates reward points based on the final price of the purchased artwork
     * Standard visitors earn 5 points per rupee of final price
     * @return the updated reward points after calculation
     */
    @Override
    public double calculateRewardPoint() {
        if (!this.isBought) {
            return this.rewardPoints;
        }
        calculateDiscount();
        this.rewardPoints += this.finalPrice * 5.0;
        return this.rewardPoints;
    }

    /**
     * Generates and displays a bill for the purchased artwork
     * Shows visitor details, artwork information, and financial calculations
     * No parameters
     * No return value - outputs bill to console
     */
    @Override
    public void generateBill() {
        if (!this.isBought) {
            System.out.println("No purchase to generate bill.");
            return;
        }
        System.out.println("----- Bill -----");
        System.out.println("Visitor ID: " + this.visitorId);
        System.out.println("Visitor Name: " + this.fullName);
        System.out.println("Artwork Name: " + this.artworkName);
        System.out.printf("Artwork Price: %.2f\n", this.artworkPrice);
        System.out.printf("Discount Amount: %.2f\n", this.discountAmount);
        System.out.printf("Final Price: %.2f\n", this.finalPrice);
        System.out.println("----------------");
    }

    /**
     * Terminates the visitor account by resetting all attributes
     * Private method called when cancellation limit is reached
     * No parameters
     * No return value - resets visitor state to default
     */
    private void terminateVisitor() {
        this.isActive = false;
        this.isEligibleForDiscountUpgrade = false;
        this.visitCount = 0;
        this.cancelCount = 0;
        this.rewardPoints = 0.0;
        this.isBought = false;
        this.buyCount = 0;
        this.artworkName = null;
        this.artworkPrice = 0.0;
        this.discountAmount = 0.0;
        this.finalPrice = 0.0;
        this.refundableAmount = 0.0;
    }

    /**
     * Processes the cancellation of a purchased artwork for standard visitors
     * Applies 10% cancellation fee and adjusts reward points accordingly
     * @param artworkName the name of the artwork to cancel
     * @param cancellationReason the reason for cancellation
     * @return string message indicating the result of the cancellation operation
     */
    @Override
    public String cancelProduct(String artworkName, String cancellationReason) {
        if (this.cancelCount >= this.cancelLimit) {
            terminateVisitor();
            return "Cancel limit reached. Visitor account terminated.";
        }
        if (this.buyCount <= 0 || !this.isBought) {
            return "No product to cancel.";
        }
        if (this.artworkName == null || !this.artworkName.equals(artworkName)) {
            return "Artwork name does not match purchased one.";
        }
        this.refundableAmount = this.artworkPrice - (this.artworkPrice * 0.10);
        this.rewardPoints -= this.finalPrice * 5.0;
        if (this.rewardPoints < 0) this.rewardPoints = 0;
        this.artworkName = null;
        this.artworkPrice = 0.0;
        this.isBought = false;
        this.cancelCount++;
        this.buyCount--;
        this.cancellationReason = cancellationReason;
        return String.format("Cancellation successful. Refund: %.2f", this.refundableAmount);
    }

    /**
     * Generates a formatted string containing all standard visitor details
     * Includes both inherited attributes and standard visitor-specific fields
     * @return a multi-line string with complete visitor information
     */
    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.display());
        sb.append(String.format("Standard Visitor - Eligible For Discount Upgrade: %s\n", isEligibleForDiscountUpgrade ? "Yes" : "No"));
        sb.append(String.format("Visit Limit: %d\n", visitLimit));
        sb.append(String.format("Discount Percent: %.2f\n", discountPercent));
        return sb.toString();
    }
}