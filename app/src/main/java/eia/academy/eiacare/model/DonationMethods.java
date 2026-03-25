package eia.academy.eiacare.model;

public class DonationMethods {
    private String vodafoneCash;
    private String etisalatCash;
    private String orangeCash;
    private String bankAccount;


    public DonationMethods() { }


    public DonationMethods(String vodafoneCash, String etisalatCash, String orangeCash, String bankAccount) {
        this.vodafoneCash = vodafoneCash;
        this.etisalatCash = etisalatCash;
        this.orangeCash = orangeCash;
        this.bankAccount = bankAccount;
    }


    public String getVodafoneCash() { return vodafoneCash; }
    public void setVodafoneCash(String vodafoneCash) { this.vodafoneCash = vodafoneCash; }

    public String getEtisalatCash() { return etisalatCash; }
    public void setEtisalatCash(String etisalatCash) { this.etisalatCash = etisalatCash; }

    public String getOrangeCash() { return orangeCash; }
    public void setOrangeCash(String orangeCash) { this.orangeCash = orangeCash; }

    public String getBankAccount() { return bankAccount; }
    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }
}