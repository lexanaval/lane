package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lz1 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final int f20589i;

    /* JADX INFO: renamed from: j */
    public final int f20590j;

    public lz1(int i, int i2) {
        this.f20589i = i;
        this.f20590j = i2;
        if (i2 >= 0) {
            return;
        }
        fr2.m3611j(ov6.m8185m(i2, "Digits must be non-negative, but was "));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m7029a(int i) {
        int[] iArr = yb4.f41634j;
        int i2 = this.f20589i;
        int i3 = this.f20590j;
        if (i == i3) {
            return i2;
        }
        return i > i3 ? i2 * iArr[i - i3] : i2 / iArr[i3 - i];
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        lz1 lz1Var = (lz1) obj;
        lz1Var.getClass();
        int iMax = Math.max(this.f20590j, lz1Var.f20590j);
        return z14.m12820t(m7029a(iMax), lz1Var.m7029a(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lz1)) {
            return false;
        }
        lz1 lz1Var = (lz1) obj;
        int iMax = Math.max(this.f20590j, lz1Var.f20590j);
        return z14.m12820t(m7029a(iMax), lz1Var.m7029a(iMax)) == 0;
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = yb4.f41634j[this.f20590j];
        int i2 = this.f20589i;
        sb.append(i2 / i);
        sb.append('.');
        sb.append(nl8.m7661w0(String.valueOf((i2 % i) + i), "1"));
        return sb.toString();
    }
}
