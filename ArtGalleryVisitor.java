/**
 * ArtGalleryVisitor is an abstract class.
 * Abstract parent class representing common attributes and behaviour for all visitors.
 * It is the parent class of the art gallery management system.
 * Abstract methods should be implemented by subclasses.
 * 
 * @author Bhabishya Koirala
 */
public abstract class ArtGalleryVisitor {
    protected int visitorId;
    protected String fullName;
    protected String gender;
    protected String contactNumber;
    protected String registrationDate;
    protected double ticketCost;
    protected String ticketType;

    protected int visitCount;
    protected double rewardPoints;
    protected final int cancelLimit = 3;
    protected int cancelCount;
    protected String cancellationReason;
    protected double refundableAmount;
    protected boolean isActive;
    protected boolean isBought;
    protected int buyCount;
    protected double finalPrice;
    protected double discountAmount;
    protected String artworkName;
    protected double artworkPrice;

    /**
     * Constructor creates new ArtGalleryVisitor objects with specified parameters.
     * Initializes all fields with provided values or default values.
     * 
     * @param visitorId unique identification number for the visitor
     * @param fullName complete name of the visitor
     * @param gender gender of the visitor
     * @param contactNumber contact information of the visitor
     * @param registrationDate date when the visitor registered with the gallery
     * @param ticketCost amount paid for the ticket
     * @param ticketType type of ticket purchased by visitor (Standard/Elite)
     */
    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber,
                             String registrationDate, double ticketCost, String ticketType) {
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.registrationDate = registrationDate;
        this.ticketCost = ticketCost;
        this.ticketType = ticketType;

        this.visitCount = 0;
        this.rewardPoints = 0.0;
        this.cancelCount = 0;
        this.buyCount = 0;
        this.discountAmount = 0.0;
        this.finalPrice = 0.0;
        this.refundableAmount = 0.0;
        this.isActive = false;
        this.isBought = false;
        this.cancellationReason = "";
        this.artworkName = null;
        this.artworkPrice = 0.0;
    }

    /**
     * Accessor method to retrieve the visitor's identification number
     * @return the unique ID of the visitor as integer
     */
    public int getVisitorId() { return visitorId; }
    
    /**
     * Accessor method to retrieve the visitor's full name
     * @return the complete name of the visitor as string
     */
    public String getFullName() { return fullName; }
    
    /**
     * Accessor method to retrieve the visitor's gender
     * @return the gender of the visitor as string
     */
    public String getGender() { return gender; }
    
    /**
     * Accessor method to retrieve the visitor's contact information
     * @return the contact number of the visitor as string
     */
    public String getContactNumber() { return contactNumber; }
    
    /**
     * Accessor method to retrieve the registration date
     * @return the date of registration as string
     */
    public String getRegistrationDate() { return registrationDate; }
    
    /**
     * Accessor method to retrieve the ticket cost
     * @return the amount paid for the ticket as double
     */
    public double getTicketCost() { return ticketCost; }
    
    /**
     * Accessor method to retrieve the ticket type
     * @return the type of ticket as string (Standard/Elite)
     */
    public String getTicketType() { return ticketType; }
    
    /**
     * Accessor method to retrieve the visit count
     * @return the number of visits made by the visitor as integer
     */
    public int getVisitCount() { return visitCount; }
    
    /**
     * Accessor method to retrieve the reward points
     * @return the accumulated reward points as double
     */
    public double getRewardPoints() { return rewardPoints; }
    
    /**
     * Accessor method to retrieve the cancellation count
     * @return the number of cancellations made by the visitor as integer
     */
    public int getCancelCount() { return cancelCount; }
    
    /**
     * Accessor method to retrieve the cancellation reason
     * @return the reason for cancellation as string
     */
    public String getCancellationReason() { return cancellationReason; }
    
    /**
     * Accessor method to retrieve the refundable amount
     * @return the amount eligible for refund as double
     */
    public double getRefundableAmount() { return refundableAmount; }
    
    /**
     * Accessor method to check if visitor is active
     * @return true if visitor is currently active, false otherwise
     */
    public boolean getIsActive() { return isActive; }
    
    /**
     * Accessor method to check if visitor has bought any product
     * @return true if visitor has made a purchase, false otherwise
     */
    public boolean getIsBought() { return isBought; }
    
    /**
     * Accessor method to retrieve the buy count
     * @return the number of purchases made by the visitor as integer
     */
    public int getBuyCount() { return buyCount; }
    
    /**
     * Accessor method to retrieve the final price after discount
     * @return the final amount paid after applying discount as double
     */
    public double getFinalPrice() { return finalPrice; }
    
    /**
     * Accessor method to retrieve the discount amount
     * @return the discount applied to the purchase as double
     */
    public double getDiscountAmount() { return discountAmount; }
    
    /**
     * Accessor method to retrieve the artwork name
     * @return the name of the purchased artwork as string, or null if no purchase
     */
    public String getArtworkName() { return artworkName; }
    
    /**
     * Accessor method to retrieve the artwork price
     * @return the original price of the artwork as double
     */
    public double getArtworkPrice() { return artworkPrice; }

    /**
     * Mutator method to update the visitor's full name
     * @param name the new full name to set for the visitor
     */
    public void setFullName(String name) { this.fullName = name; }
    
    /**
     * Mutator method to update the visitor's gender
     * @param gender the new gender value to set for the visitor
     */
    public void setGender(String gender) { this.gender = gender; }
    
    /**
     * Mutator method to update the visitor's contact number
     * @param contact the new contact number to set for the visitor
     */
    public void setContactNumber(String contact) { this.contactNumber = contact; }

    /**
     * Records a visit by incrementing the visit count and setting active status to true
     * No parameters required
     * No return value - updates internal state only
     */
    public void logVisit() {
        this.visitCount++;
        this.isActive = true;
    }

    /**
     * Abstract method to handle artwork purchase - must be implemented by subclasses
     * @param artworkName the name of the artwork to purchase
     * @param artworkPrice the price of the artwork
     * @return string message indicating the result of the purchase operation
     */
    public abstract String buyProduct(String artworkName, double artworkPrice);
    
    /**
     * Abstract method to calculate discount - must be implemented by subclasses
     * @return the discount amount applied to the purchase
     */
    public abstract double calculateDiscount();
    
    /**
     * Abstract method to calculate reward points - must be implemented by subclasses
     * @return the updated reward points after calculation
     */
    public abstract double calculateRewardPoint();
    
    /**
     * Abstract method to cancel a purchased product - must be implemented by subclasses
     * @param artworkName the name of the artwork to cancel
     * @param cancellationReason the reason for cancellation
     * @return string message indicating the result of the cancellation operation
     */
    public abstract String cancelProduct(String artworkName, String cancellationReason);
    
    /**
     * Abstract method to generate a bill - must be implemented by subclasses
     * No parameters
     * No return value - typically displays bill to console or GUI
     */
    public abstract void generateBill();

    /**
     * Generates a formatted string containing all visitor details
     * No parameters required
     * @return a multi-line string with complete visitor information
     */
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append("Visitor Details:\n");
        sb.append(String.format("ID: %d\n", visitorId));
        sb.append(String.format("Name: %s\n", fullName));
        sb.append(String.format("Gender: %s\n", gender));
        sb.append(String.format("Contact: %s\n", contactNumber));
        sb.append(String.format("Registration Date: %s\n", registrationDate));
        sb.append(String.format("Ticket Type: %s\n", ticketType));
        sb.append(String.format("Ticket Cost: %.2f\n", ticketCost));
        sb.append(String.format("Visit Count: %d\n", visitCount));
        sb.append(String.format("Reward Points: %.2f\n", rewardPoints));
        sb.append(String.format("Cancel Count: %d\n", cancelCount));
        sb.append(String.format("Cancellation Reason: %s\n", cancellationReason));
        sb.append(String.format("Refundable Amount: %.2f\n", refundableAmount));
        sb.append(String.format("Active: %s\n", isActive ? "Yes" : "No"));
        sb.append(String.format("Has Bought Product: %s\n", isBought ? "Yes" : "No"));
        sb.append(String.format("Buy Count: %d\n", buyCount));
        sb.append(String.format("Artwork Name: %s\n", artworkName == null ? "N/A" : artworkName));
        sb.append(String.format("Artwork Price: %.2f\n", artworkPrice));
        sb.append(String.format("Discount Amount: %.2f\n", discountAmount));
        sb.append(String.format("Final Price: %.2f\n", finalPrice));
        return sb.toString();
    }
}