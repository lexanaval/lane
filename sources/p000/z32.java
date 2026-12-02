package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z32 implements ql2 {

    /* JADX INFO: renamed from: a */
    public final int f42784a;

    /* JADX INFO: renamed from: b */
    public final int f42785b;

    public z32(int i, int i2) {
        this.f42784a = i;
        this.f42785b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        ty3.m10581a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // p000.ql2
    /* JADX INFO: renamed from: a */
    public final void mo105a(lm2 lm2Var) {
        int i = lm2Var.f20046c;
        C0888xx c0888xx = lm2Var.f20044a;
        int i2 = this.f42785b;
        int iM12329c = i + i2;
        if (((i ^ iM12329c) & (i2 ^ iM12329c)) < 0) {
            iM12329c = c0888xx.m12329c();
        }
        lm2Var.m6894a(lm2Var.f20046c, Math.min(iM12329c, c0888xx.m12329c()));
        int i3 = lm2Var.f20045b;
        int i4 = this.f42784a;
        int i5 = i3 - i4;
        if (((i4 ^ i3) & (i3 ^ i5)) < 0) {
            i5 = 0;
        }
        lm2Var.m6894a(Math.max(0, i5), lm2Var.f20045b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z32)) {
            return false;
        }
        z32 z32Var = (z32) obj;
        return this.f42784a == z32Var.f42784a && this.f42785b == z32Var.f42785b;
    }

    public final int hashCode() {
        return (this.f42784a * 31) + this.f42785b;
    }

    public final String toString() {
        return tc5.m10169l("DeleteSurroundingTextCommand(lengthBeforeCursor=", this.f42784a, ", lengthAfterCursor=", this.f42785b, ")");
    }
}
