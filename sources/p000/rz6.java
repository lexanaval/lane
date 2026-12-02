package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rz6 {

    /* JADX INFO: renamed from: a */
    public final String f31352a;

    /* JADX INFO: renamed from: b */
    public final String f31353b;

    /* JADX INFO: renamed from: c */
    public final String f31354c;

    /* JADX INFO: renamed from: d */
    public final String f31355d;

    /* JADX INFO: renamed from: e */
    public final String f31356e;

    /* JADX INFO: renamed from: f */
    public final Integer f31357f;

    public rz6(String str, String str2, String str3, String str4, String str5, Integer num) {
        str3.getClass();
        this.f31352a = str;
        this.f31353b = str2;
        this.f31354c = str3;
        this.f31355d = str4;
        this.f31356e = str5;
        this.f31357f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz6)) {
            return false;
        }
        rz6 rz6Var = (rz6) obj;
        return this.f31352a.equals(rz6Var.f31352a) && z14.m12812k(this.f31353b, rz6Var.f31353b) && z14.m12812k(this.f31354c, rz6Var.f31354c) && z14.m12812k(this.f31355d, rz6Var.f31355d) && z14.m12812k(this.f31356e, rz6Var.f31356e) && z14.m12812k(this.f31357f, rz6Var.f31357f);
    }

    public final int hashCode() {
        int iHashCode = this.f31352a.hashCode() * 31;
        String str = this.f31353b;
        int iM11684c = wv8.m11684c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f31354c, 31);
        String str2 = this.f31355d;
        int iHashCode2 = (iM11684c + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f31356e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f31357f;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PremiumPlanPresentation(price=", this.f31352a, ", perMonthPrice=", this.f31353b, ", periodLabel=");
        ml1.m7235w(sbM7228p, this.f31354c, ", yearlyTotal=", this.f31355d, ", originalYearlyTotal=");
        sbM7228p.append(this.f31356e);
        sbM7228p.append(", discountPercent=");
        sbM7228p.append(this.f31357f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
