public class CorporateWellnessPlan extends MembershipPlan implements RemoteAccess, Freezable {
    private int employeeCount;
    private int workshopsPerMonth;
    private boolean onlineDashboard;

    public CorporateWellnessPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int employeeCount, int workshopsPerMonth, boolean onlineDashboard) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.employeeCount = employeeCount;
        this.workshopsPerMonth = workshopsPerMonth;
        this.onlineDashboard = onlineDashboard;
    }

    @Override
    public String getPlanType() {
        return "Corporate Wellness plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double monthlyPrice = super.getBaseMonthlyFee();
        monthlyPrice += employeeCount * 18;
        monthlyPrice += workshopsPerMonth * 220;
        if(employeeCount>=20){
            monthlyPrice*=0.88;
        }
        if(onlineDashboard){
            monthlyPrice+=80;
        }
        return monthlyPrice;
    }

    @Override
    public boolean hasOnlineAccess() {
        return onlineDashboard;
    }

    @Override
    public boolean canFreeze() {
        if(super.getMonths()>=6 && workshopsPerMonth==0){
            return true;
        }
        return false;
    }
}
