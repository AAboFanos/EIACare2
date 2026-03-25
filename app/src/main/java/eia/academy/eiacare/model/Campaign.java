package eia.academy.eiacare.model;

import com.google.firebase.Timestamp;

public class Campaign {
    private String id;
    private String title;
    private String description;
    private double targetAmount;
    private double collectedAmount;
    private DonationMethods donationMethods;
    private String creatorId;
    private Timestamp createdAt;

    public Campaign() { }

    public Campaign(String title, String description, double targetAmount,
                    DonationMethods donationMethods, String creatorId) {
        this.title = title;
        this.description = description;
        this.targetAmount = targetAmount;
        this.collectedAmount = 0;
        this.donationMethods = donationMethods;
        this.creatorId = creatorId;
        this.createdAt = Timestamp.now();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getTargetAmount() { return targetAmount; }
    public void setTargetAmount(double targetAmount) { this.targetAmount = targetAmount; }

    public double getCollectedAmount() { return collectedAmount; }
    public void setCollectedAmount(double collectedAmount) { this.collectedAmount = collectedAmount; }

    public DonationMethods getDonationMethods() { return donationMethods; }
    public void setDonationMethods(DonationMethods donationMethods) { this.donationMethods = donationMethods; }

    public String getCreatorId() { return creatorId; }
    public void setCreatorId(String creatorId) { this.creatorId = creatorId; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}