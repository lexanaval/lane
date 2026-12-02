package p000;

import java.util.List;

/* JADX INFO: renamed from: kb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0384kb {

    /* JADX INFO: renamed from: a */
    public static final long f17545a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final long f17546b = bc1.m1005c(0.065f, bc1.f2451e);

    /* JADX INFO: renamed from: a */
    public static final void m6157a(final String str, final pr3 pr3Var, final w73 w73Var, boolean z, String str2, String str3, long j, boolean z2, k93 k93Var, final int i, final int i2) {
        boolean z3;
        int i3;
        String str4;
        int i4;
        String str5;
        int i5;
        long j2;
        int i6;
        final boolean z4;
        final boolean z5;
        final String str6;
        final String str7;
        final long j3;
        ob5 ob5VarM2498q;
        lb5 lb5Var;
        long j4;
        String str8;
        lb5 lb5Var2;
        String str9;
        int i7;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1409471365);
        int i8 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(pr3Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        int i9 = i2 & 8;
        if (i9 != 0) {
            i3 = i8 | 3072;
            z3 = z;
        } else {
            z3 = z;
            i3 = i8 | (k93Var2.m6072g(z3) ? 2048 : 1024);
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i4 = i3 | 24576;
            str4 = str2;
        } else {
            str4 = str2;
            i4 = i3 | (k93Var2.m6070f(str4) ? 16384 : 8192);
        }
        int i11 = i2 & 32;
        if (i11 != 0) {
            i5 = i4 | 196608;
            str5 = str3;
        } else {
            str5 = str3;
            i5 = i4 | (k93Var2.m6070f(str5) ? 131072 : 65536);
        }
        int i12 = i2 & 64;
        if (i12 != 0) {
            i6 = i5 | 1572864;
            j2 = j;
        } else {
            j2 = j;
            i6 = i5 | (k93Var2.m6068e(j2) ? 1048576 : 524288);
        }
        int i13 = i2 & 128;
        if (i13 != 0) {
            i6 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i6 |= k93Var2.m6072g(z2) ? 8388608 : 4194304;
        }
        byte b = 1;
        byte b2 = 0;
        if (k93Var2.m6053T(i6 & 1, (i6 & 4793491) != 4793490)) {
            boolean z6 = i9 != 0 ? false : z3;
            String str10 = i10 != 0 ? null : str4;
            String str11 = i11 == 0 ? str5 : null;
            long j5 = i12 != 0 ? bc1.f2451e : j2;
            boolean z7 = i13 != 0 ? false : z2;
            lb5 lb5Var3 = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 49.0f);
            C0769up c0769up = ti1.f33974a;
            if (z7) {
                k93Var2.m6065c0(1587295379);
                boolean z8 = w73Var != null;
                tr7 tr7Var = new tr7(0);
                boolean z9 = (i6 & 896) == 256;
                Object objM6051Q = k93Var2.m6051Q();
                if (z9 || objM6051Q == c0769up) {
                    objM6051Q = new C0346jb(w73Var, b2);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5VarM2498q = qp4.m8834C(lb5Var3, 0.0f, z8, null, tr7Var, (w73) objM6051Q, 5);
                k93Var2.m6090p(false);
                lb5Var = lb5Var3;
            } else {
                k93Var2.m6065c0(1587298878);
                boolean z10 = w73Var != null;
                tr7 tr7Var2 = new tr7(0);
                boolean z11 = (i6 & 896) == 256;
                Object objM6051Q2 = k93Var2.m6051Q();
                if (z11 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new C0346jb(w73Var, b);
                    k93Var2.m6083l0(objM6051Q2);
                }
                ob5VarM2498q = ds7.m2498q(lb5Var3, z10, null, tr7Var2, (w73) objM6051Q2, 10);
                lb5Var = lb5Var3;
                k93Var2.m6090p(false);
            }
            ob5 ob5VarMo6714D = ob5VarM7964h.mo6714D(ob5VarM2498q);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z12 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z12) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 20.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            boolean z13 = z6;
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7970n);
            k93Var2.m6071f0();
            String str12 = str11;
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            if (z13) {
                k93Var2.m6065c0(-752668440);
                la7.m6675a(ob8.m7970n(lb5Var, 17.0f), j5, 2.0f, 0L, 0, 0.0f, k93Var, ((i6 >> 15) & 112) | 390, 56);
                j4 = j5;
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
                str8 = str12;
                lb5Var2 = lb5Var;
                str9 = str10;
                i7 = 14;
            } else {
                j4 = j5;
                lb5 lb5Var4 = lb5Var;
                if (str10 == null || nl8.m7654p0(str10)) {
                    str8 = str12;
                    lb5Var2 = lb5Var4;
                    str9 = str10;
                    i7 = 14;
                    k93Var2.m6065c0(-752172192);
                    lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var2, 20.0f), j4, k93Var2, ((i6 >> 3) & 14) | 432 | ((i6 >> 9) & 7168), 0);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-752443659);
                    int i14 = i6 >> 12;
                    int i15 = (i14 & 14) | 12582912 | (i14 & 112);
                    String str13 = str10;
                    lb5Var2 = lb5Var4;
                    i7 = 14;
                    l14.m6457d(str13, str12, e72.m2814h(ob8.m7960d(lb5Var4, 1.0f), ot7.f26218a), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, i15, 0, 8056);
                    str9 = str13;
                    str8 = str12;
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                }
            }
            ov6.m8195w(k93Var2, true, lb5Var2, 12.0f, k93Var2);
            long j6 = j4;
            k93 k93Var3 = k93Var2;
            pw8.m8565b(str, null, j6, qu4.m8959o(i7), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var3, (i6 & 14) | 24576 | ((i6 >> 12) & 896), 24960, 241514);
            k93Var3.m6090p(true);
            j3 = j6;
            z4 = z7;
            z5 = z13;
            str6 = str9;
            str7 = str8;
        } else {
            k93Var2.m6056W();
            z4 = z2;
            z5 = z3;
            str6 = str4;
            str7 = str5;
            j3 = j2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: eb
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC0384kb.m6157a(str, pr3Var, w73Var, z5, str6, str7, j3, z4, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6158b(final String str, final String str2, final bc1 bc1Var, final boolean z, final boolean z2, final String str3, final String str4, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final String str5, final boolean z3, final boolean z4, k93 k93Var, final int i, final int i2) {
        int i3;
        String str6;
        boolean z5;
        int i4;
        str.getClass();
        str2.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-485985849);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str6 = str2;
            i3 |= k93Var.m6070f(str6) ? 32 : 16;
        } else {
            str6 = str2;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(bc1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z5 = z;
            i3 |= k93Var.m6072g(z5) ? 2048 : 1024;
        } else {
            z5 = z;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6072g(z2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var.m6070f(str3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var.m6070f(str4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6074h(w73Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var.m6074h(w73Var3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var.m6074h(w73Var4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6074h(w73Var5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6070f(str5) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6072g(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= k93Var.m6072g(z4) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean z6 = (i3 & 896) == 256;
            Object objM6051Q = k93Var.m6051Q();
            if (z6 || objM6051Q == ti1.f33974a) {
                objM6051Q = zl5.m13004D(new pe8(bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4281545523L), 4555481098203902771L, 0.94f, 0.63f, 0.22f));
                k93Var.m6083l0(objM6051Q);
            }
            final List list = (List) objM6051Q;
            final String str7 = str6;
            final boolean z7 = z5;
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), f17545a, 0L, bc1.m1005c(0.78f, bc1.f2448b), null, new C0938z9((byte) 2), null, e72.m2831y(1409024475, new n83() { // from class: fb
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v10 */
                /* JADX WARN: Type inference failed for: r0v8 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    int i5;
                    nk3 nk3Var;
                    String strM2880a;
                    pr3 pr3VarM12787A;
                    lb5 lb5Var;
                    C0200fb c0200fb;
                    String strM2880a2;
                    pr3 pr3VarM2463E;
                    w73 w73Var6;
                    C0769up c0769up;
                    w73 w73Var7;
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarM7533T = ni0.m7533T(j15.m5470z(ld0.m6747Q(k15.m5965v(ob8.m7962f(lb5Var2, 1.0f), AbstractC0384kb.f17545a, list, null, 12), ld0.m6740H(k93Var2), false, 14)), 24.0f, 0.0f, 24.0f, 32.0f, 2);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        boolean z8 = k93Var2.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z8) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                        tt4.m10369D(k93Var2);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                        ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 24.0f, 0.0f, 24.0f, 5);
                        mx0 mx0Var = fv7.f10109n;
                        s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T2);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var2, 36.0f, 4.0f), ot7.m8136b(2.0f));
                        long j = bc1.f2451e;
                        long jM1005c = bc1.m1005c(0.5f, j);
                        nk3 nk3Var2 = e65.f7205r;
                        qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var2), k93Var2, 0);
                        k93Var2.m6090p(true);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 52.0f);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                        int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l3 = k93Var2.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7964h);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                        pw8.m8565b(str, new if4(1.0f, true), j, qu4.m8959o(18), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var2, 24960, 24960, 241512);
                        long jM5801h = j;
                        k93 k93Var3 = k93Var2;
                        ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 52.0f), ot7.m8136b(12.0f)), jo7.m5801h(4280558628L), nk3Var2);
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                        int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l4 = k93Var3.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
                        tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var3, qh1Var3, k93Var3);
                        tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P4);
                        String str8 = str7;
                        if (nl8.m7654p0(str8)) {
                            i5 = 0;
                            nk3Var = nk3Var2;
                            k93Var3.m6065c0(1627455463);
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(1627180896);
                            i5 = 0;
                            nk3Var = nk3Var2;
                            l14.m6457d(str8, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var3, 12583344, 0, 8056);
                            k93Var3 = k93Var3;
                            k93Var3.m6090p(false);
                        }
                        xo4.m12268c(k93Var3, ov6.m8179g(k93Var3, true, true, lb5Var2, 20.0f));
                        qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 1.0f), AbstractC0384kb.f17546b, nk3Var), k93Var3, 6);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var2, 8.0f));
                        if (z7) {
                            k93Var3.m6065c0(2092516003);
                            strM2880a = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i5], k93Var3);
                            k93Var3.m6090p(i5);
                            pr3VarM12787A = C0863x8.m11936K();
                        } else {
                            k93Var3.m6065c0(2092517790);
                            strM2880a = ec4.m2880a((dl8) cj8.f4500v.getValue(), new Object[i5], k93Var3);
                            k93Var3.m6090p(i5);
                            pr3VarM12787A = z14.m12787A();
                        }
                        boolean z9 = z2;
                        w73 w73Var8 = null;
                        AbstractC0384kb.m6157a(strM2880a, pr3VarM12787A, z9 ? null : w73Var2, z9, null, null, 0L, false, k93Var3, 0, 240);
                        String str9 = str5;
                        if (str9 == null || nl8.m7654p0(str9)) {
                            lb5Var = lb5Var2;
                            c0200fb = this;
                            k93Var3.m6065c0(444193393);
                            k93Var3.m6090p(i5);
                        } else {
                            k93Var3.m6065c0(443882556);
                            c0200fb = this;
                            k93 k93Var4 = k93Var3;
                            lb5Var = lb5Var2;
                            pw8.m8565b(str9, ni0.m7533T(lb5Var2, 32.0f, 0.0f, 0.0f, 6.0f, 6), jo7.m5801h(4294932346L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 2, 0, null, null, k93Var4, 25008, 24576, 245608);
                            k93Var3 = k93Var4;
                            k93Var3.m6090p(i5);
                        }
                        boolean z10 = z3;
                        if (z10) {
                            k93Var3.m6065c0(2092541352);
                            strM2880a2 = ec4.m2880a((dl8) ok8.f25771c.getValue(), new Object[i5], k93Var3);
                            k93Var3.m6090p(i5);
                            pr3VarM2463E = e72.m2820n();
                        } else {
                            k93Var3.m6065c0(2092543288);
                            strM2880a2 = ec4.m2880a((dl8) tj8.f34130d0.getValue(), new Object[i5], k93Var3);
                            k93Var3.m6090p(i5);
                            pr3VarM2463E = ds7.m2463E();
                        }
                        w73 w73Var9 = w73Var3;
                        bz0 bz0Var = bz0VarM5341K;
                        w73 w73Var10 = w73Var;
                        C0769up c0769up2 = ti1.f33974a;
                        if (w73Var9 == null) {
                            k93Var3.m6065c0(444516567);
                            k93Var3.m6090p(i5);
                            w73Var6 = null;
                        } else {
                            k93Var3.m6065c0(444516568);
                            boolean zM6070f = k93Var3.m6070f(bz0Var) | k93Var3.m6070f(w73Var10) | k93Var3.m6070f(w73Var9);
                            Object objM6051Q2 = k93Var3.m6051Q();
                            if (zM6070f || objM6051Q2 == c0769up2) {
                                objM6051Q2 = new C0274hb(w73Var9, bz0Var, w73Var10, (byte) i5);
                                k93Var3.m6083l0(objM6051Q2);
                            }
                            w73Var6 = (w73) objM6051Q2;
                            k93Var3.m6090p(i5);
                        }
                        if (z10) {
                            jM5801h = jo7.m5801h(4294927723L);
                        }
                        AbstractC0384kb.m6157a(strM2880a2, pr3VarM2463E, w73Var6, z4, null, null, jM5801h, true, k93Var3, 12582912, 48);
                        String strM2880a3 = ec4.m2880a((dl8) bk8.f2871k.getValue(), new Object[i5], k93Var3);
                        pr3 pr3VarM3344l = f95.m3344l();
                        w73 w73Var11 = w73Var4;
                        if (w73Var11 == null) {
                            k93Var3.m6065c0(445001655);
                            k93Var3.m6090p(i5);
                            w73Var7 = null;
                            c0769up = c0769up2;
                        } else {
                            k93Var3.m6065c0(445001656);
                            boolean zM6070f2 = k93Var3.m6070f(bz0Var) | k93Var3.m6070f(w73Var10) | k93Var3.m6070f(w73Var11);
                            Object objM6051Q3 = k93Var3.m6051Q();
                            if (zM6070f2) {
                                c0769up = c0769up2;
                            } else {
                                c0769up = c0769up2;
                                if (objM6051Q3 == c0769up) {
                                }
                                k93Var3.m6090p(i5);
                                w73Var7 = (w73) objM6051Q3;
                            }
                            objM6051Q3 = new C0274hb(w73Var11, bz0Var, w73Var10, (byte) 1);
                            k93Var3.m6083l0(objM6051Q3);
                            k93Var3.m6090p(i5);
                            w73Var7 = (w73) objM6051Q3;
                        }
                        C0769up c0769up3 = c0769up;
                        AbstractC0384kb.m6157a(strM2880a3, pr3VarM3344l, w73Var7, false, str4, str3, 0L, false, k93Var3, 0, 200);
                        String strM2880a4 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i5], k93Var3);
                        pr3 pr3VarM1999F = cp4.m1999F();
                        w73 w73Var12 = w73Var5;
                        if (w73Var12 == null) {
                            k93Var3.m6065c0(445210967);
                        } else {
                            k93Var3.m6065c0(445210968);
                            boolean zM6070f3 = k93Var3.m6070f(bz0Var) | k93Var3.m6070f(w73Var10) | k93Var3.m6070f(w73Var12);
                            Object objM6051Q4 = k93Var3.m6051Q();
                            if (zM6070f3 || objM6051Q4 == c0769up3) {
                                objM6051Q4 = new C0274hb(w73Var12, bz0Var, w73Var10, (byte) 2);
                                k93Var3.m6083l0(objM6051Q4);
                            }
                            w73Var8 = (w73) objM6051Q4;
                        }
                        k93Var3.m6090p(i5);
                        AbstractC0384kb.m6157a(strM2880a4, pr3VarM1999F, w73Var8, false, null, null, 0L, false, k93Var3, 0, 248);
                        wv8.m11689h(lb5Var, 24.0f, k93Var3, true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i3 >> 21) & 14) | 100663296, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: gb
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    AbstractC0384kb.m6158b(str, str2, bc1Var, z, z2, str3, str4, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, str5, z3, z4, (k93) obj, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }
}
