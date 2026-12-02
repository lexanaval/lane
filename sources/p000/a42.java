package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a42 implements ql2 {

    /* JADX INFO: renamed from: a */
    public final int f142a;

    /* JADX INFO: renamed from: b */
    public final int f143b;

    public a42(int i, int i2) {
        this.f142a = i;
        this.f143b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        ty3.m10581a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // p000.ql2
    /* JADX INFO: renamed from: a */
    public final void mo105a(lm2 lm2Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.f142a; i2++) {
            int i3 = i + 1;
            int i4 = lm2Var.f20045b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(lm2Var.m6895b((i4 - i3) + (-1))) && Character.isLowSurrogate(lm2Var.m6895b(lm2Var.f20045b - i3))) ? i + 2 : i3;
        }
        int iM12329c = 0;
        for (int i5 = 0; i5 < this.f143b; i5++) {
            int i6 = iM12329c + 1;
            int i7 = lm2Var.f20046c;
            C0888xx c0888xx = lm2Var.f20044a;
            if (i7 + i6 >= c0888xx.m12329c()) {
                iM12329c = c0888xx.m12329c() - lm2Var.f20046c;
                break;
            }
            iM12329c = (Character.isHighSurrogate(lm2Var.m6895b((lm2Var.f20046c + i6) + (-1))) && Character.isLowSurrogate(lm2Var.m6895b(lm2Var.f20046c + i6))) ? iM12329c + 2 : i6;
        }
        int i8 = lm2Var.f20046c;
        lm2Var.m6894a(i8, iM12329c + i8);
        int i9 = lm2Var.f20045b;
        lm2Var.m6894a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a42)) {
            return false;
        }
        a42 a42Var = (a42) obj;
        return this.f142a == a42Var.f142a && this.f143b == a42Var.f143b;
    }

    public final int hashCode() {
        return (this.f142a * 31) + this.f143b;
    }

    public final String toString() {
        return tc5.m10169l("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", this.f142a, ", lengthAfterCursor=", this.f143b, ")");
    }
}
