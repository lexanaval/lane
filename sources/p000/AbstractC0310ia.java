package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ia */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0310ia {

    /* JADX INFO: renamed from: a */
    public static final long f14118a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f14119b = jo7.m5801h(4287137928L);

    /* JADX INFO: renamed from: c */
    public static final List f14120c = zl5.m13004D(new pe8(jo7.m5801h(4291017641L), 4541069575953464689L, 0.8f, 0.8f, 0.48f));

    /* JADX INFO: renamed from: a */
    public static final void m4921a(C0716t9 c0716t9, boolean z, w73 w73Var, k93 k93Var, int i) {
        boolean z2;
        boolean z3;
        lb5 lb5Var;
        dc4 dc4Var;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        boolean z4;
        mx0 mx0Var;
        long j;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(2053666931);
        int i2 = i | (k93Var2.m6070f(c0716t9) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 64.0f);
            boolean z5 = c0716t9.f33566e;
            boolean z6 = c0716t9.f33565d;
            boolean z7 = c0716t9.f33567f;
            boolean z8 = z7 && !z;
            tr7 tr7Var = new tr7(1);
            boolean z9 = (i2 & 896) == 256;
            Object objM6051Q = k93Var2.m6051Q();
            if (z9 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0790v9(w73Var, (byte) 0);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM11844M = C0860x5.m11844M(ob5VarM7964h, z5, z8, tr7Var, (y73) objM6051Q);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11844M);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z10 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z10) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var2, cu7VarM628a);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 44.0f), ot7.m8136b(10.0f)), jo7.m5801h(4280295456L), e65.f7205r);
            if (z6) {
                ob5VarM11969p = k15.m5965v(ob5VarM11969p, jo7.m5801h(4279769367L), f14120c, null, 12);
            }
            mx0 mx0Var2 = fv7.f10109n;
            s15 s15VarM9036c = qz0.m9036c(mx0Var2, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var7, k93Var2);
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P2);
            long j2 = f14119b;
            if (z6) {
                k93Var2.m6065c0(-1700681635);
                z3 = z7;
                z2 = z5;
                lb5Var = lb5Var2;
                lq3.m6935a(yb4.m12590t(), null, ob8.m7970n(lb5Var2, 20.0f), bc1.f2451e, k93Var2, 3504, 0);
                k93Var2.m6090p(false);
                j = j2;
                z4 = false;
                dc4Var = dc4Var2;
                mx0Var = mx0Var2;
                qh1Var = qh1Var8;
                qh1Var2 = qh1Var6;
                qh1Var3 = qh1Var7;
                qh1Var4 = qh1Var5;
            } else {
                z2 = z5;
                z3 = z7;
                lb5Var = lb5Var2;
                if (nl8.m7654p0(c0716t9.f33564c)) {
                    dc4Var = dc4Var2;
                    qh1Var = qh1Var8;
                    qh1Var2 = qh1Var6;
                    qh1Var3 = qh1Var7;
                    qh1Var4 = qh1Var5;
                    z4 = false;
                    mx0Var = mx0Var2;
                    k93Var2.m6065c0(-1700132005);
                    lq3.m6935a(yy4.m12763q(), null, ob8.m7970n(lb5Var, 22.0f), j2, k93Var2, 3504, 0);
                    j = j2;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-1700394730);
                    qh1Var4 = qh1Var5;
                    dc4Var = dc4Var2;
                    qh1Var = qh1Var8;
                    qh1Var2 = qh1Var6;
                    qh1Var3 = qh1Var7;
                    mx0Var = mx0Var2;
                    z4 = false;
                    l14.m6457d(c0716t9.f33564c, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                    j = j2;
                }
            }
            ov6.m8195w(k93Var2, true, lb5Var, 14.0f, k93Var2);
            pw8.m8565b(c0716t9.f33563b, new if4(1.0f, true), z3 ? bc1.f2451e : j, qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24576, 24960, 241512);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
            ob5 ob5VarM6292o = kg3.m6292o(e72.m2814h(ob8.m7970n(lb5Var, 20.0f), ot7.m8136b(2.0f)), 2.0f, z2 ? bc1.f2451e : j, ot7.m8136b(2.0f));
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, z4);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM6292o);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
            if (z2) {
                k93Var2.m6065c0(-1892994443);
                lq3.m6935a(dz0.m2641V(), null, ob8.m7970n(lb5Var, 16.0f), bc1.f2451e, k93Var2, 3504, 0);
                k93Var2.m6090p(z4);
            } else {
                k93Var2.m6065c0(-1892770096);
                k93Var2.m6090p(z4);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9((Object) c0716t9, z, (i83) w73Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4922b(final ArrayList arrayList, final boolean z, final boolean z2, final String str, final w73 w73Var, w73 w73Var2, final y73 y73Var, final w73 w73Var3, final dl8 dl8Var, final boolean z3, k93 k93Var, int i) {
        int i2;
        byte b;
        Object c0162ea;
        Boolean bool;
        int i3;
        ef5 ef5Var;
        int i4;
        byte b2;
        w73Var.getClass();
        w73Var2.getClass();
        y73Var.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-751700040);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(arrayList) : k93Var.m6074h(arrayList) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var.m6070f(dl8Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= k93Var.m6072g(z3) ? 536870912 : 268435456;
        }
        if (k93Var.m6053T(i2 & 1, (306783379 & i2) != 306783378)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(z2 && !z3), k93Var);
            int i5 = (i2 >> 15) & 14;
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var2, k93Var);
            boolean zM6070f = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                b = 0;
                objM6051Q = new C0864x9(ef5VarM4851u, b);
                k93Var.m6083l0(objM6051Q);
            } else {
                b = 0;
            }
            c98 c98VarM4224C = gp4.m4224C((y73) objM6051Q, k93Var, 6, b);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, b);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i6 = i2 & 1879048192;
            boolean zM6070f2 = (i6 == 536870912) | k93Var.m6070f(bz0VarM5341K) | k93Var.m6070f(ef5VarM4851u2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                bool = boolValueOf;
                i3 = i6;
                ef5Var = ef5VarM4851u;
                i4 = 536870912;
                c0162ea = new C0162ea(z3, bz0VarM5341K, ef5VarM4851u2, null, (byte) 0);
                k93Var.m6083l0(c0162ea);
            } else {
                i3 = i6;
                bool = boolValueOf;
                i4 = 536870912;
                c0162ea = objM6051Q2;
                ef5Var = ef5VarM4851u;
            }
            ni0.m7556k((m83) c0162ea, k93Var, bool);
            final boolean z4 = (z2 || z3 || bz0VarM5341K.m1382b()) ? false : true;
            final boolean z5 = !z && z4 && (!arrayList.isEmpty() || z14.m12812k(dl8Var, (dl8) tk8.f34257R0.getValue()));
            mt7 mt7VarM8137c = ot7.m8137c(32.0f, 32.0f, 12);
            long jM1005c = bc1.m1005c(0.78f, bc1.f2448b);
            boolean zM6070f3 = k93Var.m6070f(ef5Var) | (i3 == i4);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                b2 = 0;
                objM6051Q3 = new C0901y9(z3, ef5Var, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            } else {
                b2 = 0;
            }
            final ef5 ef5Var2 = ef5Var;
            iz1.m5362i(w73Var2, c98VarM4224C, bz0VarM5341K, null, (w73) objM6051Q3, 0.0f, false, mt7VarM8137c, f14118a, 0L, jM1005c, null, new C0938z9(b2), null, e72.m2831y(-11407836, new n83() { // from class: aa
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v12 */
                /* JADX WARN: Type inference failed for: r1v13 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    qh1 qh1Var;
                    qh1 qh1Var2;
                    qh1 qh1Var3;
                    qh1 qh1Var4;
                    dc4 dc4Var;
                    boolean z6;
                    k93 k93Var2;
                    lb5 lb5Var;
                    float f;
                    k93 k93Var3;
                    int i7;
                    lb5 lb5Var2;
                    k93 k93Var4;
                    dc4 dc4Var2;
                    k93 k93Var5 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yc1) obj2).getClass();
                    if (k93Var5.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lb5 lb5Var3 = lb5.f19503i;
                        ob5 ob5VarM7531R = ni0.m7531R(j15.m5470z(ob8.m7962f(lb5Var3, 1.0f)), 24.0f, 0.0f, 2);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var5, 0);
                        int iHashCode = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l = k93Var5.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                        ni1.f23866d.getClass();
                        k93Var5.m6071f0();
                        boolean z7 = k93Var5.f17469S;
                        dc4 dc4Var3 = te4.f33812a0;
                        if (z7) {
                            k93Var5.m6080k(dc4Var3);
                        } else {
                            k93Var5.m6089o0();
                        }
                        qh1 qh1Var5 = fv7.f10075F;
                        tt4.m10372G(qh1Var5, k93Var5, xc1VarM11457a);
                        qh1 qh1Var6 = fv7.f10074E;
                        tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var7 = fv7.f10076G;
                        tt4.m10372G(qh1Var7, k93Var5, numValueOf);
                        tt4.m10369D(k93Var5);
                        qh1 qh1Var8 = fv7.f10073D;
                        tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P);
                        ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var3, 1.0f), 0.0f, 18.0f, 0.0f, 26.0f, 5);
                        mx0 mx0Var = fv7.f10109n;
                        s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                        int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l2 = k93Var5.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7533T);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(dc4Var3);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var5, k93Var5, s15VarM9036c);
                        tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var5, qh1Var7, k93Var5);
                        tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P2);
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var3, 36.0f, 4.0f), ot7.m8136b(2.0f));
                        long j = bc1.f2451e;
                        long jM1005c2 = bc1.m1005c(0.5f, j);
                        nk3 nk3Var = e65.f7205r;
                        qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c2, nk3Var), k93Var5, 0);
                        k93Var5.m6090p(true);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 42.0f);
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var5, 48);
                        int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l3 = k93Var5.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM7964h);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(dc4Var3);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var5, k93Var5, cu7VarM628a);
                        tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var5, qh1Var7, k93Var5);
                        tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P3);
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var3, 42.0f);
                        String strM5641b = jd4.m5641b(mc4.f21653e0, new Object[0]);
                        tr7 tr7Var = new tr7(0);
                        ef5 ef5Var3 = ef5Var2;
                        boolean zM6070f4 = k93Var5.m6070f(ef5Var3);
                        boolean z8 = z3;
                        boolean zM6072g = zM6070f4 | k93Var5.m6072g(z8);
                        bz0 bz0Var = bz0VarM5341K;
                        boolean zM6070f5 = zM6072g | k93Var5.m6070f(bz0Var);
                        w73 w73Var4 = w73Var;
                        boolean zM6070f6 = zM6070f5 | k93Var5.m6070f(w73Var4);
                        Object objM6051Q4 = k93Var5.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (zM6070f6 || objM6051Q4 == c0769up) {
                            objM6051Q4 = new C0087ca(z8, bz0Var, w73Var4, ef5Var3, (byte) 0);
                            k93Var5.m6083l0(objM6051Q4);
                        }
                        w73 w73Var5 = (w73) objM6051Q4;
                        boolean z9 = z4;
                        ob5 ob5VarM2498q = ds7.m2498q(ob5VarM7970n, z9, strM5641b, tr7Var, w73Var5, 8);
                        s15 s15VarM9036c2 = qz0.m9036c(fv7.f10108m, false);
                        int iHashCode4 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l4 = k93Var5.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var5, ob5VarM2498q);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(dc4Var3);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var5, k93Var5, s15VarM9036c2);
                        tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var5, qh1Var7, k93Var5);
                        tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P4);
                        mx0 mx0Var2 = mx0Var;
                        lq3.m6935a(b04.m787y(), null, ob8.m7970n(lb5Var3, 22.0f), j, k93Var5, 3504, 0);
                        k93Var5.m6090p(true);
                        pw8.m8565b(ec4.m2880a((dl8) cj8.f4498u.getValue(), new Object[0], k93Var5), null, j, qu4.m8959o(22), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var5, 24960, 24960, 241514);
                        ov6.m8170A(k93Var5, true, lb5Var3, 14.0f, k93Var5);
                        if (z) {
                            k93Var5.m6065c0(394285843);
                            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 200.0f);
                            s15 s15VarM9036c3 = qz0.m9036c(mx0Var2, false);
                            int iHashCode5 = Long.hashCode(k93Var5.f17470T);
                            n16 n16VarM6082l5 = k93Var5.m6082l();
                            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var5, ob5VarM7964h2);
                            k93Var5.m6071f0();
                            if (k93Var5.f17469S) {
                                dc4Var2 = dc4Var3;
                                k93Var5.m6080k(dc4Var2);
                            } else {
                                dc4Var2 = dc4Var3;
                                k93Var5.m6089o0();
                            }
                            tt4.m10372G(qh1Var5, k93Var5, s15VarM9036c3);
                            tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l5);
                            ml1.m7232t(iHashCode5, k93Var5, qh1Var7, k93Var5);
                            tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P5);
                            qh1Var2 = qh1Var6;
                            qh1Var4 = qh1Var8;
                            mx0Var2 = mx0Var2;
                            k93Var2 = k93Var5;
                            dc4Var = dc4Var2;
                            qh1Var3 = qh1Var7;
                            qh1Var = qh1Var5;
                            la7.m6675a(ob8.m7970n(lb5Var3, 24.0f), j, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                            k93Var2.m6090p(true);
                            k93Var2.m6090p(false);
                            z6 = false;
                        } else {
                            qh1Var = qh1Var5;
                            qh1Var2 = qh1Var6;
                            qh1Var3 = qh1Var7;
                            qh1Var4 = qh1Var8;
                            dc4Var = dc4Var3;
                            byte b3 = 0;
                            k93Var5.m6065c0(394709923);
                            ob5 ob5VarM7962f = ob8.m7962f(lb5Var3, 1.0f);
                            ArrayList arrayList2 = arrayList;
                            int size = arrayList2.size() * 68;
                            if (size > 392) {
                                size = 392;
                            }
                            ob5 ob5VarM7964h3 = ob8.m7964h(ob5VarM7962f, size);
                            C0964zz c0964zz = new C0964zz(4.0f, true, new fr2((byte) 3));
                            boolean zM6074h = k93Var5.m6074h(arrayList2) | k93Var5.m6072g(z9);
                            y73 y73Var2 = y73Var;
                            boolean zM6070f7 = zM6074h | k93Var5.m6070f(y73Var2);
                            Object objM6051Q5 = k93Var5.m6051Q();
                            if (zM6070f7 || objM6051Q5 == c0769up) {
                                objM6051Q5 = new C0753u9(arrayList2, z9, y73Var2, b3);
                                k93Var5.m6083l0(objM6051Q5);
                            }
                            z6 = false;
                            zl5.m13026e(ob5VarM7964h3, null, null, c0964zz, null, null, false, null, (y73) objM6051Q5, k93Var5, 24576, 494);
                            k93Var2 = k93Var5;
                            k93Var2.m6090p(false);
                        }
                        String str2 = str;
                        if (str2 != null) {
                            k93Var2.m6065c0(395307479);
                            long jM5801h = jo7.m5801h(4294091426L);
                            k93 k93Var6 = k93Var2;
                            q03 q03VarM1997D = cp4.m1997D(k93Var6);
                            long jM8959o = qu4.m8959o(12);
                            ob5 ob5VarM7533T2 = ni0.m7533T(lb5Var3, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            lb5Var = lb5Var3;
                            boolean z10 = z6;
                            f = 1.0f;
                            pw8.m8565b(str2, ob5VarM7533T2, jM5801h, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var6, 25008, 0, 261992);
                            k93 k93Var7 = k93Var6;
                            k93Var7.m6090p(z10);
                            i7 = z10;
                            k93Var3 = k93Var7;
                        } else {
                            lb5Var = lb5Var3;
                            k93 k93Var8 = k93Var2;
                            boolean z11 = z6;
                            f = 1.0f;
                            k93Var8.m6065c0(395564500);
                            k93Var8.m6090p(z11);
                            i7 = z11;
                            k93Var3 = k93Var8;
                        }
                        lb5 lb5Var4 = lb5Var;
                        ob5 ob5VarM2498q2 = ds7.m2498q(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ov6.m8180h(lb5Var4, 30.0f, k93Var3, lb5Var4, f), 56.0f), ot7.m8136b(20.0f)), j, nk3Var), z5, null, new tr7(i7), w73Var3, 10);
                        s15 s15VarM9036c4 = qz0.m9036c(mx0Var2, i7);
                        int iHashCode6 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l6 = k93Var3.m6082l();
                        ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM2498q2);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var3, s15VarM9036c4);
                        tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l6);
                        ml1.m7232t(iHashCode6, k93Var3, qh1Var3, k93Var3);
                        tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P6);
                        if (z2) {
                            k93Var3.m6065c0(887976295);
                            k93 k93Var9 = k93Var3;
                            la7.m6675a(ob8.m7970n(lb5Var4, 21.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var9, 438, 56);
                            k93 k93Var10 = k93Var9;
                            k93Var10.m6090p(i7);
                            lb5Var2 = lb5Var4;
                            k93Var4 = k93Var10;
                        } else {
                            k93Var3.m6065c0(888236137);
                            k93 k93Var11 = k93Var3;
                            lb5Var2 = lb5Var4;
                            pw8.m8565b(ec4.m2880a(dl8Var, new Object[i7], k93Var3), null, bc1.f2448b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var11, 24960, 0, 261994);
                            k93 k93Var12 = k93Var11;
                            k93Var12.m6090p(i7);
                            k93Var4 = k93Var12;
                        }
                        ov6.m8170A(k93Var4, true, lb5Var2, 10.0f, k93Var4);
                        k93Var4.m6090p(true);
                    } else {
                        k93Var5.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, i5 | 100663296, 197040, 18024);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0051ba(arrayList, z, z2, str, w73Var, w73Var2, y73Var, w73Var3, dl8Var, z3, i);
        }
    }
}
