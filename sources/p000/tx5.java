package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tx5 {

    /* JADX INFO: renamed from: a */
    public final C0692sm f34823a;

    /* JADX INFO: renamed from: b */
    public final int f34824b;

    /* JADX INFO: renamed from: c */
    public final int f34825c;

    /* JADX INFO: renamed from: d */
    public final int f34826d;

    /* JADX INFO: renamed from: e */
    public final int f34827e;

    /* JADX INFO: renamed from: f */
    public final float f34828f;

    /* JADX INFO: renamed from: g */
    public final float f34829g;

    public tx5(C0692sm c0692sm, int i, int i2, int i3, int i4, float f, float f2) {
        this.f34823a = c0692sm;
        this.f34824b = i;
        this.f34825c = i2;
        this.f34826d = i3;
        this.f34827e = i4;
        this.f34828f = f;
        this.f34829g = f2;
    }

    /* JADX INFO: renamed from: a */
    public final long m10428a(long j, boolean z) {
        if (z) {
            long j2 = dx8.f6868b;
            if (dx8.m2610c(j, j2)) {
                return j2;
            }
        }
        int i = dx8.f6869c;
        int i2 = this.f34824b;
        return qr4.m8900c(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    /* JADX INFO: renamed from: b */
    public final int m10429b(int i) {
        int i2 = this.f34825c;
        int i3 = this.f34824b;
        return nv4.m7752k(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tx5) {
            tx5 tx5Var = (tx5) obj;
            if (this.f34823a == tx5Var.f34823a && this.f34824b == tx5Var.f34824b && this.f34825c == tx5Var.f34825c && this.f34826d == tx5Var.f34826d && this.f34827e == tx5Var.f34827e && Float.compare(this.f34828f, tx5Var.f34828f) == 0 && Float.compare(this.f34829g, tx5Var.f34829g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f34829g) + ml1.m7213a(this.f34828f, tc5.m10160c(this.f34827e, tc5.m10160c(this.f34826d, tc5.m10160c(this.f34825c, tc5.m10160c(this.f34824b, this.f34823a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.f34823a + ", startIndex=" + this.f34824b + ", endIndex=" + this.f34825c + ", startLineIndex=" + this.f34826d + ", endLineIndex=" + this.f34827e + ", top=" + this.f34828f + ", bottom=" + this.f34829g + ")";
    }
}
