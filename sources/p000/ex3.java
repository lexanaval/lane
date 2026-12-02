package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ex3 implements uq9, tn1 {

    /* JADX INFO: renamed from: a */
    public Integer f8525a;

    /* JADX INFO: renamed from: b */
    public Integer f8526b;

    public ex3(Integer num, Integer num2) {
        this.f8525a = num;
        this.f8526b = num2;
    }

    @Override // p000.tn1
    /* JADX INFO: renamed from: a */
    public final Object mo673a() {
        return new ex3(this.f8525a, this.f8526b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ex3)) {
            return false;
        }
        ex3 ex3Var = (ex3) obj;
        return z14.m12812k(this.f8525a, ex3Var.f8525a) && z14.m12812k(this.f8526b, ex3Var.f8526b);
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: f */
    public final void mo678f(Integer num) {
        this.f8526b = num;
    }

    public final int hashCode() {
        Integer num = this.f8525a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.f8526b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: i */
    public final Integer mo681i() {
        return this.f8525a;
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: r */
    public final void mo690r(Integer num) {
        this.f8525a = num;
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: s */
    public final Integer mo691s() {
        return this.f8526b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.f8525a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Integer num = this.f8526b;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }
}
