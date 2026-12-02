package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pg2 {

    /* JADX INFO: renamed from: a */
    public final qg2 f27244a;

    /* JADX INFO: renamed from: b */
    public final Integer f27245b;

    /* JADX INFO: renamed from: c */
    public final Integer f27246c;

    public pg2(qg2 qg2Var, Integer num, Integer num2) {
        this.f27244a = qg2Var;
        this.f27245b = num;
        this.f27246c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pg2)) {
            return false;
        }
        pg2 pg2Var = (pg2) obj;
        return this.f27244a == pg2Var.f27244a && z14.m12812k(this.f27245b, pg2Var.f27245b) && z14.m12812k(this.f27246c, pg2Var.f27246c);
    }

    public final int hashCode() {
        int iHashCode = this.f27244a.hashCode() * 31;
        Integer num = this.f27245b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f27246c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Status(step=" + this.f27244a + ", errorCode=" + this.f27245b + ", httpStatus=" + this.f27246c + ")";
    }
}
