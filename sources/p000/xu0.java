package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xu0 implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ jg8 f40889a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40890b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40891c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f40892d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f40893e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f40894f;

    public xu0(jg8 jg8Var, int i, int i2, int i3, int i4, float f) {
        this.f40889a = jg8Var;
        this.f40890b = i;
        this.f40891c = i2;
        this.f40892d = i3;
        this.f40893e = i4;
        this.f40894f = f;
    }

    /* JADX INFO: renamed from: b */
    public static final int m12317b(float f, int i, int i2) {
        return j15.m5435C(((i2 - i) * f) + i);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01a6 A[PHI: r4 r35 r36
  0x01a6: PHI (r4v3 int) = (r4v2 int), (r4v15 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r35v2 int) = (r35v1 int), (r35v5 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r36v1 int) = (r36v0 int), (r36v4 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x01a9 A[PHI: r0 r4 r35 r36
  0x01a9: PHI (r0v20 int) = (r0v13 int), (r0v21 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r4v14 int) = (r4v2 int), (r4v15 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r35v4 int) = (r35v1 int), (r35v5 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r36v3 int) = (r36v0 int), (r36v4 int) binds: [B:51:0x01a4, B:48:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        list.getClass();
        int iM7603h = nl1.m7603h(j);
        int iM7602g = nl1.m7602g(j);
        final float fFloatValue = ((Number) this.f40889a.getValue()).floatValue();
        final int iMo849H0 = u15Var.mo849H0(24.0f);
        int iMo849H1 = u15Var.mo849H0(18.0f);
        int i8 = this.f40890b;
        final int i9 = i8 + iMo849H1;
        int i10 = this.f40891c;
        int i11 = i10 + iMo849H1;
        int i12 = (iM7603h - i9) - i11;
        if (i12 < 1) {
            i12 = 1;
        }
        int iMo849H2 = u15Var.mo849H0(44.0f);
        final int iMo849H3 = u15Var.mo849H0(20.0f) + this.f40892d;
        boolean z = ((float) iM7603h) > ((float) iM7602g) * 1.2f;
        int i13 = iM7603h - (iMo849H0 << 1);
        if (i13 < 1) {
            i13 = 1;
        }
        int iM5435C = z ? j15.m5435C(i12 * 0.4f) : i12;
        int iM12317b = m12317b(fFloatValue, i13, iM5435C);
        int i14 = iM5435C;
        if (iM12317b < 1) {
            iM12317b = 1;
        }
        int iMo849H4 = u15Var.mo849H0(10.0f);
        int iMo849H5 = u15Var.mo849H0(12.0f);
        int i15 = this.f40893e;
        final int iM12317b2 = m12317b(fFloatValue, iMo849H4, iMo849H5 + i15);
        o15 o15Var = (o15) list.get(0);
        int iM12317b3 = m12317b(fFloatValue, i13, i12);
        if (!((iM12317b3 >= 0) & (iMo849H2 >= 0))) {
            uy3.m10832a("width and height must be >= 0");
        }
        final l36 l36VarMo30s = o15Var.mo30s(ol1.m8078h(iM12317b3, iM12317b3, iMo849H2, iMo849H2));
        o15 o15Var2 = (o15) list.get(2);
        int iMo849H6 = (((iM7602g - iM12317b2) - iMo849H2) - iMo849H3) - u15Var.mo849H0(80.0f);
        if (iMo849H6 < 1) {
            iMo849H6 = 1;
        }
        int i16 = i12;
        final l36 l36VarMo30s2 = o15Var2.mo30s(ol1.m8072b(0, iM12317b, 0, iMo849H6, 5));
        final l36 l36VarMo30s3 = ((o15) list.get(3)).mo30s(ol1.m8072b(0, i13, 0, 0, 13));
        int iMo849H7 = u15Var.mo849H0(6.0f);
        int iMo849H8 = u15Var.mo849H0(this.f40894f);
        int iMin = Math.min(u15Var.mo849H0(310.0f), j15.m5435C(i13 * 0.9f));
        int iMo849H9 = u15Var.mo849H0(10.0f) + iMo849H2 + iMin + iMo849H7 + l36VarMo30s2.f19044j + iMo849H8 + l36VarMo30s3.f19044j + iMo849H3;
        if (iMo849H9 > iM7602g) {
            iMo849H9 = iM7602g;
        }
        boolean z2 = z;
        final int iM8076f = ol1.m8076f(m12317b(fFloatValue, iMo849H9, iM7602g), j);
        int iM5435C2 = ((iM8076f - iMo849H3) - j15.m5435C((1.0f - fFloatValue) * (l36VarMo30s3.f19044j + iMo849H8))) - l36VarMo30s2.f19044j;
        int iMo849H10 = u15Var.mo849H0(12.0f) + i15 + iMo849H2;
        int i17 = iM7602g - iMo849H3;
        if (z2) {
            int iM12317b4 = m12317b(fFloatValue, iM5435C2, ((iMo849H10 + i17) - l36VarMo30s2.f19044j) / 2);
            i2 = (iM7603h - i11) - l36VarMo30s2.f19043i;
            i = iM12317b4;
        } else {
            i = iM5435C2;
            i2 = i9;
        }
        final int iM12317b5 = m12317b(fFloatValue, iMo849H0, i2);
        final int i18 = iM12317b2 + iMo849H2;
        int iM12317b6 = (z2 ? m12317b(fFloatValue, iM5435C2 - iMo849H7, i17) : i - iMo849H7) - i18;
        if (iM12317b6 < 0) {
            iM12317b6 = 0;
        }
        if (z2) {
            i3 = i;
            i6 = (i16 - i14) - iMo849H1;
            i4 = i17;
            i5 = 1;
            if (i6 < 1) {
                i7 = i5;
            } else {
                i7 = i6;
            }
        } else {
            i3 = i;
            i4 = i17;
            i5 = 1;
            i6 = (iM7603h - i8) - i10;
            if (i6 < 1) {
                i7 = i5;
            } else {
                i7 = i6;
            }
        }
        int i19 = i7;
        int iM12317b7 = m12317b(fFloatValue, i13, i19);
        if (iM12317b7 < i5) {
            iM12317b7 = 1;
        }
        int iMin2 = Math.min(i19, z2 ? i4 - iMo849H10 : ((i4 - l36VarMo30s2.f19044j) - iMo849H7) - iMo849H10);
        if (iMin2 < 0) {
            iMin2 = 0;
        }
        int iM7752k = nv4.m7752k(m12317b(fFloatValue, iMin, iMin2), 0, iM12317b6);
        int iM12317b8 = m12317b(fFloatValue, i13, iMin2);
        int i20 = iM12317b8 < 0 ? 0 : iM12317b8;
        o15 o15Var3 = (o15) list.get(1);
        if (!((i20 >= 0) & (iM7752k >= 0))) {
            uy3.m10832a("width and height must be >= 0");
        }
        final l36 l36VarMo30s4 = o15Var3.mo30s(ol1.m8078h(i20, i20, iM7752k, iM7752k));
        final int iM12317b9 = m12317b(fFloatValue, iMo849H0, z2 ? i9 : i8);
        final int i21 = iM12317b7;
        final int i22 = i3;
        final int i23 = iM12317b6;
        return u15Var.mo7507T(iM7603h, iM8076f, xn2.f40641i, new y73() { // from class: wu0
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                k36 k36Var = (k36) obj;
                k36Var.getClass();
                float f = fFloatValue;
                int i24 = iMo849H0;
                k36.m5998j(k36Var, l36VarMo30s, xu0.m12317b(f, i24, i9), iM12317b2);
                l36 l36Var = l36VarMo30s4;
                k36.m5998j(k36Var, l36Var, ((i21 - l36Var.f19043i) / 2) + iM12317b9, ((i23 - l36Var.f19044j) / 2) + i18);
                k36.m5998j(k36Var, l36VarMo30s2, iM12317b5, i22);
                int i25 = iM8076f - iMo849H3;
                l36 l36Var2 = l36VarMo30s3;
                k36.m5998j(k36Var, l36Var2, i24, i25 - j15.m5435C((1.0f - f) * l36Var2.f19044j));
                return dc9.f5870a;
            }
        });
    }
}
