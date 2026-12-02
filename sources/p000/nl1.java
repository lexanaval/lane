package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nl1 {

    /* JADX INFO: renamed from: a */
    public final long f24018a;

    public /* synthetic */ nl1(long j) {
        this.f24018a = j;
    }

    /* JADX INFO: renamed from: a */
    public static long m7596a(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = m7605j(j);
        }
        if ((i5 & 2) != 0) {
            i2 = m7603h(j);
        }
        if ((i5 & 4) != 0) {
            i3 = m7604i(j);
        }
        if ((i5 & 8) != 0) {
            i4 = m7602g(j);
        }
        if (i2 < i || i4 < i3 || i < 0 || i3 < 0) {
            uy3.m10832a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return ol1.m8078h(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7597b(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7598c(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return (((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m7599d(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> 33)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m7600e(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = (1 << (18 - i2)) - 1;
        int i4 = ((int) (j >> (i2 + 15))) & i3;
        int i5 = ((int) (j >> (i2 + 46))) & i3;
        return i4 == (i5 == 0 ? Integer.MAX_VALUE : i5 - 1);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m7601f(long j) {
        int i = (int) (3 & j);
        int i2 = (1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1;
        int i3 = ((int) (j >> 2)) & i2;
        int i4 = ((int) (j >> 33)) & i2;
        return i3 == (i4 == 0 ? Integer.MAX_VALUE : i4 - 1);
    }

    /* JADX INFO: renamed from: g */
    public static final int m7602g(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = ((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    /* JADX INFO: renamed from: h */
    public static final int m7603h(long j) {
        int i = (int) (3 & j);
        int i2 = (int) (j >> 33);
        int i3 = i2 & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    /* JADX INFO: renamed from: i */
    public static final int m7604i(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return ((int) (j >> (i2 + 15))) & ((1 << (18 - i2)) - 1);
    }

    /* JADX INFO: renamed from: j */
    public static final int m7605j(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> 2)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m7606k(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return ((((int) (j >> 33)) & ((1 << (i2 + 13)) - 1)) - 1 == 0) | ((((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1)) - 1 == 0);
    }

    /* JADX INFO: renamed from: l */
    public static String m7607l(long j) {
        int iM7603h = m7603h(j);
        String strValueOf = iM7603h == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM7603h);
        int iM7602g = m7602g(j);
        String strValueOf2 = iM7602g != Integer.MAX_VALUE ? String.valueOf(iM7602g) : "Infinity";
        int iM7605j = m7605j(j);
        int iM7604i = m7604i(j);
        StringBuilder sbM7226n = ml1.m7226n(iM7605j, "Constraints(minWidth = ", ", maxWidth = ", strValueOf, ", minHeight = ");
        sbM7226n.append(iM7604i);
        sbM7226n.append(", maxHeight = ");
        sbM7226n.append(strValueOf2);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nl1) {
            return this.f24018a == ((nl1) obj).f24018a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24018a);
    }

    public final String toString() {
        return m7607l(this.f24018a);
    }
}
