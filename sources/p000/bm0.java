package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm0 {

    /* JADX INFO: renamed from: a */
    public static final long f2924a = jo7.m5801h(4287861134L);

    /* JADX INFO: renamed from: b */
    public static final float f2925b = 6.0f;

    /* JADX INFO: renamed from: a */
    public static final void m1215a(final cm0 cm0Var, final String str, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final ob5 ob5Var, final boolean z, final y73 y73Var, final boolean z2, final jg8 jg8Var, final bh1 bh1Var, final boolean z3, k93 k93Var, final int i) {
        int i2;
        String str2;
        ob5 ob5Var2;
        boolean z4;
        String str3;
        ls0 ls0Var;
        cj0 cj0Var;
        cm0Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-1618555668);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(cm0Var) : k93Var.m6074h(cm0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= k93Var.m6070f(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            ob5Var2 = ob5Var;
            i2 |= k93Var.m6070f(ob5Var2) ? 131072 : 65536;
        } else {
            ob5Var2 = ob5Var;
        }
        if ((1572864 & i) == 0) {
            z4 = z;
            i2 |= k93Var.m6072g(z4) ? 1048576 : 524288;
        } else {
            z4 = z;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var.m6072g(z2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= k93Var.m6070f(jg8Var) ? 536870912 : 268435456;
        }
        int i3 = (k93Var.m6074h(bh1Var) ? 4 : 2) | (k93Var.m6072g(z3) ? 32 : 16);
        int i4 = i2;
        if (k93Var.m6053T(i4 & 1, ((306783379 & i2) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            String str4 = cm0Var.f4636a.f20106a;
            fj0 fj0Var = cm0Var.f4638c;
            if (fj0Var == null || (cj0Var = fj0Var.f9497g) == null || (str3 = cj0Var.f4382e) == null) {
                str3 = str2;
            }
            boolean z5 = cm0Var.f4639d || (bh1Var != null && z3);
            String str5 = cm0Var.f4640e;
            boolean z6 = cm0Var.f4643h;
            int i5 = i4 << 3;
            String str6 = (fj0Var == null || (ls0Var = fj0Var.f9498h) == null) ? null : ls0Var.f20316m;
            zu0.m13141b(str4, str3, z5, str5, bh1Var, z3, ob5Var2, z4, y73Var, z2, jg8Var, z6, f2925b, str6, e72.m2831y(-614531182, new am0(cm0Var, w73Var2, w73Var3, (byte) 0), k93Var), e72.m2831y(-1893605876, new C0803vm(w73Var, (byte) 1), k93Var), k93Var, ((i3 << 12) & 516096) | (i5 & 3670016) | (i5 & 29360128) | (i5 & 234881024) | (i5 & 1879048192), ((i4 >> 27) & 14) | 221568, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: wl0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    bm0.m1215a(cm0Var, str, w73Var, w73Var2, w73Var3, ob5Var, z, y73Var, z2, jg8Var, bh1Var, z3, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1216b(final cm0 cm0Var, final long j, final w73 w73Var, final w73 w73Var2, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        k93 k93Var2;
        k93Var.m6067d0(206802408);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(cm0Var) : k93Var.m6074h(cm0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6068e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarMo6714D = ob8.m7966j(lb5Var, 0.0f, 240.0f, 1).mo6714D(ob5Var);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            int i3 = i2;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(18.0f, true, new fr2((byte) 3)), fv7.f10116u, k93Var, 54);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7962f);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            if4 if4VarM10164g = tc5.m10164g(k93Var, ob5VarM11941P2, qh1Var4, 1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4VarM10164g);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            dl8 dl8Var = (dl8) xj8.f40487u.getValue();
            lo0 lo0Var = cm0Var.f4636a;
            ro0 ro0Var = lo0Var.f20109d;
            pw8.m8565b(ec4.m2880a(dl8Var, new Object[]{Integer.valueOf(lo0Var.f20109d.f30853g)}, k93Var), null, jo7.m5801h(4287466893L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            String strM4634g = ho0.m4634g(ro0Var.f30851e);
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            long jM8959o = qu4.m8959o(20);
            long jM8959o2 = qu4.m8959o(28);
            ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 15);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM4634g, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1996C, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, ((i3 << 3) & 896) | 24576, 48, 259944);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            jo7.m5797d(ro0Var.f30863q, null, false, k93Var2, 0);
            k93Var2.m6090p(true);
            String strM4634g2 = ho0.m4634g(ro0Var.f30852f);
            if (nl8.m7654p0(strM4634g2)) {
                k93Var2.m6065c0(-646402704);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-646573762);
                pw8.m8565b(strM4634g2, ni0.m7533T(lb5Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), jo7.m5801h(4288716960L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var2, 25008, 48, 259944);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            }
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, f2925b));
            int i4 = i3 >> 6;
            m1218d(cm0Var, w73Var2, k93Var2, cm0.f4635i | (i3 & 14) | (i4 & 112));
            String str = cm0Var.f4640e;
            if (str == null) {
                k93Var2.m6065c0(-646261128);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-646261127);
                pw8.m8565b(str, ni0.m7533T(lb5Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), jo7.m5801h(4294946992L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var2, 25008, 48, 259944);
                qp4.m8843b(w73Var, null, false, null, null, yb4.f41625a, k93Var, (i4 & 14) | 196608, 30);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: xl0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    bm0.m1216b(cm0Var, j, w73Var, w73Var2, ob5Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1217c(final cm0 cm0Var, final String str, w73 w73Var, final w73 w73Var2, w73 w73Var3, w73 w73Var4, k93 k93Var, int i) {
        ef5 ef5Var;
        int i2;
        bh1 bh1VarM2831y;
        cm0Var.getClass();
        lo0 lo0Var = cm0Var.f4636a;
        boolean z = cm0Var.f4643h;
        long j = cm0Var.f4637b;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(-33550791);
        int i3 = i | ((i & 8) == 0 ? k93Var.m6070f(cm0Var) : k93Var.m6074h(cm0Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(w73Var3) ? 16384 : 8192) | (k93Var.m6074h(w73Var4) ? 131072 : 65536);
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            Object obj = cm0Var.f4638c;
            boolean zM6068e = k93Var.m6068e(j) | k93Var.m6070f(obj);
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (zM6068e || objM6051Q == obj2) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var2 = (ef5) objM6051Q;
            boolean zM6068e2 = k93Var.m6068e(j) | k93Var.m6072g(z);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6068e2 || objM6051Q2 == obj2) {
                objM6051Q2 = i15.m4847q(Boolean.valueOf(!z));
                k93Var.m6083l0(objM6051Q2);
            }
            final ef5 ef5Var3 = (ef5) objM6051Q2;
            String strM4634g = ho0.m4634g(lo0Var.f20109d.f30851e);
            w73 w73Var5 = null;
            if (!((Boolean) ef5Var3.getValue()).booleanValue() || obj == null || cm0Var.f4641f) {
                ef5Var = ef5Var2;
                i2 = 131072;
                k93Var.m6065c0(1216610596);
                k93Var.m6090p(false);
                bh1VarM2831y = null;
            } else {
                k93Var.m6065c0(1216419048);
                ef5Var = ef5Var2;
                i2 = 131072;
                bh1VarM2831y = e72.m2831y(-942777537, new kh4(obj, strM4634g, w73Var3, ef5Var, (byte) 5), k93Var);
                k93Var.m6090p(false);
            }
            boolean zM6068e3 = k93Var.m6068e(j);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6068e3 || objM6051Q3 == obj2) {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var4 = (ef5) objM6051Q3;
            boolean zM6070f = k93Var.m6070f(ef5Var4);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f || objM6051Q4 == obj2) {
                objM6051Q4 = new C0864x9(ef5Var4, (byte) 14);
                k93Var.m6083l0(objM6051Q4);
            }
            final y73 y73Var = (y73) objM6051Q4;
            String str2 = lo0Var.f20106a;
            boolean zM6070f2 = k93Var.m6070f(ef5Var4) | ((458752 & i3) == i2) | ((i3 & 896) == 256);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == obj2) {
                objM6051Q5 = new C0053bc((Object) w73Var4, (Object) w73Var, (Object) ef5Var4, (byte) 13);
                k93Var.m6083l0(objM6051Q5);
            }
            w73 w73Var6 = (w73) objM6051Q5;
            boolean z2 = ((m71) ef5Var4.getValue()) != null;
            if (((Boolean) ef5Var3.getValue()).booleanValue()) {
                k93Var.m6065c0(1217015332);
            } else {
                k93Var.m6065c0(1217026803);
                boolean zM6070f3 = k93Var.m6070f(ef5Var3);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q6 == obj2) {
                    objM6051Q6 = new C0126da(ef5Var3, (byte) 26);
                    k93Var.m6083l0(objM6051Q6);
                }
                w73Var5 = (w73) objM6051Q6;
            }
            k93Var.m6090p(false);
            final bh1 bh1Var = bh1VarM2831y;
            final ef5 ef5Var5 = ef5Var;
            zu0.m13142c(str2, w73Var6, z2, w73Var5, e72.m2831y(653326699, new q83() { // from class: yl0
                @Override // p000.q83
                /* JADX INFO: renamed from: s */
                public final Object mo1172s(Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Serializable serializable) {
                    int i4;
                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                    y73 y73Var2 = (y73) obj4;
                    jg8 jg8Var = (jg8) obj5;
                    ob5 ob5Var = (ob5) obj6;
                    k93 k93Var2 = (k93) obj7;
                    int iIntValue = ((Integer) serializable).intValue();
                    y73Var2.getClass();
                    jg8Var.getClass();
                    ob5Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        i4 = (k93Var2.m6072g(zBooleanValue) ? 4 : 2) | iIntValue;
                    } else {
                        i4 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i4 |= k93Var2.m6074h(y73Var2) ? 32 : 16;
                    }
                    if ((iIntValue & 384) == 0) {
                        i4 |= k93Var2.m6070f(jg8Var) ? 256 : 128;
                    }
                    if ((iIntValue & 3072) == 0) {
                        i4 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
                    }
                    if (k93Var2.m6053T(i4 & 1, (i4 & 9363) != 9362)) {
                        y73 y73Var3 = y73Var;
                        boolean zM6070f4 = k93Var2.m6070f(y73Var3);
                        Object objM6051Q7 = k93Var2.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (zM6070f4 || objM6051Q7 == c0769up) {
                            objM6051Q7 = new C0313id(y73Var3, (byte) 5);
                            k93Var2.m6083l0(objM6051Q7);
                        }
                        w73 w73Var7 = (w73) objM6051Q7;
                        boolean zM6070f5 = k93Var2.m6070f(y73Var3);
                        Object objM6051Q8 = k93Var2.m6051Q();
                        if (zM6070f5 || objM6051Q8 == c0769up) {
                            objM6051Q8 = new C0313id(y73Var3, (byte) 6);
                            k93Var2.m6083l0(objM6051Q8);
                        }
                        w73 w73Var8 = (w73) objM6051Q8;
                        boolean zBooleanValue2 = ((Boolean) ef5Var3.getValue()).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) ef5Var5.getValue()).booleanValue();
                        bh1 bh1Var2 = bh1Var;
                        int i5 = i4 << 18;
                        bm0.m1215a(cm0Var, str, w73Var7, w73Var2, w73Var8, ob5Var, zBooleanValue, y73Var2, zBooleanValue2, jg8Var, bh1Var2, !zBooleanValue3 || bh1Var2 == null, k93Var2, cm0.f4635i | ((i4 << 6) & 458752) | (3670016 & i5) | (i5 & 29360128) | ((i4 << 21) & 1879048192));
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 24576, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zl0(cm0Var, str, w73Var, w73Var2, w73Var3, w73Var4, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x02a6  */
    /* JADX INFO: renamed from: d */
    public static final void m1218d(cm0 cm0Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        int i3;
        ob5 ob5VarM8834C;
        lb5 lb5Var;
        k93 k93Var3;
        lo0 lo0Var;
        boolean z;
        k93Var.m6067d0(-1825983880);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? k93Var.m6070f(cm0Var) : k93Var.m6074h(cm0Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            or0 or0Var = cm0Var.f4642g;
            lo0 lo0Var2 = cm0Var.f4636a;
            int i4 = lo0Var2.f20110e;
            boolean z2 = i4 == 0 || (or0Var != null && or0Var.f26096b == 0);
            String strM2880a = ec4.m2880a((dl8) kj8.f18045U0.getValue(), new Object[0], k93Var);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7962f(lb5Var2, 1.0f), ot7.m8136b(24.0f)), bc1.m1005c(0.045f, bc1.f2451e), e65.f7205r);
            if (z2) {
                i3 = i4;
                ob5VarM8834C = lb5Var2;
            } else {
                i3 = i4;
                ob5VarM8834C = qp4.m8834C(lb5Var2, 0.0f, false, strM2880a, new tr7(0), w73Var, 3);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7966j(ob5VarM11969p.mo6714D(ob5VarM8834C), 48.0f, 0.0f, 2), 14.0f, 8.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            if (z2) {
                k93Var.m6065c0(1903672163);
                pr3 pr3VarM6237q = kf2.m6237q();
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 18.0f);
                long j = f2924a;
                lq3.m6935a(pr3VarM6237q, null, ob5VarM7970n, j, k93Var, 3504, 0);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var2, 8.0f));
                pw8.m8565b(ec4.m2880a((dl8) kj8.f18043T0.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(19), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                k93Var.m6090p(false);
                k93Var2 = k93Var;
            } else {
                k93Var.m6065c0(1904038242);
                if (or0Var != null) {
                    List list = or0Var.f26095a;
                    if (list.isEmpty()) {
                        lb5Var = lb5Var2;
                        k93Var3 = k93Var;
                        lo0Var = lo0Var2;
                        k93Var3.m6065c0(1904774709);
                        lq3.m6935a(kf2.m6237q(), null, ob8.m7970n(lb5Var, 18.0f), f2924a, k93Var3, 3504, 0);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var.m6065c0(1904082696);
                        byte b2 = 3;
                        List listM12033M0 = xb1.m12033M0(list, 3);
                        Object objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new x50(b);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM2743a = e38.m2743a(lb5Var2, (y73) objM6051Q);
                        cu7 cu7VarM628a2 = au7.m628a(new C0964zz(-13.0f, true, new fr2(b2)), fv7.f10114s, k93Var, 6);
                        int iHashCode2 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l2 = k93Var.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM2743a);
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
                        tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                        Iterator itM8190r = ov6.m8190r(k93Var, ob5VarM11941P2, qh1Var4, 2083621506, listM12033M0);
                        while (itM8190r.hasNext()) {
                            lr0 lr0Var = (lr0) itM8190r.next();
                            String str = lr0Var.f20256b;
                            if (nl8.m7654p0(str)) {
                                str = lr0Var.f20257c;
                            }
                            String str2 = lr0Var.f20259e;
                            if (str2 == null) {
                                str2 = "";
                            }
                            hz0.m4755M(str, str2, ob8.m7970n(lb5Var2, 30.0f), k93Var, 384);
                        }
                        k93Var.m6090p(false);
                        k93Var.m6090p(true);
                        int size = or0Var.f26096b - listM12033M0.size();
                        if (size > 0) {
                            k93Var.m6065c0(1904568931);
                            lb5Var = lb5Var2;
                            lo0Var = lo0Var2;
                            pw8.m8565b("+" + size, ni0.m7533T(lb5Var2, 8.0f, 0.0f, 0.0f, 0.0f, 14), f2924a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 25008, 48, 259944);
                            k93Var3 = k93Var;
                            z = false;
                            k93Var3.m6090p(false);
                        } else {
                            lb5Var = lb5Var2;
                            k93Var3 = k93Var;
                            lo0Var = lo0Var2;
                            z = false;
                            k93Var3.m6065c0(1904751118);
                            k93Var3.m6090p(false);
                        }
                        k93Var3.m6090p(z);
                    }
                } else {
                    lb5Var = lb5Var2;
                    k93Var3 = k93Var;
                    lo0Var = lo0Var2;
                    k93Var3.m6065c0(1904774709);
                    lq3.m6935a(kf2.m6237q(), null, ob8.m7970n(lb5Var, 18.0f), f2924a, k93Var3, 3504, 0);
                    k93Var3.m6090p(false);
                }
                xo4.m12268c(k93Var3, ob8.m7974r(lb5Var, 8.0f));
                String strM2880a2 = ec4.m2880a((dl8) kk8.f18196l.getValue(), new Object[]{Integer.valueOf(i3), Integer.valueOf(lo0Var.f20109d.f30853g)}, k93Var3);
                if4 if4Var = new if4(1.0f, true);
                q03 q03VarM1997D = cp4.m1997D(k93Var3);
                long jM8959o = qu4.m8959o(13);
                long jM8959o2 = qu4.m8959o(19);
                ir8 ir8Var = new ir8(6);
                long j2 = f2924a;
                pw8.m8565b(strM2880a2, if4Var, j2, jM8959o, null, null, q03VarM1997D, 0L, null, ir8Var, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 258920);
                k93Var2 = k93Var;
                lq3.m6935a(C0823w5.m11383t(), null, ob8.m7970n(lb5Var, 16.0f), j2, k93Var2, 3504, 0);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(cm0Var, w73Var, i, (byte) 2);
        }
    }
}
