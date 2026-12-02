package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zq9 extends AbstractC0189f0 {

    /* JADX INFO: renamed from: a */
    public final d51 f43784a;

    public zq9(d51 d51Var) {
        this.f43784a = d51Var;
    }

    @Override // p000.AbstractC0189f0
    /* JADX INFO: renamed from: a */
    public final d51 mo2457a() {
        return this.f43784a;
    }

    @Override // p000.AbstractC0189f0
    /* JADX INFO: renamed from: b */
    public final tn1 mo3217b() {
        return ar9.f1577a;
    }

    @Override // p000.AbstractC0189f0
    /* JADX INFO: renamed from: d */
    public final Object mo3219d(tn1 tn1Var) {
        ex3 ex3Var = (ex3) tn1Var;
        ex3Var.getClass();
        Integer num = ex3Var.f8525a;
        ar9.m578a(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = ex3Var.f8526b;
        ar9.m578a(num2, "monthNumber");
        return new tq9(iIntValue, num2.intValue());
    }
}
