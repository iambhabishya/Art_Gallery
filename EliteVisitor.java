/**
 * EliteVisitor
 * 
 * Subclass of ArtGalleryVisitor for elite ticket holders.
 * Includes additional elite-specific benefits such as personal art advisors,
 * exclusive event access, higher discounts, and enhanced reward points.
 * 
 * @author Bhabishya Koirala
 */
public class EliteVisitor extends ArtGalleryVisitor {
    private boolean assignedPersonalArtAdvisor;
    private boolean exclusiveEventAccess;

    /**
     * Constructor creates new EliteVisitor objects with specified parameters
     * Initializes elite visitor-specific attributes with default values
     * 
     * @param visitorId unique identification number for the visitor
     * @param fullName complete name of the visitor
     * @param gender gender of the visitor
     * @param contactNumber contact information of the visitor
     * @param registrationDate date when the visitor registered with the gallery
     * @param ticketCost amount paid for the ticket
     * @param ticketType type of ticket purchased by visitor (Standard/Elite)
     */
    public EliteVisitor(int visitorId, String fullName, String gender, String contactNumber,
                        String registrationDate, double ticketCost, String ticketType) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
    }

    /**
     * Accessor method to check if personal art advisor is assigned
     * @return true if personal art advisor is assigned, false otherwise
     */
    public boolean isAssignedPersonalArtAdvisor() { return assignedPersonalArtAdvisor; }
    
    /**
     * Accessor method to check if exclusive event access is granted
     * @return true if exclusive event access is available, false otherwise
     */
    public boolean hasExclusiveEventAccess() { return exclusiveEventAccess; }

    /**
     * Assigns a personal art advisor if reward points exceed 5000
     * Elite visitors qualify for personal advisor based on reward points accumulation
     * @return true if advisor is assigned, false otherwise
     */
    public boolean assignPersonalArtAdvisor() {
        if (this.rewardPoints > 5000.0) {
            this.assignedPersonalArtAdvisor = true;
        }
        return this.assignedPersonalArtAdvisor;
    }

    /**
     * Grants exclusive event access if personal art advisor is assigned
     * Exclusive access is directly linked to having a personal advisor
     * @return true if exclusive access is granted, false otherwise
     */
    public boolean exclusiveEventAccess() {
        if (this.assignedPersonalArtAdvisor) {
            this.exclusiveEventAccess = true;
        }
        return this.exclusiveEventAccess;
    }

    /**
     * Processes the purchase of an artwork by the elite visitor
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
     * Elite visitors receive 40% discount on all purchases
     * @return the discount amount applied to the purchase
     */
    @Override
    public double calculateDiscount() {
        if (!this.isBought) {
            this.discountAmount = 0.0;
            this.finalPrice = 0.0;
            return 0.0;
        }
        this.discountAmount = this.artworkPrice * 0.40;
        this.finalPrice = this.artworkPrice - this.discountAmount;
        return this.discountAmount;
    }

    /**
     * Calculates reward points based on the final price of the purchased artwork
     * Elite visitors earn 10 points per rupee of final price
     * @return the updated reward points after calculation
     */
    @Override
    public double calculateRewardPoint() {
        if (!this.isBought) {
            return this.rewardPoints;
        }
        calculateDiscount();
        this.rewardPoints += this.finalPrice * 10.0;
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
     * Terminates the elite visitor account by resetting all attributes
     * Private method called when cancellation limit is reached
     * No parameters
     * No return value - resets visitor state to default
     */
    private void terminateVisitor() {
        this.isActive = false;
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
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
     * Processes the cancellation of a purchased artwork for elite visitors
     * Applies 5% cancellation fee and adjusts reward points accordingly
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
        this.refundableAmount = this.artworkPrice - (this.artworkPrice * 0.05);
        this.rewardPoints -= this.finalPrice * 10.0;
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
     * Generates a formatted string containing all elite visitor details
     * Includes both inherited attributes and elite visitor-specific fields
     * @return a multi-line string with complete visitor information
     */
    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.display());
        sb.append(String.format("Assigned Personal Art Advisor: %s\n", assignedPersonalArtAdvisor ? "Yes" : "No"));
        sb.append(String.format("Exclusive Event Access: %s\n", exclusiveEventAccess ? "Yes" : "No"));
        return sb.toString();
    }
}