package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g68 implements ql2 {

    /* JADX INFO: renamed from: a */
    public final C0699st f10631a;

    /* JADX INFO: renamed from: b */
    public final int f10632b;

    public g68(int i, String str) {
        this.f10631a = new C0699st(str);
        this.f10632b = i;
    }

    @Override // p000.ql2
    /* JADX INFO: renamed from: a */
    public final void mo105a(lm2 lm2Var) {
        String str = this.f10631a.f32825j;
        int i = lm2Var.f20047d;
        if (i != -1) {
            lm2Var.m6897d(i, str, lm2Var.f20048e);
            if (str.length() > 0) {
                lm2Var.m6898e(i, str.length() + i);
            }
        } else {
            int i2 = lm2Var.f20045b;
            lm2Var.m6897d(i2, str, lm2Var.f20046c);
            if (str.length() > 0) {
                lm2Var.m6898e(i2, str.length() + i2);
            }
        }
        int i3 = lm2Var.f20045b;
        int i4 = lm2Var.f20046c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.f10632b;
        int i7 = i5 + i6;
        int iM7752k = nv4.m7752k(i6 > 0 ? i7 - 1 : i7 - str.length(), 0, lm2Var.f20044a.m12329c());
        lm2Var.m6899f(iM7752k, iM7752k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g68)) {
            return false;
        }
        g68 g68Var = (g68) obj;
        return z14.m12812k(this.f10631a.f32825j, g68Var.f10631a.f32825j) && this.f10632b == g68Var.f10632b;
    }

    public final int hashCode() {
        return (this.f10631a.f32825j.hashCode() * 31) + this.f10632b;
    }

    public final String toString() {
        return "SetComposingTextCommand(text='" + this.f10631a.f32825j + "', newCursorPosition=" + this.f10632b + ")";
    }
}
