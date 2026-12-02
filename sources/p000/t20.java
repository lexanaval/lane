package p000;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t20 {

    /* JADX INFO: renamed from: a */
    public static final long f33261a = jo7.m5801h(4279505940L);

    /* JADX INFO: renamed from: b */
    public static final long f33262b = bc1.m1005c(0.07f, bc1.f2451e);

    /* JADX INFO: renamed from: c */
    public static final List f33263c = zl5.m13005E(new pe8(jo7.m5801h(4282466625L), 4557642823963624079L, 0.86f, 0.83f, 0.25f), new pe8(jo7.m5801h(4281611316L), 4483423504138292429L, 0.78f, 0.55f, 0.1f));

    /* JADX INFO: renamed from: a */
    public static final void m10048a(String str, k93 k93Var, int i) {
        C0239gd c0239gd;
        hj7 hj7VarM6095u;
        k93Var.m6067d0(-1751047892);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        byte b = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            if (str == null || nl8.m7654p0(str)) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    c0239gd = new C0239gd(str, i, b);
                }
            } else {
                pw8.m8565b(str, ni0.m7533T(lb5.f19503i, 0.0f, 4.0f, 0.0f, 2.0f, 5), jo7.m5801h(4294929009L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 2, 0, null, null, k93Var, (i2 & 14) | 25008, 24576, 245608);
            }
            hj7VarM6095u.f12920d = c0239gd;
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            c0239gd = new C0239gd(str, i, (byte) 2);
            hj7VarM6095u.f12920d = c0239gd;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10049b(final String str, final pr3 pr3Var, final w73 w73Var, boolean z, boolean z2, k93 k93Var, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        final boolean z5;
        final boolean z6;
        lb5 lb5Var;
        int i5;
        long j;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1974412208);
        int i6 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(pr3Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 = i6 | 3072;
            z3 = z;
        } else {
            z3 = z;
            i3 = i6 | (k93Var2.m6072g(z3) ? 2048 : 1024);
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i4 = i3 | 24576;
            z4 = z2;
        } else {
            z4 = z2;
            i4 = i3 | (k93Var2.m6072g(z4) ? 16384 : 8192);
        }
        int i9 = i4;
        if (k93Var2.m6053T(i9 & 1, (i9 & 9363) != 9362)) {
            if (i7 != 0) {
                z3 = true;
            }
            boolean z7 = i8 != 0 ? false : z4;
            long jM5801h = (z3 || z7) ? bc1.f2451e : jo7.m5801h(4287401100L);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM2498q = ds7.m2498q(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 49.0f), z3, null, new tr7(0), w73Var, 10);
            boolean z8 = z3;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z9 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z9) {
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
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 24.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7970n);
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
            if (z7) {
                k93Var2.m6065c0(908519178);
                lb5Var = lb5Var2;
                i5 = 14;
                la7.m6675a(ob8.m7970n(lb5Var2, 17.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                k93Var2.m6090p(false);
                j = jM5801h;
            } else {
                lb5Var = lb5Var2;
                i5 = 14;
                k93Var2.m6065c0(908730505);
                lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), jM5801h, k93Var2, ((i9 >> 3) & 14) | 432, 0);
                j = jM5801h;
                k93Var2.m6090p(false);
            }
            ov6.m8195w(k93Var2, true, lb5Var, 12.0f, k93Var2);
            pw8.m8565b(str, null, j, qu4.m8959o(i5), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i9 & 14) | 24576, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            z5 = z7;
            z6 = z8;
        } else {
            k93Var2.m6056W();
            z5 = z4;
            z6 = z3;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, pr3Var, w73Var, z6, z5, i, i2) { // from class: s20

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f31448i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ pr3 f31449j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f31450k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f31451l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f31452m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ byte f31453n;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f31453n = i2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    t20.m10049b(this.f31448i, this.f31449j, this.f31450k, this.f31451l, this.f31452m, (k93) obj, iM4828F, this.f31453n);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m10050c(final fb4 fb4Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final y73 y73Var, final Boolean bool, final String str, final String str2, final boolean z5, final String str3, final w73 w73Var4, final w73 w73Var5, final long j, k93 k93Var, final int i) {
        int i2;
        boolean z6;
        boolean z7;
        boolean z8;
        fb4Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        y73Var.getClass();
        k93Var.m6067d0(1076913653);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(fb4Var) : k93Var.m6074h(fb4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z6 = z2;
            i2 |= k93Var.m6072g(z6) ? 256 : 128;
        } else {
            z6 = z2;
        }
        if ((i & 3072) == 0) {
            z7 = z3;
            i2 |= k93Var.m6072g(z7) ? 2048 : 1024;
        } else {
            z7 = z3;
        }
        if ((i & 24576) == 0) {
            z8 = z4;
            i2 |= k93Var.m6072g(z8) ? 16384 : 8192;
        } else {
            z8 = z4;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= k93Var.m6070f(bool) ? 536870912 : 268435456;
        }
        int i3 = i2;
        int i4 = (k93Var.m6070f(str) ? (char) 4 : (char) 2) | (k93Var.m6070f(str2) ? ' ' : (char) 16) | (k93Var.m6072g(z5) ? 256 : 128) | (k93Var.m6070f(str3) ? 2048 : 1024) | (k93Var.m6074h(w73Var4) ? (char) 16384 : (char) 8192) | (k93Var.m6074h(w73Var5) ? (char) 0 : (char) 0) | (k93Var.m6068e(j) ? (char) 0 : (char) 0);
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 599187) == 599186) ? false : true)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = Long.valueOf(j);
                k93Var.m6083l0(objM6051Q);
            }
            long jLongValue = ((Number) objM6051Q).longValue();
            boolean z9 = k93Var.m6078j(gd4.f10933b) != null;
            Long lValueOf = Long.valueOf(j);
            Boolean boolValueOf = Boolean.valueOf(z9);
            boolean z10 = z9;
            boolean zM6072g = k93Var.m6072g(z9) | ((i4 & 3670016) == 1048576) | k93Var.m6070f(bz0VarM5341K) | ((i3 & 458752) == 131072);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6072g || objM6051Q2 == obj) {
                objM6051Q2 = new C0081c4(z10, j, jLongValue, bz0VarM5341K, w73Var, (nn1) null);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7558l(lValueOf, boolValueOf, (m83) objM6051Q2, k93Var);
            final boolean z11 = z7;
            final boolean z12 = z8;
            final boolean z13 = z6;
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), f33261a, 0L, bc1.m1005c(0.78f, bc1.f2448b), null, new C0938z9((byte) 15), null, e72.m2831y(-433832351, new n83() { // from class: p20
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r14v10 */
                /* JADX WARN: Type inference failed for: r14v12 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    String upperCase;
                    int i5;
                    String strM2880a;
                    pr3 pr3VarM57k;
                    String strM2880a2;
                    pr3 pr3VarM6145s;
                    k93 k93Var2 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yc1) obj2).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM7533T = ni0.m7533T(j15.m5470z(ni0.m7531R(ld0.m6747Q(k15.m5965v(ob8.m7962f(lb5Var, 1.0f), t20.f33261a, t20.f33263c, null, 12), ld0.m6740H(k93Var2), false, 14), 36.0f, 0.0f, 2)), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        boolean z14 = k93Var2.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z14) {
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
                        ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 24.0f, 0.0f, 24.0f, 5);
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
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
                        long j2 = bc1.f2451e;
                        long jM1005c = bc1.m1005c(0.5f, j2);
                        nk3 nk3Var = e65.f7205r;
                        qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var), k93Var2, 0);
                        k93Var2.m6090p(true);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 50.0f);
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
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
                        ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 50.0f), ot7.f26218a), jo7.m5801h(4280953386L), nk3Var);
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                        int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l4 = k93Var2.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                        fb4 fb4Var2 = fb4Var;
                        Character chM7648j0 = nl8.m7648j0(fb4Var2.f9150a);
                        if (chM7648j0 != null) {
                            String strValueOf = String.valueOf(chM7648j0.charValue());
                            strValueOf.getClass();
                            upperCase = strValueOf.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        } else {
                            upperCase = "?";
                        }
                        pw8.m8565b(upperCase, null, j2, qu4.m8959o(21), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                        k93 k93Var3 = k93Var2;
                        if (nl8.m7654p0(fb4Var2.f9155f)) {
                            k93Var3.m6065c0(-575637247);
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(-575919502);
                            l14.m6457d(fb4Var2.f9155f, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var3, 12583344, 0, 8056);
                            k93Var3 = k93Var3;
                            k93Var3.m6090p(false);
                        }
                        ov6.m8195w(k93Var3, true, lb5Var, 16.0f, k93Var3);
                        k93 k93Var4 = k93Var3;
                        pw8.m8565b(fb4Var2.f9150a, new if4(1.0f, true), j2, qu4.m8959o(18), null, null, cp4.m1996C(k93Var3), 0L, null, new ir8(5), 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 240488);
                        ov6.m8170A(k93Var4, true, lb5Var, 20.0f, k93Var4);
                        qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 1.0f), t20.f33262b, nk3Var), k93Var4, 6);
                        xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 10.0f));
                        if (z) {
                            k93Var4.m6065c0(2070643442);
                            i5 = 0;
                            strM2880a = ec4.m2880a((dl8) gj8.f11268i.getValue(), new Object[0], k93Var4);
                            k93Var4.m6090p(false);
                            pr3VarM57k = qp4.m8859r();
                        } else {
                            i5 = 0;
                            k93Var4.m6065c0(2070644880);
                            strM2880a = ec4.m2880a((dl8) xj8.f40480q0.getValue(), new Object[0], k93Var4);
                            k93Var4.m6090p(false);
                            pr3VarM57k = a25.m57k();
                        }
                        pr3 pr3Var = pr3VarM57k;
                        String str4 = strM2880a;
                        boolean z15 = z13;
                        t20.m10049b(str4, pr3Var, w73Var2, !z15, z15, k93Var4, 0, 0);
                        boolean z16 = z11;
                        Boolean bool2 = bool;
                        if (z16) {
                            k93Var4.m6065c0(2070657218);
                            strM2880a2 = ec4.m2880a((dl8) oj8.f25609H.getValue(), new Object[i5], k93Var4);
                            k93Var4.m6090p(i5);
                        } else if (z14.m12812k(bool2, Boolean.TRUE)) {
                            k93Var4.m6065c0(2070660363);
                            strM2880a2 = ec4.m2880a((dl8) ok8.f25732G.getValue(), new Object[i5], k93Var4);
                            k93Var4.m6090p(i5);
                        } else if (z14.m12812k(bool2, Boolean.FALSE)) {
                            k93Var4.m6065c0(2070663814);
                            strM2880a2 = ec4.m2880a((dl8) xj8.f40450b0.getValue(), new Object[i5], k93Var4);
                            k93Var4.m6090p(i5);
                        } else {
                            k93Var4.m6065c0(2070666628);
                            strM2880a2 = ec4.m2880a((dl8) ok8.f25740K.getValue(), new Object[i5], k93Var4);
                            k93Var4.m6090p(i5);
                        }
                        if (z14.m12812k(bool2, Boolean.TRUE)) {
                            pr3VarM6145s = a25.m57k();
                        } else if (z14.m12812k(bool2, Boolean.FALSE)) {
                            pr3VarM6145s = qp4.m8859r();
                        } else {
                            if (bool2 != null) {
                                fr2.m3615n();
                                return null;
                            }
                            pr3VarM6145s = ka5.m6145s();
                        }
                        boolean z17 = z12;
                        t20.m10049b(strM2880a2, pr3VarM6145s, w73Var3, (z16 || z17) ? i5 : 1, (z16 || z17) ? 1 : i5, k93Var4, 0, 0);
                        w73 w73Var6 = w73Var4;
                        bz0 bz0Var = bz0VarM5341K;
                        C0769up c0769up = ti1.f33974a;
                        if (w73Var6 == null) {
                            k93Var4.m6065c0(-233293318);
                            k93Var4.m6090p(i5);
                        } else {
                            k93Var4.m6065c0(-233293317);
                            String strM2880a3 = ec4.m2880a((dl8) gk8.f11397g0.getValue(), new Object[i5], k93Var4);
                            pr3 pr3VarM12764r = yy4.m12764r();
                            boolean zM6070f = k93Var4.m6070f(bz0Var) | k93Var4.m6070f(w73Var6);
                            Object objM6051Q3 = k93Var4.m6051Q();
                            if (zM6070f || objM6051Q3 == c0769up) {
                                objM6051Q3 = new r20(bz0Var, w73Var6, i5);
                                k93Var4.m6083l0(objM6051Q3);
                            }
                            t20.m10049b(strM2880a3, pr3VarM12764r, (w73) objM6051Q3, false, false, k93Var4, 0, 24);
                            k93Var4.m6090p(i5);
                        }
                        w73 w73Var7 = w73Var5;
                        if (w73Var7 == null) {
                            k93Var4.m6065c0(-232982233);
                            k93Var4.m6090p(i5);
                        } else {
                            k93Var4.m6065c0(-232982232);
                            String strM2880a4 = ec4.m2880a((dl8) ok8.f25766Z.getValue(), new Object[i5], k93Var4);
                            pr3 pr3VarM12505A = y95.m12505A();
                            boolean zM6070f2 = k93Var4.m6070f(bz0Var) | k93Var4.m6070f(w73Var7);
                            Object objM6051Q4 = k93Var4.m6051Q();
                            if (zM6070f2 || objM6051Q4 == c0769up) {
                                objM6051Q4 = new r20(bz0Var, w73Var7, (byte) 1);
                                k93Var4.m6083l0(objM6051Q4);
                            }
                            t20.m10049b(strM2880a4, pr3VarM12505A, (w73) objM6051Q4, false, false, k93Var4, 0, 24);
                            k93Var4.m6090p(i5);
                        }
                        String strM2880a5 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i5], k93Var4);
                        pr3 pr3VarM1999F = cp4.m1999F();
                        boolean z18 = z5;
                        boolean z19 = !z18;
                        y73 y73Var2 = y73Var;
                        boolean zM6070f3 = k93Var4.m6070f(y73Var2) | k93Var4.m6070f(bz0Var);
                        Object objM6051Q5 = k93Var4.m6051Q();
                        if (zM6070f3 || objM6051Q5 == c0769up) {
                            objM6051Q5 = new C0058bh(y73Var2, bz0Var, (byte) 9);
                            k93Var4.m6083l0(objM6051Q5);
                        }
                        t20.m10049b(strM2880a5, pr3VarM1999F, (w73) objM6051Q5, z19, z18, k93Var4, 0, 0);
                        t20.m10048a(str, k93Var4, i5);
                        t20.m10048a(str2, k93Var4, i5);
                        t20.m10048a(str3, k93Var4, i5);
                        k93Var4.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i3 >> 15) & 14) | 100663296, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: q20
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    t20.m10050c(fb4Var, z, z2, z3, z4, w73Var, w73Var2, w73Var3, y73Var, bool, str, str2, z5, str3, w73Var4, w73Var5, j, (k93) obj2, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }
}
