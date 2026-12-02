package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ol1 {
    /* JADX INFO: renamed from: a */
    public static final long m8071a(int i, int i2, int i3, int i4) {
        if (!((i2 >= i) & (i4 >= i3) & (i >= 0) & (i3 >= 0))) {
            uy3.m10832a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return m8078h(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m8072b(int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return m8071a(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static final int m8073c(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    /* JADX INFO: renamed from: d */
    public static final long m8074d(long j, long j2) {
        int i = (int) (j2 >> 32);
        int iM7605j = nl1.m7605j(j);
        int iM7603h = nl1.m7603h(j);
        if (i < iM7605j) {
            i = iM7605j;
        }
        if (i <= iM7603h) {
            iM7603h = i;
        }
        int i2 = (int) (j2 & 4294967295L);
        int iM7604i = nl1.m7604i(j);
        int iM7602g = nl1.m7602g(j);
        if (i2 < iM7604i) {
            i2 = iM7604i;
        }
        if (i2 <= iM7602g) {
            iM7602g = i2;
        }
        return (((long) iM7603h) << 32) | (((long) iM7602g) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public static final long m8075e(long j, long j2) {
        int iM7605j = nl1.m7605j(j);
        int iM7603h = nl1.m7603h(j);
        int iM7604i = nl1.m7604i(j);
        int iM7602g = nl1.m7602g(j);
        int iM7605j2 = nl1.m7605j(j2);
        if (iM7605j2 < iM7605j) {
            iM7605j2 = iM7605j;
        }
        if (iM7605j2 > iM7603h) {
            iM7605j2 = iM7603h;
        }
        int iM7603h2 = nl1.m7603h(j2);
        if (iM7603h2 >= iM7605j) {
            iM7605j = iM7603h2;
        }
        if (iM7605j <= iM7603h) {
            iM7603h = iM7605j;
        }
        int iM7604i2 = nl1.m7604i(j2);
        if (iM7604i2 < iM7604i) {
            iM7604i2 = iM7604i;
        }
        if (iM7604i2 > iM7602g) {
            iM7604i2 = iM7602g;
        }
        int iM7602g2 = nl1.m7602g(j2);
        if (iM7602g2 >= iM7604i) {
            iM7604i = iM7602g2;
        }
        if (iM7604i <= iM7602g) {
            iM7602g = iM7604i;
        }
        return m8071a(iM7605j2, iM7603h, iM7604i2, iM7602g);
    }

    /* JADX INFO: renamed from: f */
    public static final int m8076f(int i, long j) {
        int iM7604i = nl1.m7604i(j);
        int iM7602g = nl1.m7602g(j);
        if (i < iM7604i) {
            i = iM7604i;
        }
        return i > iM7602g ? iM7602g : i;
    }

    /* JADX INFO: renamed from: g */
    public static final int m8077g(int i, long j) {
        int iM7605j = nl1.m7605j(j);
        int iM7603h = nl1.m7603h(j);
        if (i < iM7605j) {
            i = iM7605j;
        }
        return i > iM7603h ? iM7603h : i;
    }

    /* JADX INFO: renamed from: h */
    public static final long m8078h(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int iM8073c = m8073c(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int iM8073c2 = m8073c(i6);
        if (iM8073c + iM8073c2 > 31) {
            m8081k(i6, i5);
        }
        int i7 = i2 + 1;
        int i8 = i4 + 1;
        int i9 = iM8073c2 - 13;
        return ((long) ((i9 >> 1) + (i9 & 1))) | (((long) i) << 2) | (((long) (i7 & (~(i7 >> 31)))) << 33) | (((long) i3) << (iM8073c2 + 2)) | (((long) (i8 & (~(i8 >> 31)))) << (iM8073c2 + 33));
    }

    /* JADX INFO: renamed from: i */
    public static final long m8079i(int i, int i2, long j) {
        int iM7605j = nl1.m7605j(j) + i;
        if (iM7605j < 0) {
            iM7605j = 0;
        }
        int iM7603h = nl1.m7603h(j);
        if (iM7603h != Integer.MAX_VALUE && (iM7603h = iM7603h + i) < 0) {
            iM7603h = 0;
        }
        int iM7604i = nl1.m7604i(j) + i2;
        if (iM7604i < 0) {
            iM7604i = 0;
        }
        int iM7602g = nl1.m7602g(j);
        return m8071a(iM7605j, iM7603h, iM7604i, (iM7602g == Integer.MAX_VALUE || (iM7602g = iM7602g + i2) >= 0) ? iM7602g : 0);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ long m8080j(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m8079i(i, i2, j);
    }

    /* JADX INFO: renamed from: k */
    public static final void m8081k(int i, int i2) {
        throw new IllegalArgumentException(tc5.m10169l("Can't represent a width of ", i, " and height of ", i2, " in Constraints"));
    }

    /* JADX INFO: renamed from: l */
    public static final Void m8082l(int i) {
        throw new IllegalArgumentException(tc5.m10168k(i, "Can't represent a size of ", " in Constraints"));
    }
}
