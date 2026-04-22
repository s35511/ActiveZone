public abstract class MembershipPlan implements Billable {
    private String planCode;
    private String clientName;
    private int months;
    private double baseMonthlyFee;
    private boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    public double getBaseMonthlyFee() {
        return baseMonthlyFee;
    }

    public boolean isAutoRenew() {
        return autoRenew;
    }

    public String getClientName() {
        return clientName;
    }

    public int getMonths() {
        return months;
    }

    public String getPlanCode() {
        return planCode;
    }

    public abstract String getPlanType();
    public abstract double calculateMonthlyNetPrice();
    public double calculateMonthlyGrossPrice(){
        double x = calculateMonthlyNetPrice();
        return x+x*0.23;
    }
    public double calculateTotalNetPrice(){
        return calculateMonthlyGrossPrice()*getMonths();
    }
    public final void printSummary(){
        System.out.println("Summary: ");
        System.out.printf(toString());
        System.out.println("Monthly price without taxes " + calculateMonthlyNetPrice());
        System.out.println("Monthly price with taxes " + calculateMonthlyGrossPrice());
        System.out.println("Total price " + calculateTotalNetPrice());

    }

    @Override
    public String toString() {
        return "Membership Type " + getPlanType() + "\n" +
                "Code= " + planCode +
                ", Name= " + clientName +
                ", months= " + months +
                ", baseMonthlyFee= " + baseMonthlyFee +
                ", autoRenew= " + autoRenew +
                "\n";
    }
}
