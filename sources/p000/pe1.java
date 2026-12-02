package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pe1 implements ql2 {

    /* JADX INFO: renamed from: a */
    public final C0699st f27170a;

    /* JADX INFO: renamed from: b */
    public final int f27171b;

    public pe1(int i, String str) {
        this(new C0699st(str), i);
    }

    @Override // p000.ql2
    /* JADX INFO: renamed from: a */
    public final void mo105a(lm2 lm2Var) {
        int i = lm2Var.f20047d;
        C0699st c0699st = this.f27170a;
        if (i != -1) {
            lm2Var.m6897d(i, c0699st.f32825j, lm2Var.f20048e);
        } else {
            lm2Var.m6897d(lm2Var.f20045b, c0699st.f32825j, lm2Var.f20046c);
        }
        int i2 = lm2Var.f20045b;
        int i3 = lm2Var.f20046c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.f27171b;
        int i6 = i4 + i5;
        int iM7752k = nv4.m7752k(i5 > 0 ? i6 - 1 : i6 - c0699st.f32825j.length(), 0, lm2Var.f20044a.m12329c());
        lm2Var.m6899f(iM7752k, iM7752k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe1)) {
            return false;
        }
        pe1 pe1Var = (pe1) obj;
        return z14.m12812k(this.f27170a.f32825j, pe1Var.f27170a.f32825j) && this.f27171b == pe1Var.f27171b;
    }

    public final int hashCode() {
        return (this.f27170a.f32825j.hashCode() * 31) + this.f27171b;
    }

    public final String toString() {
        return "CommitTextCommand(text='" + this.f27170a.f32825j + "', newCursorPosition=" + this.f27171b + ")";
    }

    public pe1(C0699st c0699st, int i) {
        this.f27170a = c0699st;
        this.f27171b = i;
    }
}
