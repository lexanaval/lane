package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ne */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0498ne {

    /* JADX INFO: renamed from: a */
    public static final long f23707a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f23708b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f23709c = 0;

    /* JADX INFO: renamed from: a */
    public static final void m7471a(String str, boolean z, w73 w73Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1023116271);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 52.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), jo7.m5801h(4279834905L), e65.f7205r), 1.0f, bc1.m1005c(0.04f, bc1.f2451e), mt7Var);
            boolean z2 = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0712t5(str, (byte) 5);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12806d(w73Var, e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q), z, null, null, e72.m2831y(-1810420079, new C0571pd(z, bh1Var, (byte) 0), k93Var), k93Var, ((i2 >> 6) & 14) | 1572864 | ((i2 << 3) & 896), 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd(str, z, w73Var, bh1Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7472b(C0943ze c0943ze, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, boolean z2, boolean z3, k93 k93Var, int i) {
        int i2;
        w73 w73Var5;
        String strM2880a;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(188024118);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(c0943ze) : k93Var2.m6074h(c0943ze) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var5 = w73Var;
            i2 |= k93Var2.m6074h(w73Var5) ? 256 : 128;
        } else {
            w73Var5 = w73Var;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6072g(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var2.m6072g(z3) ? 8388608 : 4194304;
        }
        if (k93Var2.m6053T(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean z4 = (c0943ze.f43205c.isEmpty() || c0943ze.f43212j) ? false : true;
            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            ob5 ob5VarM7964h = ob8.m7964h(tc5.m10164g(k93Var2, ob5VarM11941P, fv7.f10073D, 1.0f, true), 56.0f);
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            iw5 iw5VarM7564o = ni0.m7564o(2, 10.0f);
            iw5 iw5Var = h21.f12063a;
            long j = bc1.f2451e;
            long j2 = bc1.f2448b;
            int i3 = i2 >> 6;
            boolean z5 = z4;
            o99.m7857c(w73Var5, ob5VarM7964h, z5, mt7VarM8136b, h21.m4358a(j, j2, bc1.m1005c(0.65f, j), j2, k93Var, 0), null, null, iw5VarM7564o, e72.m2831y(2130612618, new C0423ld(z, c0943ze, (byte) 0), k93Var), k93Var, (i3 & 14) | 817889280, 352);
            k93Var2 = k93Var;
            m7471a(ec4.m2880a((dl8) ok8.f25751P0.getValue(), new Object[0], k93Var2), z5, w73Var2, ni0.f23856q, k93Var2, ((i2 >> 3) & 896) | 3072);
            m7473c((i2 >> 15) & 1022, w73Var4, k93Var2, z2, z3);
            if (c0943ze.f43213k) {
                k93Var2.m6065c0(911574930);
                strM2880a = ec4.m2880a((dl8) ok8.f25781h.getValue(), new Object[0], k93Var2);
            } else {
                k93Var2.m6065c0(911576909);
                strM2880a = ec4.m2880a((dl8) cj8.f4502w.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            m7471a(strM2880a, !c0943ze.f43214l, w73Var3, e72.m2831y(-1456824230, new C0928z(c0943ze, (byte) 3), k93Var2), k93Var2, (i3 & 896) | 3072);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0497nd(c0943ze, z, w73Var, w73Var2, w73Var3, w73Var4, z2, z3, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7473c(int i, w73 w73Var, k93 k93Var, boolean z, boolean z2) {
        int i2;
        String strM2880a;
        k93Var.m6067d0(1916806335);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            if (z) {
                k93Var.m6065c0(-490077834);
                strM2880a = ec4.m2880a((dl8) ok8.f25771c.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(-490075892);
                strM2880a = ec4.m2880a((dl8) tj8.f34132e0.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(false);
            boolean z3 = w73Var != null;
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 52.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), jo7.m5801h(4279834905L), e65.f7205r), 1.0f, bc1.m1005c(0.04f, bc1.f2451e), mt7Var);
            boolean zM6070f = k93Var.m6070f(strM2880a) | ((i2 & 896) == 256);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = new C0646rd(strM2880a, z2, (byte) 0);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q);
            boolean z4 = (i2 & 14) == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z4 || objM6051Q2 == obj) {
                objM6051Q2 = new C0346jb(w73Var, (byte) 3);
                k93Var.m6083l0(objM6051Q2);
            }
            qp4.m8843b((w73) objM6051Q2, ob5VarM2744b, z3, null, null, e72.m2831y(-1218460331, new C0683sd(z2, z, w73Var, (byte) 0), k93Var), k93Var, 196608, 24);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0720td(w73Var, z, z2, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7474d(final za4 za4Var, final C0943ze c0943ze, final boolean z, final y73 y73Var, final List list, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final boolean z2, final boolean z3, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        long j;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(812934505);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(za4Var) : k93Var2.m6074h(za4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(c0943ze) : k93Var2.m6074h(c0943ze) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? k93Var2.m6070f(list) : k93Var2.m6074h(list) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var2.m6074h(w73Var4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= k93Var2.m6074h(w73Var5) ? 536870912 : 268435456;
        }
        int i3 = i2;
        int i4 = (k93Var2.m6072g(z2) ? 4 : 2) | (k93Var2.m6072g(z3) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128);
        if (k93Var2.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f = k93Var2.m6070f(context) | k93Var2.m6070f(za4Var.f43076e);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = C0863x8.m11977x(context, za4Var.f43076e);
                k93Var2.m6083l0(objM6051Q);
            }
            br3 br3Var = (br3) objM6051Q;
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            C0863x8.m11953b(ob8.m7962f(lb5Var, 1.0f), fv7.f10109n, e72.m2831y(-1107538659, new C0645rc(za4Var, br3Var, y73Var, (byte) 3), k93Var2), k93Var2, 3126, 4);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 28.0f));
            String str = za4Var.f43072a;
            ob5 ob5VarM12582l = yb4.m12582l(ob8.m7962f(lb5Var, 1.0f), Integer.MAX_VALUE, new pv0(24.0f, (byte) 0));
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new C0856x1((byte) 18);
                k93Var2.m6083l0(objM6051Q2);
            }
            pw8.m8565b(str, e38.m2744b(ob5VarM12582l, false, (y73) objM6051Q2), bc1.f2451e, qu4.m8959o(21), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 1, false, 1, 0, null, null, k93Var2, 24960, 28032, 233320);
            int i5 = i3 >> 12;
            AbstractC0865xa.m11990b(list, w73Var, ob8.m7962f(lb5Var, 1.0f), k93Var2, (i5 & 14) | 384 | (i5 & 112));
            long j2 = za4Var.f43083l.f41727b;
            long j3 = za4Var.f43081j;
            if (j2 < 0) {
                j2 = 0;
                j = 0;
            } else {
                j = 0;
            }
            mc4 mc4Var = mc4.f21323I;
            Long lValueOf = Long.valueOf(j2);
            String strM5645f = jd4.m5645f(j2);
            if (j3 < j) {
                j3 = j;
            }
            pw8.m8565b(jd4.m5641b(mc4Var, lValueOf, strM5645f, Long.valueOf(j3)), null, f23708b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 20.0f));
            int i6 = i3 >> 3;
            int i7 = i4 << 18;
            m7472b(c0943ze, z, w73Var2, w73Var3, w73Var4, w73Var5, z2, z3, k93Var2, C0943ze.f43202m | (i6 & 14) | (i6 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752) | (3670016 & i7) | (i7 & 29360128));
            k93Var2 = k93Var2;
            wv8.m11689h(lb5Var, 16.0f, k93Var2, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: hd
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    AbstractC0498ne.m7474d(za4Var, c0943ze, z, y73Var, list, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, z2, z3, ob5Var, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7475e(ob5 ob5Var, k93 k93Var, int i) {
        byte b;
        k93Var.m6067d0(-1325776807);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM6216A = kf2.m6216A(ob8.m7962f(ob5Var, 1.0f), null, k93Var, 0, 1);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new C0856x1((byte) 17);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM6216A, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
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
            lb5 lb5Var = lb5.f19503i;
            C0863x8.m11953b(ob8.m7962f(lb5Var, 1.0f), fv7.f10109n, ni0.f23859t, k93Var, 3126, 4);
            m7476f(ob8.m7964h(ov6.m8180h(lb5Var, 28.0f, k93Var, lb5Var, 0.9f), 26.0f), 0.0f, k93Var, 6, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
            cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            m7476f(ob8.m7970n(lb5Var, 22.0f), 11.0f, k93Var, 54, 0);
            m7476f(ob8.m7964h(ob8.m7974r(lb5Var, 110.0f), 16.0f), 0.0f, k93Var, 6, 2);
            ov6.m8170A(k93Var, true, lb5Var, 14.0f, k93Var);
            m7476f(ob8.m7964h(ob8.m7974r(lb5Var, 128.0f), 13.0f), 0.0f, k93Var, 6, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            b = 0;
            m7476f(ob8.m7964h(tc5.m10164g(k93Var, ob5VarM11941P3, qh1Var4, 1.0f, true), 56.0f), 28.0f, k93Var, 48, 0);
            k93Var.m6065c0(-1759712893);
            for (int i3 = 0; i3 < 3; i3++) {
                m7476f(ob8.m7970n(lb5Var, 52.0f), 26.0f, k93Var, 54, 0);
            }
            xo4.m12268c(k93Var, ov6.m8179g(k93Var, false, true, lb5Var, 34.0f));
            k93Var.m6065c0(-236455068);
            for (int i4 = 0; i4 < 5; i4++) {
                m7491u(0, k93Var);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 26.0f));
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            b = 0;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, b);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m7476f(ob5 ob5Var, float f, k93 k93Var, int i, int i2) {
        int i3;
        k93Var.m6067d0(-928187261);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6064c(f) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                f = 6.0f;
            }
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(f)), jo7.m5801h(4280887593L), e65.f7205r), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        float f2 = f;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0941zc(ob5Var, f2, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m7477g(List list, y73 y73Var, k93 k93Var, int i) {
        List list2;
        y73 y73Var2;
        byte b;
        byte b2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(635369301);
        int i2 = i | (k93Var2.m6070f(list) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 16.0f, 0.0f, 0.0f, 13);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(16.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            String strM2880a = ec4.m2880a((dl8) tk8.f34283i.getValue(), new Object[0], k93Var2);
            ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 24.0f, 0.0f, 2);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new C0856x1((byte) 16);
                k93Var2.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(20), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            k93Var2 = k93Var;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            iw5 iw5VarM7564o = ni0.m7564o(2, 24.0f);
            C0964zz c0964zz = new C0964zz(16.0f, true, new fr2((byte) 3));
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (z || objM6051Q2 == c0769up) {
                b2 = 0;
                list2 = list;
                y73Var2 = y73Var;
                objM6051Q2 = new C0054bd(list2, y73Var2, (byte) 0);
                k93Var2.m6083l0(objM6051Q2);
            } else {
                b2 = 0;
                list2 = list;
                y73Var2 = y73Var;
            }
            y73 y73Var3 = (y73) objM6051Q2;
            b = b2;
            zl5.m13027f(ob5VarM7962f, null, iw5VarM7564o, c0964zz, null, null, false, null, y73Var3, k93Var2, 24582, 490);
            k93Var2.m6090p(true);
        } else {
            list2 = list;
            y73Var2 = y73Var;
            b = 0;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(list2, y73Var2, i, b);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m7478h(String str, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(763120893);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(str, null, f23708b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 0, 261994);
            k93Var2 = k93Var;
            o99.m7873s(w73Var, null, false, null, null, null, ni0.f23858s, k93Var2, ((i2 >> 3) & 14) | 805306368, 510);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0165ed(str, w73Var, ob5Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x029c  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:123:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:135:0x0302  */
    /* JADX WARN: Code duplicated, block: B:139:0x0317  */
    /* JADX WARN: Code duplicated, block: B:142:0x0325  */
    /* JADX WARN: Code duplicated, block: B:143:0x0328  */
    /* JADX WARN: Code duplicated, block: B:146:0x0330 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0332  */
    /* JADX WARN: Code duplicated, block: B:150:0x0342  */
    /* JADX WARN: Code duplicated, block: B:151:0x0345  */
    /* JADX WARN: Code duplicated, block: B:154:0x034d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x034f  */
    /* JADX WARN: Code duplicated, block: B:158:0x037c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0381  */
    /* JADX WARN: Code duplicated, block: B:163:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:176:0x040c  */
    /* JADX WARN: Code duplicated, block: B:177:0x040e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0419 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x041b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0441 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0446  */
    /* JADX WARN: Code duplicated, block: B:189:0x046c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x046e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x0498  */
    /* JADX WARN: Code duplicated, block: B:197:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:200:0x04e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:206:0x0508 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x050a  */
    /* JADX WARN: Code duplicated, block: B:210:0x0530 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x0532  */
    /* JADX WARN: Code duplicated, block: B:214:0x0546  */
    /* JADX WARN: Code duplicated, block: B:215:0x0548  */
    /* JADX WARN: Code duplicated, block: B:218:0x0555 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x0557  */
    /* JADX WARN: Code duplicated, block: B:222:0x0591  */
    /* JADX WARN: Code duplicated, block: B:223:0x0593  */
    /* JADX WARN: Code duplicated, block: B:226:0x05a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:231:0x05de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:235:0x05f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:240:0x060f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0611  */
    /* JADX WARN: Code duplicated, block: B:244:0x0672  */
    /* JADX WARN: Code duplicated, block: B:245:0x067c  */
    /* JADX WARN: Code duplicated, block: B:247:0x0695 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x0697  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final void m7479i(final String str, final float f, final w73 w73Var, final y73 y73Var, final y73 y73Var2, final n83 n83Var, C0131df c0131df, l86 l86Var, ig9 ig9Var, v78 v78Var, C0866xb c0866xb, bj6 bj6Var, final m83 m83Var, k93 k93Var, final int i) {
        final C0131df c0131df2;
        final l86 l86Var2;
        final ig9 ig9Var2;
        final v78 v78Var2;
        final C0866xb c0866xb2;
        final bj6 bj6Var2;
        C0131df c0131df3;
        ig9 ig9Var3;
        Object obj;
        int i2;
        Object obj2;
        bj6 bj6Var3;
        l86 l86Var3;
        C0866xb c0866xb3;
        int i3;
        v78 v78Var3;
        ef5 ef5Var;
        eb2 eb2Var;
        boolean z;
        boolean z2;
        boolean zM64r;
        boolean z3;
        boolean z4;
        boolean zM6074h;
        Object obj3;
        se7 se7Var;
        za4 za4Var;
        Object obj4;
        int i4;
        boolean z5;
        boolean zM6070f;
        za4 za4Var2;
        String str2;
        Object obj5;
        k96 k96Var;
        y73 y73VarM8835D;
        Object objM6051Q;
        Object obj6;
        zo1 zo1Var;
        boolean z6;
        Object obj7;
        ef5 ef5Var2;
        boolean z7;
        Object obj8;
        ef5 ef5Var3;
        boolean zM6070f2;
        Object obj9;
        ef5 ef5VarM3830s;
        Object objM4851u;
        boolean z8;
        boolean z9;
        Object obj10;
        boolean zM6074h2;
        Object obj11;
        boolean z10;
        boolean zM6074h3;
        Object objM6051Q2;
        x83 x83Var;
        boolean zM6074h4;
        C0131df c0131df4;
        Object objM6051Q3;
        boolean zM6074h5;
        Object objM6051Q4;
        boolean zM6074h6;
        Object objM6051Q5;
        boolean zM6074h7;
        boolean z11;
        Object obj12;
        w73 w73Var2;
        boolean zM6074h8;
        Object objM6051Q6;
        boolean zM6074h9;
        Object obj13;
        boolean z12;
        boolean zM6074h10;
        Object obj14;
        boolean z13;
        boolean zM6070f3;
        Object c0682sc;
        bj6 bj6Var4;
        nn1 nn1Var;
        byte b;
        boolean zM6074h11;
        Object obj15;
        boolean zM6074h12;
        byte b2;
        Object obj16;
        boolean zM6074h13;
        Object obj17;
        boolean z14;
        String str3;
        boolean zM6070f4;
        Object obj18;
        za4 za4Var3;
        za4 za4Var4;
        C0906ye c0906ye;
        Object next;
        str.getClass();
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        n83Var.getClass();
        k93Var.m6067d0(1161277073);
        int i5 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(y73Var) ? 2048 : 1024) | (k93Var.m6074h(y73Var2) ? 16384 : 8192) | (k93Var.m6074h(n83Var) ? 131072 : 65536) | 306708480;
        int i6 = 18 | (k93Var.m6074h(m83Var) ? 256 : 128);
        if (k93Var.m6053T(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            k93Var.m6058Y();
            int i7 = i & 1;
            Object obj19 = ti1.f33974a;
            if (i7 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                c0131df3 = (C0131df) x11.m11772I(fk7.m3566a(C0131df.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f5 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6070f5 || objM6051Q7 == obj19) {
                    objM6051Q7 = ov6.m8183k(l86.class, qx7VarM1626a, null, null, k93Var);
                }
                l86 l86Var4 = (l86) objM6051Q7;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f6 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q8 = k93Var.m6051Q();
                if (zM6070f6 || objM6051Q8 == obj19) {
                    objM6051Q8 = ov6.m8183k(ig9.class, qx7VarM1626a2, null, null, k93Var);
                }
                ig9Var3 = (ig9) objM6051Q8;
                qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
                boolean zM6070f7 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a3);
                Object objM6051Q9 = k93Var.m6051Q();
                if (zM6070f7 || objM6051Q9 == obj19) {
                    obj = null;
                    objM6051Q9 = ov6.m8183k(v78.class, qx7VarM1626a3, null, null, k93Var);
                } else {
                    obj = null;
                }
                v78 v78Var4 = (v78) objM6051Q9;
                i2 = i5 & (-2146959361);
                qx7 qx7VarM1626a4 = c84.m1626a(k93Var);
                boolean zM6070f8 = k93Var.m6070f(obj) | k93Var.m6070f(qx7VarM1626a4);
                Object objM6051Q10 = k93Var.m6051Q();
                if (zM6070f8 || objM6051Q10 == obj19) {
                    obj2 = null;
                    objM6051Q10 = ov6.m8183k(C0866xb.class, qx7VarM1626a4, null, null, k93Var);
                } else {
                    obj2 = null;
                }
                C0866xb c0866xb4 = (C0866xb) objM6051Q10;
                qx7 qx7VarM1626a5 = c84.m1626a(k93Var);
                boolean zM6070f9 = k93Var.m6070f(obj2) | k93Var.m6070f(qx7VarM1626a5);
                Object objM6051Q11 = k93Var.m6051Q();
                if (zM6070f9 || objM6051Q11 == obj19) {
                    objM6051Q11 = ov6.m8183k(bj6.class, qx7VarM1626a5, null, null, k93Var);
                }
                bj6Var3 = (bj6) objM6051Q11;
                l86Var3 = l86Var4;
                c0866xb3 = c0866xb4;
                i3 = i6 & (-127);
                v78Var3 = v78Var4;
            } else {
                k93Var.m6056W();
                c0131df3 = c0131df;
                ig9Var3 = ig9Var;
                c0866xb3 = c0866xb;
                bj6Var3 = bj6Var;
                i2 = i5 & (-2146959361);
                i3 = i6 & (-127);
                l86Var3 = l86Var;
                v78Var3 = v78Var;
            }
            k93Var.m6091q();
            ig9 ig9Var4 = ig9Var3;
            int i8 = i2;
            ef5 ef5VarM3832u = fy5.m3832u(c0131df3.f6028c, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(bj6Var3.f2755s, k93Var, 0);
            ef5 ef5VarM3832u3 = fy5.m3832u(bj6Var3.f2753q, k93Var, 0);
            za4 za4Var5 = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
            if (za4Var5 != null) {
                Iterator it = ((List) ef5VarM3832u2.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ef5Var = ef5VarM3832u3;
                        next = null;
                        break;
                    }
                    next = it.next();
                    ef5Var = ef5VarM3832u3;
                    za4 za4Var6 = ((eb2) next).f7414d;
                    if (za4Var6 != null && z14.m12812k(za4Var6.f43073b, za4Var5.f43073b) && ul8.m10755S(za4Var6.f43074c, za4Var5.f43074c, true)) {
                        break;
                    } else {
                        ef5VarM3832u3 = ef5Var;
                    }
                }
                eb2Var = (eb2) next;
            } else {
                ef5Var = ef5VarM3832u3;
                eb2Var = null;
            }
            List list = ((C0943ze) ef5VarM3832u.getValue()).f43205c;
            long j = (za4Var5 == null || (c0906ye = za4Var5.f43083l) == null) ? 0L : c0906ye.f41727b;
            boolean z15 = ((C0943ze) ef5VarM3832u.getValue()).f43209g;
            if (za4Var5 != null) {
                z = z15;
                long j2 = za4Var5.f43082k;
                if (j2 > 0 && eb2Var != null && (za4Var4 = eb2Var.f7414d) != null && j2 == za4Var4.f43082k) {
                    j = j;
                    eb2Var = eb2Var;
                    z2 = true;
                }
                zM64r = a25.m64r(list, j, z, eb2Var, z2);
                if (za4Var5 == null && ((uj6) ef5Var.getValue()).f35786g && (za4Var3 = ((uj6) ef5Var.getValue()).f35796q) != null) {
                    z3 = zM64r;
                    if (z14.m12812k(za4Var3.f43073b, za4Var5.f43073b) && ul8.m10755S(za4Var3.f43074c, za4Var5.f43074c, true)) {
                        z4 = true;
                    }
                    zM6074h = k93Var.m6074h(bj6Var3);
                    Object objM6051Q12 = k93Var.m6051Q();
                    if (!zM6074h || objM6051Q12 == obj19) {
                        Object c0794vd = new C0794vd(bj6Var3, null, (byte) 0);
                        k93Var.m6083l0(c0794vd);
                        obj3 = c0794vd;
                    } else {
                        obj3 = objM6051Q12;
                    }
                    int i9 = i3 >> 3;
                    int i10 = i8 << 3;
                    ni0.m7558l(bj6Var3, str, (m83) obj3, k93Var);
                    ef5 ef5VarM12515L = y95.m12515L(l86Var3, k93Var, 8);
                    se7Var = l86Var3.f19399y;
                    za4Var = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                    if (za4Var != null) {
                        obj4 = za4Var.f43073b;
                    } else {
                        obj4 = null;
                    }
                    i4 = i8 & 14;
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zM6070f = z5 | k93Var.m6070f(obj4);
                    Object objM6051Q13 = k93Var.m6051Q();
                    obj5 = objM6051Q13;
                    if (zM6070f || objM6051Q13 == obj19) {
                        za4Var2 = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                        if (za4Var2 != null || (str2 = za4Var2.f43073b) == null) {
                            str2 = str;
                        }
                        Object k96Var2 = new k96(str2);
                        k93Var.m6083l0(k96Var2);
                        obj5 = k96Var2;
                    }
                    k96Var = (k96) obj5;
                    y73VarM8835D = qp4.m8835D(k93Var);
                    objM6051Q = k93Var.m6051Q();
                    obj6 = objM6051Q;
                    if (objM6051Q == obj19) {
                        Object objM7578z = ni0.m7578z(k93Var);
                        k93Var.m6083l0(objM7578z);
                        obj6 = objM7578z;
                    }
                    zo1Var = (zo1) obj6;
                    if (i4 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Object objM6051Q14 = k93Var.m6051Q();
                    obj7 = objM6051Q14;
                    if (z6 || objM6051Q14 == obj19) {
                        Object objM4847q = i15.m4847q(null);
                        k93Var.m6083l0(objM4847q);
                        obj7 = objM4847q;
                    }
                    ef5Var2 = (ef5) obj7;
                    if (i4 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    Object objM6051Q15 = k93Var.m6051Q();
                    obj8 = objM6051Q15;
                    if (z7 || objM6051Q15 == obj19) {
                        Object objM4847q2 = i15.m4847q(Boolean.FALSE);
                        k93Var.m6083l0(objM4847q2);
                        obj8 = objM4847q2;
                    }
                    ef5Var3 = (ef5) obj8;
                    zM6070f2 = k93Var.m6070f(l86Var3) | k93Var.m6070f(((C0943ze) ef5VarM3832u.getValue()).f43205c) | k93Var.m6070f(k96Var);
                    Object objM6051Q16 = k93Var.m6051Q();
                    if (!zM6070f2 || objM6051Q16 == obj19) {
                        Object objM5373w = iz1.m5373w(new C0203fe(se7Var, k96Var, ef5VarM3832u, (byte) 0));
                        k93Var.m6083l0(objM5373w);
                        obj9 = objM5373w;
                    } else {
                        obj9 = objM6051Q16;
                    }
                    ef5VarM3830s = fy5.m3830s((ex2) obj9, jt4.m5872t(((C0943ze) ef5VarM3832u.getValue()).f43205c, (sa6) se7Var.f32186i.getValue(), k96Var), k93Var, 0);
                    objM4851u = i15.m4851u(n83Var, k93Var);
                    boolean zM6074h14 = k93Var.m6074h(c0131df3);
                    if (i4 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zM6074h14 | z8;
                    Object objM6051Q17 = k93Var.m6051Q();
                    if (!z9 || objM6051Q17 == obj19) {
                        Object c0905yd = new C0905yd(c0131df3, str, null, (byte) 0);
                        k93Var.m6083l0(c0905yd);
                        obj10 = c0905yd;
                    } else {
                        obj10 = objM6051Q17;
                    }
                    ni0.m7558l(str, c0131df3, (m83) obj10, k93Var);
                    zM6074h2 = k93Var.m6074h(c0131df3) | k93Var.m6070f(objM4851u);
                    Object objM6051Q18 = k93Var.m6051Q();
                    obj11 = objM6051Q18;
                    if (zM6074h2 || objM6051Q18 == obj19) {
                        Object c0520o = new C0520o(c0131df3, objM4851u, null, (byte) 4);
                        k93Var.m6083l0(c0520o);
                        obj11 = c0520o;
                    }
                    ni0.m7556k((m83) obj11, k93Var, c0131df3);
                    C0943ze c0943ze = (C0943ze) ef5VarM3832u.getValue();
                    lh6 lh6Var = (lh6) ef5VarM12515L.getValue();
                    if (((k59) ef5VarM3830s.getValue()) == k59.f17347j) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zM6074h3 = k93Var.m6074h(c0131df3);
                    objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h3 || objM6051Q2 == obj19) {
                        objM6051Q2 = new C0673s3(0, c0131df3, C0131df.class, "loadMore", "loadMore()V", 0, (byte) 5);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    x83Var = (x83) objM6051Q2;
                    zM6074h4 = k93Var.m6074h(c0131df3);
                    c0131df4 = c0131df3;
                    objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h4 || objM6051Q3 == obj19) {
                        objM6051Q3 = new C0673s3(0, c0131df4, C0131df.class, "loadAllTracks", "loadAllTracks()V", 0, (byte) 6);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    w83 w83Var = (x83) objM6051Q3;
                    zM6074h5 = k93Var.m6074h(c0131df4);
                    objM6051Q4 = k93Var.m6051Q();
                    if (zM6074h5 || objM6051Q4 == obj19) {
                        objM6051Q4 = new C0015ae(0, c0131df4, C0131df.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 0);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    w73 w73Var3 = (w73) objM6051Q4;
                    zM6074h6 = k93Var.m6074h(c0131df4);
                    objM6051Q5 = k93Var.m6051Q();
                    if (zM6074h6 || objM6051Q5 == obj19) {
                        objM6051Q5 = new C0673s3(0, c0131df4, C0131df.class, "toggleSaved", "toggleSaved()V", 0, (byte) 7);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    w83 w83Var2 = (x83) objM6051Q5;
                    if (za4Var5 == null) {
                        k93Var.m6065c0(-352300626);
                        k93Var.m6090p(false);
                        x83Var = x83Var;
                        z11 = false;
                        w73Var2 = null;
                    } else {
                        k93Var.m6065c0(-352300625);
                        zM6074h7 = k93Var.m6074h(bj6Var3) | k93Var.m6074h(za4Var5) | k93Var.m6074h(c0866xb3);
                        Object objM6051Q19 = k93Var.m6051Q();
                        if (!zM6074h7 || objM6051Q19 == obj19) {
                            z11 = false;
                            Object c0053bc = new C0053bc(bj6Var3, za4Var5, c0866xb3, (byte) 0);
                            k93Var.m6083l0(c0053bc);
                            obj12 = c0053bc;
                        } else {
                            z11 = false;
                            obj12 = objM6051Q19;
                        }
                        k93Var.m6090p(z11);
                        w73Var2 = (w73) obj12;
                    }
                    zM6074h8 = k93Var.m6074h(v78Var3);
                    objM6051Q6 = k93Var.m6051Q();
                    if (zM6074h8 || objM6051Q6 == obj19) {
                        objM6051Q6 = new C0308i8(2, v78Var3, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1);
                        k93Var.m6083l0(objM6051Q6);
                    }
                    w83 w83Var3 = (x83) objM6051Q6;
                    zM6074h9 = k93Var.m6074h(c0131df4);
                    Object objM6051Q20 = k93Var.m6051Q();
                    obj13 = objM6051Q20;
                    if (zM6074h9 || objM6051Q20 == obj19) {
                        Object c0928z = new C0928z(c0131df4, (byte) 2);
                        k93Var.m6083l0(c0928z);
                        obj13 = c0928z;
                    }
                    m83 m83Var2 = (m83) obj13;
                    boolean zM6074h15 = k93Var.m6074h(c0131df4);
                    if (i4 == 4) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    zM6074h10 = zM6074h15 | z12 | k93Var.m6074h(l86Var3);
                    Object objM6051Q21 = k93Var.m6051Q();
                    obj14 = objM6051Q21;
                    if (zM6074h10 || objM6051Q21 == obj19) {
                        Object c0053bc2 = new C0053bc(c0131df4, str, l86Var3, (byte) 1);
                        k93Var.m6083l0(c0053bc2);
                        obj14 = c0053bc2;
                    }
                    w73 w73Var4 = (w73) obj14;
                    w73 w73Var5 = (w73) x83Var;
                    w73 w73Var6 = (w73) w83Var;
                    w73 w73Var7 = (w73) w83Var2;
                    boolean zM6070f10 = k93Var.m6070f(ef5Var3) | k93Var.m6074h(zo1Var) | k93Var.m6070f(ef5Var2) | k93Var.m6074h(v78Var3);
                    l86 l86Var5 = l86Var3;
                    if (i4 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zM6070f3 = zM6070f10 | z13 | k93Var.m6070f(y73VarM8835D);
                    Object objM6051Q22 = k93Var.m6051Q();
                    if (!zM6070f3 || objM6051Q22 == obj19) {
                        bj6Var4 = bj6Var3;
                        nn1Var = null;
                        b = 0;
                        c0682sc = new C0682sc(zo1Var, ef5Var3, v78Var3, str, y73VarM8835D, ef5Var2, (byte) 0);
                        k93Var.m6083l0(c0682sc);
                    } else {
                        bj6Var4 = bj6Var3;
                        c0682sc = objM6051Q22;
                        nn1Var = null;
                        b = 0;
                    }
                    w73 w73Var8 = (w73) c0682sc;
                    zM6074h11 = k93Var.m6074h(ig9Var4);
                    Object objM6051Q23 = k93Var.m6051Q();
                    obj15 = objM6051Q23;
                    if (zM6074h11 || objM6051Q23 == obj19) {
                        Object c0868xd = new C0868xd(ig9Var4, nn1Var, b);
                        k93Var.m6083l0(c0868xd);
                        obj15 = c0868xd;
                    }
                    m83 m83Var3 = (m83) obj15;
                    zM6074h12 = k93Var.m6074h(ig9Var4);
                    Object objM6051Q24 = k93Var.m6051Q();
                    if (!zM6074h12 || objM6051Q24 == obj19) {
                        b2 = 1;
                        Object c0868xd2 = new C0868xd(ig9Var4, nn1Var, (byte) 1);
                        k93Var.m6083l0(c0868xd2);
                        obj16 = c0868xd2;
                    } else {
                        b2 = 1;
                        obj16 = objM6051Q24;
                    }
                    m83 m83Var4 = (m83) obj16;
                    zM6074h13 = k93Var.m6074h(ig9Var4);
                    Object objM6051Q25 = k93Var.m6051Q();
                    obj17 = objM6051Q25;
                    if (zM6074h13 || objM6051Q25 == obj19) {
                        Object c0868xd3 = new C0868xd(ig9Var4, nn1Var, (byte) 2);
                        k93Var.m6083l0(c0868xd3);
                        obj17 = c0868xd3;
                    }
                    z14 = b;
                    m7480j(c0943ze, z10, f, w73Var, y73Var, y73Var2, m83Var2, w73Var4, w73Var5, w73Var6, w73Var3, w73Var7, w73Var8, m83Var3, m83Var4, (m83) obj17, lh6Var, (m83) w83Var3, w73Var2, z3, z4, m83Var, k93Var, C0943ze.f43202m | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), i9 & 112);
                    str3 = (String) ef5Var2.getValue();
                    if (str3 == null) {
                        k93Var.m6065c0(-350708435);
                        k93Var.m6090p(z14);
                    } else {
                        k93Var.m6065c0(-350708434);
                        long jM5801h = jo7.m5801h(4279900698L);
                        zM6070f4 = k93Var.m6070f(ef5Var2);
                        Object objM6051Q26 = k93Var.m6051Q();
                        obj18 = objM6051Q26;
                        if (zM6070f4 || objM6051Q26 == obj19) {
                            Object c0126da = new C0126da(ef5Var2, (byte) 7);
                            k93Var.m6083l0(c0126da);
                            obj18 = c0126da;
                        }
                        ld0.m6748a((w73) obj18, e72.m2831y(112366555, new C0347jc(ef5Var2, b2), k93Var), null, null, null, e72.m2831y(-1159377952, new C0239gd(str3, z14 ? (byte) 1 : (byte) 0), k93Var), null, jM5801h, 0L, 0L, 0L, null, k93Var, 102236208, 0, 16060);
                        k93Var.m6090p(z14);
                    }
                    c0131df2 = c0131df4;
                    ig9Var2 = ig9Var4;
                    v78Var2 = v78Var3;
                    bj6Var2 = bj6Var4;
                    l86Var2 = l86Var5;
                    c0866xb2 = c0866xb3;
                } else {
                    z3 = zM64r;
                }
                z4 = false;
                zM6074h = k93Var.m6074h(bj6Var3);
                Object objM6051Q110 = k93Var.m6051Q();
                if (zM6074h) {
                    Object c0794vd2 = new C0794vd(bj6Var3, null, (byte) 0);
                    k93Var.m6083l0(c0794vd2);
                    obj3 = c0794vd2;
                } else {
                    Object c0794vd3 = new C0794vd(bj6Var3, null, (byte) 0);
                    k93Var.m6083l0(c0794vd3);
                    obj3 = c0794vd3;
                }
                int i11 = i3 >> 3;
                int i12 = i8 << 3;
                ni0.m7558l(bj6Var3, str, (m83) obj3, k93Var);
                ef5 ef5VarM12515L2 = y95.m12515L(l86Var3, k93Var, 8);
                se7Var = l86Var3.f19399y;
                za4Var = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                if (za4Var != null) {
                    obj4 = za4Var.f43073b;
                } else {
                    obj4 = null;
                }
                i4 = i8 & 14;
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zM6070f = z5 | k93Var.m6070f(obj4);
                Object objM6051Q111 = k93Var.m6051Q();
                obj5 = objM6051Q111;
                if (zM6070f) {
                    za4Var2 = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                    if (za4Var2 != null) {
                        str2 = str;
                    } else {
                        str2 = str;
                    }
                    Object k96Var3 = new k96(str2);
                    k93Var.m6083l0(k96Var3);
                    obj5 = k96Var3;
                } else {
                    za4Var2 = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                    if (za4Var2 != null) {
                        str2 = str;
                    } else {
                        str2 = str;
                    }
                    Object k96Var4 = new k96(str2);
                    k93Var.m6083l0(k96Var4);
                    obj5 = k96Var4;
                }
                k96Var = (k96) obj5;
                y73VarM8835D = qp4.m8835D(k93Var);
                objM6051Q = k93Var.m6051Q();
                obj6 = objM6051Q;
                if (objM6051Q == obj19) {
                    Object objM7578z2 = ni0.m7578z(k93Var);
                    k93Var.m6083l0(objM7578z2);
                    obj6 = objM7578z2;
                }
                zo1Var = (zo1) obj6;
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Object objM6051Q112 = k93Var.m6051Q();
                obj7 = objM6051Q112;
                if (z6) {
                    Object objM4847q3 = i15.m4847q(null);
                    k93Var.m6083l0(objM4847q3);
                    obj7 = objM4847q3;
                } else {
                    Object objM4847q4 = i15.m4847q(null);
                    k93Var.m6083l0(objM4847q4);
                    obj7 = objM4847q4;
                }
                ef5Var2 = (ef5) obj7;
                if (i4 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                Object objM6051Q113 = k93Var.m6051Q();
                obj8 = objM6051Q113;
                if (z7) {
                    Object objM4847q5 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM4847q5);
                    obj8 = objM4847q5;
                } else {
                    Object objM4847q6 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM4847q6);
                    obj8 = objM4847q6;
                }
                ef5Var3 = (ef5) obj8;
                zM6070f2 = k93Var.m6070f(l86Var3) | k93Var.m6070f(((C0943ze) ef5VarM3832u.getValue()).f43205c) | k93Var.m6070f(k96Var);
                Object objM6051Q114 = k93Var.m6051Q();
                if (zM6070f2) {
                    Object objM5373w2 = iz1.m5373w(new C0203fe(se7Var, k96Var, ef5VarM3832u, (byte) 0));
                    k93Var.m6083l0(objM5373w2);
                    obj9 = objM5373w2;
                } else {
                    Object objM5373w3 = iz1.m5373w(new C0203fe(se7Var, k96Var, ef5VarM3832u, (byte) 0));
                    k93Var.m6083l0(objM5373w3);
                    obj9 = objM5373w3;
                }
                ef5VarM3830s = fy5.m3830s((ex2) obj9, jt4.m5872t(((C0943ze) ef5VarM3832u.getValue()).f43205c, (sa6) se7Var.f32186i.getValue(), k96Var), k93Var, 0);
                objM4851u = i15.m4851u(n83Var, k93Var);
                boolean zM6074h16 = k93Var.m6074h(c0131df3);
                if (i4 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zM6074h16 | z8;
                Object objM6051Q115 = k93Var.m6051Q();
                if (z9) {
                    Object c0905yd2 = new C0905yd(c0131df3, str, null, (byte) 0);
                    k93Var.m6083l0(c0905yd2);
                    obj10 = c0905yd2;
                } else {
                    Object c0905yd3 = new C0905yd(c0131df3, str, null, (byte) 0);
                    k93Var.m6083l0(c0905yd3);
                    obj10 = c0905yd3;
                }
                ni0.m7558l(str, c0131df3, (m83) obj10, k93Var);
                zM6074h2 = k93Var.m6074h(c0131df3) | k93Var.m6070f(objM4851u);
                Object objM6051Q116 = k93Var.m6051Q();
                obj11 = objM6051Q116;
                if (zM6074h2) {
                    Object c0520o2 = new C0520o(c0131df3, objM4851u, null, (byte) 4);
                    k93Var.m6083l0(c0520o2);
                    obj11 = c0520o2;
                } else {
                    Object c0520o3 = new C0520o(c0131df3, objM4851u, null, (byte) 4);
                    k93Var.m6083l0(c0520o3);
                    obj11 = c0520o3;
                }
                ni0.m7556k((m83) obj11, k93Var, c0131df3);
                C0943ze c0943ze2 = (C0943ze) ef5VarM3832u.getValue();
                lh6 lh6Var2 = (lh6) ef5VarM12515L2.getValue();
                if (((k59) ef5VarM3830s.getValue()) == k59.f17347j) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zM6074h3 = k93Var.m6074h(c0131df3);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6074h3) {
                    objM6051Q2 = new C0673s3(0, c0131df3, C0131df.class, "loadMore", "loadMore()V", 0, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new C0673s3(0, c0131df3, C0131df.class, "loadMore", "loadMore()V", 0, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                }
                x83Var = (x83) objM6051Q2;
                zM6074h4 = k93Var.m6074h(c0131df3);
                c0131df4 = c0131df3;
                objM6051Q3 = k93Var.m6051Q();
                if (zM6074h4) {
                    objM6051Q3 = new C0673s3(0, c0131df4, C0131df.class, "loadAllTracks", "loadAllTracks()V", 0, (byte) 6);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new C0673s3(0, c0131df4, C0131df.class, "loadAllTracks", "loadAllTracks()V", 0, (byte) 6);
                    k93Var.m6083l0(objM6051Q3);
                }
                w83 w83Var4 = (x83) objM6051Q3;
                zM6074h5 = k93Var.m6074h(c0131df4);
                objM6051Q4 = k93Var.m6051Q();
                if (zM6074h5) {
                    objM6051Q4 = new C0015ae(0, c0131df4, C0131df.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 0);
                    k93Var.m6083l0(objM6051Q4);
                } else {
                    objM6051Q4 = new C0015ae(0, c0131df4, C0131df.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 0);
                    k93Var.m6083l0(objM6051Q4);
                }
                w73 w73Var9 = (w73) objM6051Q4;
                zM6074h6 = k93Var.m6074h(c0131df4);
                objM6051Q5 = k93Var.m6051Q();
                if (zM6074h6) {
                    objM6051Q5 = new C0673s3(0, c0131df4, C0131df.class, "toggleSaved", "toggleSaved()V", 0, (byte) 7);
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    objM6051Q5 = new C0673s3(0, c0131df4, C0131df.class, "toggleSaved", "toggleSaved()V", 0, (byte) 7);
                    k93Var.m6083l0(objM6051Q5);
                }
                w83 w83Var5 = (x83) objM6051Q5;
                if (za4Var5 == null) {
                    k93Var.m6065c0(-352300626);
                    k93Var.m6090p(false);
                    x83Var = x83Var;
                    z11 = false;
                    w73Var2 = null;
                } else {
                    k93Var.m6065c0(-352300625);
                    zM6074h7 = k93Var.m6074h(bj6Var3) | k93Var.m6074h(za4Var5) | k93Var.m6074h(c0866xb3);
                    Object objM6051Q117 = k93Var.m6051Q();
                    if (zM6074h7) {
                        z11 = false;
                        Object c0053bc3 = new C0053bc(bj6Var3, za4Var5, c0866xb3, (byte) 0);
                        k93Var.m6083l0(c0053bc3);
                        obj12 = c0053bc3;
                    } else {
                        z11 = false;
                        Object c0053bc4 = new C0053bc(bj6Var3, za4Var5, c0866xb3, (byte) 0);
                        k93Var.m6083l0(c0053bc4);
                        obj12 = c0053bc4;
                    }
                    k93Var.m6090p(z11);
                    w73Var2 = (w73) obj12;
                }
                zM6074h8 = k93Var.m6074h(v78Var3);
                objM6051Q6 = k93Var.m6051Q();
                if (zM6074h8) {
                    objM6051Q6 = new C0308i8(2, v78Var3, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1);
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    objM6051Q6 = new C0308i8(2, v78Var3, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1);
                    k93Var.m6083l0(objM6051Q6);
                }
                w83 w83Var6 = (x83) objM6051Q6;
                zM6074h9 = k93Var.m6074h(c0131df4);
                Object objM6051Q27 = k93Var.m6051Q();
                obj13 = objM6051Q27;
                if (zM6074h9) {
                    Object c0928z2 = new C0928z(c0131df4, (byte) 2);
                    k93Var.m6083l0(c0928z2);
                    obj13 = c0928z2;
                } else {
                    Object c0928z3 = new C0928z(c0131df4, (byte) 2);
                    k93Var.m6083l0(c0928z3);
                    obj13 = c0928z3;
                }
                m83 m83Var5 = (m83) obj13;
                boolean zM6074h17 = k93Var.m6074h(c0131df4);
                if (i4 == 4) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                zM6074h10 = zM6074h17 | z12 | k93Var.m6074h(l86Var3);
                Object objM6051Q28 = k93Var.m6051Q();
                obj14 = objM6051Q28;
                if (zM6074h10) {
                    Object c0053bc5 = new C0053bc(c0131df4, str, l86Var3, (byte) 1);
                    k93Var.m6083l0(c0053bc5);
                    obj14 = c0053bc5;
                } else {
                    Object c0053bc6 = new C0053bc(c0131df4, str, l86Var3, (byte) 1);
                    k93Var.m6083l0(c0053bc6);
                    obj14 = c0053bc6;
                }
                w73 w73Var10 = (w73) obj14;
                w73 w73Var11 = (w73) x83Var;
                w73 w73Var12 = (w73) w83Var4;
                w73 w73Var13 = (w73) w83Var5;
                boolean zM6070f11 = k93Var.m6070f(ef5Var3) | k93Var.m6074h(zo1Var) | k93Var.m6070f(ef5Var2) | k93Var.m6074h(v78Var3);
                l86 l86Var6 = l86Var3;
                if (i4 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zM6070f3 = zM6070f11 | z13 | k93Var.m6070f(y73VarM8835D);
                Object objM6051Q29 = k93Var.m6051Q();
                if (zM6070f3) {
                    bj6Var4 = bj6Var3;
                    nn1Var = null;
                    b = 0;
                    c0682sc = new C0682sc(zo1Var, ef5Var3, v78Var3, str, y73VarM8835D, ef5Var2, (byte) 0);
                    k93Var.m6083l0(c0682sc);
                } else {
                    bj6Var4 = bj6Var3;
                    nn1Var = null;
                    b = 0;
                    c0682sc = new C0682sc(zo1Var, ef5Var3, v78Var3, str, y73VarM8835D, ef5Var2, (byte) 0);
                    k93Var.m6083l0(c0682sc);
                }
                w73 w73Var14 = (w73) c0682sc;
                zM6074h11 = k93Var.m6074h(ig9Var4);
                Object objM6051Q210 = k93Var.m6051Q();
                obj15 = objM6051Q210;
                if (zM6074h11) {
                    Object c0868xd4 = new C0868xd(ig9Var4, nn1Var, b);
                    k93Var.m6083l0(c0868xd4);
                    obj15 = c0868xd4;
                } else {
                    Object c0868xd5 = new C0868xd(ig9Var4, nn1Var, b);
                    k93Var.m6083l0(c0868xd5);
                    obj15 = c0868xd5;
                }
                m83 m83Var6 = (m83) obj15;
                zM6074h12 = k93Var.m6074h(ig9Var4);
                Object objM6051Q211 = k93Var.m6051Q();
                if (zM6074h12) {
                    b2 = 1;
                    Object c0868xd6 = new C0868xd(ig9Var4, nn1Var, (byte) 1);
                    k93Var.m6083l0(c0868xd6);
                    obj16 = c0868xd6;
                } else {
                    b2 = 1;
                    Object c0868xd7 = new C0868xd(ig9Var4, nn1Var, (byte) 1);
                    k93Var.m6083l0(c0868xd7);
                    obj16 = c0868xd7;
                }
                m83 m83Var7 = (m83) obj16;
                zM6074h13 = k93Var.m6074h(ig9Var4);
                Object objM6051Q212 = k93Var.m6051Q();
                obj17 = objM6051Q212;
                if (zM6074h13) {
                    Object c0868xd8 = new C0868xd(ig9Var4, nn1Var, (byte) 2);
                    k93Var.m6083l0(c0868xd8);
                    obj17 = c0868xd8;
                } else {
                    Object c0868xd9 = new C0868xd(ig9Var4, nn1Var, (byte) 2);
                    k93Var.m6083l0(c0868xd9);
                    obj17 = c0868xd9;
                }
                z14 = b;
                m7480j(c0943ze2, z10, f, w73Var, y73Var, y73Var2, m83Var5, w73Var10, w73Var11, w73Var12, w73Var9, w73Var13, w73Var14, m83Var6, m83Var7, (m83) obj17, lh6Var2, (m83) w83Var6, w73Var2, z3, z4, m83Var, k93Var, C0943ze.f43202m | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), i11 & 112);
                str3 = (String) ef5Var2.getValue();
                if (str3 == null) {
                    k93Var.m6065c0(-350708435);
                    k93Var.m6090p(z14);
                } else {
                    k93Var.m6065c0(-350708434);
                    long jM5801h2 = jo7.m5801h(4279900698L);
                    zM6070f4 = k93Var.m6070f(ef5Var2);
                    Object objM6051Q213 = k93Var.m6051Q();
                    obj18 = objM6051Q213;
                    if (zM6070f4) {
                        Object c0126da2 = new C0126da(ef5Var2, (byte) 7);
                        k93Var.m6083l0(c0126da2);
                        obj18 = c0126da2;
                    } else {
                        Object c0126da3 = new C0126da(ef5Var2, (byte) 7);
                        k93Var.m6083l0(c0126da3);
                        obj18 = c0126da3;
                    }
                    ld0.m6748a((w73) obj18, e72.m2831y(112366555, new C0347jc(ef5Var2, b2), k93Var), null, null, null, e72.m2831y(-1159377952, new C0239gd(str3, z14 ? (byte) 1 : (byte) 0), k93Var), null, jM5801h2, 0L, 0L, 0L, null, k93Var, 102236208, 0, 16060);
                    k93Var.m6090p(z14);
                }
                c0131df2 = c0131df4;
                ig9Var2 = ig9Var4;
                v78Var2 = v78Var3;
                bj6Var2 = bj6Var4;
                l86Var2 = l86Var6;
                c0866xb2 = c0866xb3;
            } else {
                z = z15;
            }
            z2 = false;
            zM64r = a25.m64r(list, j, z, eb2Var, z2);
            if (za4Var5 == null) {
                z3 = zM64r;
                z4 = false;
            } else {
                z3 = zM64r;
                z4 = false;
            }
            zM6074h = k93Var.m6074h(bj6Var3);
            Object objM6051Q118 = k93Var.m6051Q();
            if (zM6074h) {
                Object c0794vd4 = new C0794vd(bj6Var3, null, (byte) 0);
                k93Var.m6083l0(c0794vd4);
                obj3 = c0794vd4;
            } else {
                Object c0794vd5 = new C0794vd(bj6Var3, null, (byte) 0);
                k93Var.m6083l0(c0794vd5);
                obj3 = c0794vd5;
            }
            int i13 = i3 >> 3;
            int i14 = i8 << 3;
            ni0.m7558l(bj6Var3, str, (m83) obj3, k93Var);
            ef5 ef5VarM12515L3 = y95.m12515L(l86Var3, k93Var, 8);
            se7Var = l86Var3.f19399y;
            za4Var = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
            if (za4Var != null) {
                obj4 = za4Var.f43073b;
            } else {
                obj4 = null;
            }
            i4 = i8 & 14;
            if (i4 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            zM6070f = z5 | k93Var.m6070f(obj4);
            Object objM6051Q119 = k93Var.m6051Q();
            obj5 = objM6051Q119;
            if (zM6070f) {
                za4Var2 = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                if (za4Var2 != null) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                Object k96Var5 = new k96(str2);
                k93Var.m6083l0(k96Var5);
                obj5 = k96Var5;
            } else {
                za4Var2 = ((C0943ze) ef5VarM3832u.getValue()).f43203a;
                if (za4Var2 != null) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                Object k96Var6 = new k96(str2);
                k93Var.m6083l0(k96Var6);
                obj5 = k96Var6;
            }
            k96Var = (k96) obj5;
            y73VarM8835D = qp4.m8835D(k93Var);
            objM6051Q = k93Var.m6051Q();
            obj6 = objM6051Q;
            if (objM6051Q == obj19) {
                Object objM7578z3 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM7578z3);
                obj6 = objM7578z3;
            }
            zo1Var = (zo1) obj6;
            if (i4 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            Object objM6051Q1110 = k93Var.m6051Q();
            obj7 = objM6051Q1110;
            if (z6) {
                Object objM4847q7 = i15.m4847q(null);
                k93Var.m6083l0(objM4847q7);
                obj7 = objM4847q7;
            } else {
                Object objM4847q8 = i15.m4847q(null);
                k93Var.m6083l0(objM4847q8);
                obj7 = objM4847q8;
            }
            ef5Var2 = (ef5) obj7;
            if (i4 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            Object objM6051Q1111 = k93Var.m6051Q();
            obj8 = objM6051Q1111;
            if (z7) {
                Object objM4847q9 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM4847q9);
                obj8 = objM4847q9;
            } else {
                Object objM4847q10 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM4847q10);
                obj8 = objM4847q10;
            }
            ef5Var3 = (ef5) obj8;
            zM6070f2 = k93Var.m6070f(l86Var3) | k93Var.m6070f(((C0943ze) ef5VarM3832u.getValue()).f43205c) | k93Var.m6070f(k96Var);
            Object objM6051Q1112 = k93Var.m6051Q();
            if (zM6070f2) {
                Object objM5373w4 = iz1.m5373w(new C0203fe(se7Var, k96Var, ef5VarM3832u, (byte) 0));
                k93Var.m6083l0(objM5373w4);
                obj9 = objM5373w4;
            } else {
                Object objM5373w5 = iz1.m5373w(new C0203fe(se7Var, k96Var, ef5VarM3832u, (byte) 0));
                k93Var.m6083l0(objM5373w5);
                obj9 = objM5373w5;
            }
            ef5VarM3830s = fy5.m3830s((ex2) obj9, jt4.m5872t(((C0943ze) ef5VarM3832u.getValue()).f43205c, (sa6) se7Var.f32186i.getValue(), k96Var), k93Var, 0);
            objM4851u = i15.m4851u(n83Var, k93Var);
            boolean zM6074h18 = k93Var.m6074h(c0131df3);
            if (i4 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = zM6074h18 | z8;
            Object objM6051Q1113 = k93Var.m6051Q();
            if (z9) {
                Object c0905yd4 = new C0905yd(c0131df3, str, null, (byte) 0);
                k93Var.m6083l0(c0905yd4);
                obj10 = c0905yd4;
            } else {
                Object c0905yd5 = new C0905yd(c0131df3, str, null, (byte) 0);
                k93Var.m6083l0(c0905yd5);
                obj10 = c0905yd5;
            }
            ni0.m7558l(str, c0131df3, (m83) obj10, k93Var);
            zM6074h2 = k93Var.m6074h(c0131df3) | k93Var.m6070f(objM4851u);
            Object objM6051Q1114 = k93Var.m6051Q();
            obj11 = objM6051Q1114;
            if (zM6074h2) {
                Object c0520o4 = new C0520o(c0131df3, objM4851u, null, (byte) 4);
                k93Var.m6083l0(c0520o4);
                obj11 = c0520o4;
            } else {
                Object c0520o5 = new C0520o(c0131df3, objM4851u, null, (byte) 4);
                k93Var.m6083l0(c0520o5);
                obj11 = c0520o5;
            }
            ni0.m7556k((m83) obj11, k93Var, c0131df3);
            C0943ze c0943ze3 = (C0943ze) ef5VarM3832u.getValue();
            lh6 lh6Var3 = (lh6) ef5VarM12515L3.getValue();
            if (((k59) ef5VarM3830s.getValue()) == k59.f17347j) {
                z10 = true;
            } else {
                z10 = false;
            }
            zM6074h3 = k93Var.m6074h(c0131df3);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6074h3) {
                objM6051Q2 = new C0673s3(0, c0131df3, C0131df.class, "loadMore", "loadMore()V", 0, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new C0673s3(0, c0131df3, C0131df.class, "loadMore", "loadMore()V", 0, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            x83Var = (x83) objM6051Q2;
            zM6074h4 = k93Var.m6074h(c0131df3);
            c0131df4 = c0131df3;
            objM6051Q3 = k93Var.m6051Q();
            if (zM6074h4) {
                objM6051Q3 = new C0673s3(0, c0131df4, C0131df.class, "loadAllTracks", "loadAllTracks()V", 0, (byte) 6);
                k93Var.m6083l0(objM6051Q3);
            } else {
                objM6051Q3 = new C0673s3(0, c0131df4, C0131df.class, "loadAllTracks", "loadAllTracks()V", 0, (byte) 6);
                k93Var.m6083l0(objM6051Q3);
            }
            w83 w83Var7 = (x83) objM6051Q3;
            zM6074h5 = k93Var.m6074h(c0131df4);
            objM6051Q4 = k93Var.m6051Q();
            if (zM6074h5) {
                objM6051Q4 = new C0015ae(0, c0131df4, C0131df.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 0);
                k93Var.m6083l0(objM6051Q4);
            } else {
                objM6051Q4 = new C0015ae(0, c0131df4, C0131df.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 0);
                k93Var.m6083l0(objM6051Q4);
            }
            w73 w73Var15 = (w73) objM6051Q4;
            zM6074h6 = k93Var.m6074h(c0131df4);
            objM6051Q5 = k93Var.m6051Q();
            if (zM6074h6) {
                objM6051Q5 = new C0673s3(0, c0131df4, C0131df.class, "toggleSaved", "toggleSaved()V", 0, (byte) 7);
                k93Var.m6083l0(objM6051Q5);
            } else {
                objM6051Q5 = new C0673s3(0, c0131df4, C0131df.class, "toggleSaved", "toggleSaved()V", 0, (byte) 7);
                k93Var.m6083l0(objM6051Q5);
            }
            w83 w83Var8 = (x83) objM6051Q5;
            if (za4Var5 == null) {
                k93Var.m6065c0(-352300626);
                k93Var.m6090p(false);
                x83Var = x83Var;
                z11 = false;
                w73Var2 = null;
            } else {
                k93Var.m6065c0(-352300625);
                zM6074h7 = k93Var.m6074h(bj6Var3) | k93Var.m6074h(za4Var5) | k93Var.m6074h(c0866xb3);
                Object objM6051Q1115 = k93Var.m6051Q();
                if (zM6074h7) {
                    z11 = false;
                    Object c0053bc7 = new C0053bc(bj6Var3, za4Var5, c0866xb3, (byte) 0);
                    k93Var.m6083l0(c0053bc7);
                    obj12 = c0053bc7;
                } else {
                    z11 = false;
                    Object c0053bc8 = new C0053bc(bj6Var3, za4Var5, c0866xb3, (byte) 0);
                    k93Var.m6083l0(c0053bc8);
                    obj12 = c0053bc8;
                }
                k93Var.m6090p(z11);
                w73Var2 = (w73) obj12;
            }
            zM6074h8 = k93Var.m6074h(v78Var3);
            objM6051Q6 = k93Var.m6051Q();
            if (zM6074h8) {
                objM6051Q6 = new C0308i8(2, v78Var3, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1);
                k93Var.m6083l0(objM6051Q6);
            } else {
                objM6051Q6 = new C0308i8(2, v78Var3, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1);
                k93Var.m6083l0(objM6051Q6);
            }
            w83 w83Var9 = (x83) objM6051Q6;
            zM6074h9 = k93Var.m6074h(c0131df4);
            Object objM6051Q214 = k93Var.m6051Q();
            obj13 = objM6051Q214;
            if (zM6074h9) {
                Object c0928z4 = new C0928z(c0131df4, (byte) 2);
                k93Var.m6083l0(c0928z4);
                obj13 = c0928z4;
            } else {
                Object c0928z5 = new C0928z(c0131df4, (byte) 2);
                k93Var.m6083l0(c0928z5);
                obj13 = c0928z5;
            }
            m83 m83Var8 = (m83) obj13;
            boolean zM6074h19 = k93Var.m6074h(c0131df4);
            if (i4 == 4) {
                z12 = true;
            } else {
                z12 = z11;
            }
            zM6074h10 = zM6074h19 | z12 | k93Var.m6074h(l86Var3);
            Object objM6051Q215 = k93Var.m6051Q();
            obj14 = objM6051Q215;
            if (zM6074h10) {
                Object c0053bc9 = new C0053bc(c0131df4, str, l86Var3, (byte) 1);
                k93Var.m6083l0(c0053bc9);
                obj14 = c0053bc9;
            } else {
                Object c0053bc10 = new C0053bc(c0131df4, str, l86Var3, (byte) 1);
                k93Var.m6083l0(c0053bc10);
                obj14 = c0053bc10;
            }
            w73 w73Var16 = (w73) obj14;
            w73 w73Var17 = (w73) x83Var;
            w73 w73Var18 = (w73) w83Var7;
            w73 w73Var19 = (w73) w83Var8;
            boolean zM6070f12 = k93Var.m6070f(ef5Var3) | k93Var.m6074h(zo1Var) | k93Var.m6070f(ef5Var2) | k93Var.m6074h(v78Var3);
            l86 l86Var7 = l86Var3;
            if (i4 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zM6070f3 = zM6070f12 | z13 | k93Var.m6070f(y73VarM8835D);
            Object objM6051Q216 = k93Var.m6051Q();
            if (zM6070f3) {
                bj6Var4 = bj6Var3;
                nn1Var = null;
                b = 0;
                c0682sc = new C0682sc(zo1Var, ef5Var3, v78Var3, str, y73VarM8835D, ef5Var2, (byte) 0);
                k93Var.m6083l0(c0682sc);
            } else {
                bj6Var4 = bj6Var3;
                nn1Var = null;
                b = 0;
                c0682sc = new C0682sc(zo1Var, ef5Var3, v78Var3, str, y73VarM8835D, ef5Var2, (byte) 0);
                k93Var.m6083l0(c0682sc);
            }
            w73 w73Var110 = (w73) c0682sc;
            zM6074h11 = k93Var.m6074h(ig9Var4);
            Object objM6051Q217 = k93Var.m6051Q();
            obj15 = objM6051Q217;
            if (zM6074h11) {
                Object c0868xd10 = new C0868xd(ig9Var4, nn1Var, b);
                k93Var.m6083l0(c0868xd10);
                obj15 = c0868xd10;
            } else {
                Object c0868xd11 = new C0868xd(ig9Var4, nn1Var, b);
                k93Var.m6083l0(c0868xd11);
                obj15 = c0868xd11;
            }
            m83 m83Var9 = (m83) obj15;
            zM6074h12 = k93Var.m6074h(ig9Var4);
            Object objM6051Q218 = k93Var.m6051Q();
            if (zM6074h12) {
                b2 = 1;
                Object c0868xd12 = new C0868xd(ig9Var4, nn1Var, (byte) 1);
                k93Var.m6083l0(c0868xd12);
                obj16 = c0868xd12;
            } else {
                b2 = 1;
                Object c0868xd13 = new C0868xd(ig9Var4, nn1Var, (byte) 1);
                k93Var.m6083l0(c0868xd13);
                obj16 = c0868xd13;
            }
            m83 m83Var10 = (m83) obj16;
            zM6074h13 = k93Var.m6074h(ig9Var4);
            Object objM6051Q219 = k93Var.m6051Q();
            obj17 = objM6051Q219;
            if (zM6074h13) {
                Object c0868xd14 = new C0868xd(ig9Var4, nn1Var, (byte) 2);
                k93Var.m6083l0(c0868xd14);
                obj17 = c0868xd14;
            } else {
                Object c0868xd15 = new C0868xd(ig9Var4, nn1Var, (byte) 2);
                k93Var.m6083l0(c0868xd15);
                obj17 = c0868xd15;
            }
            z14 = b;
            m7480j(c0943ze3, z10, f, w73Var, y73Var, y73Var2, m83Var8, w73Var16, w73Var17, w73Var18, w73Var15, w73Var19, w73Var110, m83Var9, m83Var10, (m83) obj17, lh6Var3, (m83) w83Var9, w73Var2, z3, z4, m83Var, k93Var, C0943ze.f43202m | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (i14 & 458752), i13 & 112);
            str3 = (String) ef5Var2.getValue();
            if (str3 == null) {
                k93Var.m6065c0(-350708435);
                k93Var.m6090p(z14);
            } else {
                k93Var.m6065c0(-350708434);
                long jM5801h3 = jo7.m5801h(4279900698L);
                zM6070f4 = k93Var.m6070f(ef5Var2);
                Object objM6051Q2110 = k93Var.m6051Q();
                obj18 = objM6051Q2110;
                if (zM6070f4) {
                    Object c0126da4 = new C0126da(ef5Var2, (byte) 7);
                    k93Var.m6083l0(c0126da4);
                    obj18 = c0126da4;
                } else {
                    Object c0126da5 = new C0126da(ef5Var2, (byte) 7);
                    k93Var.m6083l0(c0126da5);
                    obj18 = c0126da5;
                }
                ld0.m6748a((w73) obj18, e72.m2831y(112366555, new C0347jc(ef5Var2, b2), k93Var), null, null, null, e72.m2831y(-1159377952, new C0239gd(str3, z14 ? (byte) 1 : (byte) 0), k93Var), null, jM5801h3, 0L, 0L, 0L, null, k93Var, 102236208, 0, 16060);
                k93Var.m6090p(z14);
            }
            c0131df2 = c0131df4;
            ig9Var2 = ig9Var4;
            v78Var2 = v78Var3;
            bj6Var2 = bj6Var4;
            l86Var2 = l86Var7;
            c0866xb2 = c0866xb3;
        } else {
            k93Var.m6056W();
            c0131df2 = c0131df;
            l86Var2 = l86Var;
            ig9Var2 = ig9Var;
            v78Var2 = v78Var;
            c0866xb2 = c0866xb;
            bj6Var2 = bj6Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, f, w73Var, y73Var, y73Var2, n83Var, c0131df2, l86Var2, ig9Var2, v78Var2, c0866xb2, bj6Var2, m83Var, i) { // from class: md

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f22016i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f22017j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f22018k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ y73 f22019l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ y73 f22020m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ n83 f22021n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ C0131df f22022o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ l86 f22023p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ ig9 f22024q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ v78 f22025r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ C0866xb f22026s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ bj6 f22027t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ m83 f22028u;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj20, Object obj21) {
                    ((Integer) obj21).getClass();
                    int iM4828F = i15.m4828F(1);
                    AbstractC0498ne.m7479i(this.f22016i, this.f22017j, this.f22018k, this.f22019l, this.f22020m, this.f22021n, this.f22022o, this.f22023p, this.f22024q, this.f22025r, this.f22026s, this.f22027t, this.f22028u, (k93) obj20, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:234:0x03dd A[PHI: r5
  0x03dd: PHI (r5v24 java.lang.String) = (r5v23 java.lang.String), (r5v36 java.lang.String) binds: [B:218:0x03a7, B:225:0x03b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:288:0x0591  */
    /* JADX WARN: Code duplicated, block: B:289:0x0594  */
    /* JADX WARN: Code duplicated, block: B:293:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:296:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:297:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:301:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:304:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:305:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:309:0x05db  */
    /* JADX WARN: Code duplicated, block: B:312:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:313:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:317:0x05f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:321:0x0604  */
    /* JADX WARN: Code duplicated, block: B:327:0x0645  */
    /* JADX WARN: Code duplicated, block: B:332:0x067b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0688  */
    /* JADX WARN: Code duplicated, block: B:336:0x068d  */
    /* JADX WARN: Code duplicated, block: B:339:0x069f  */
    /* JADX WARN: Code duplicated, block: B:341:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:345:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:349:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:352:0x075d  */
    /* JADX WARN: Code duplicated, block: B:354:0x0763  */
    /* JADX WARN: Code duplicated, block: B:357:0x0790  */
    /* JADX WARN: Code duplicated, block: B:358:0x079c  */
    /* JADX WARN: Code duplicated, block: B:362:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:365:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:366:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:375:0x0827  */
    /* JADX WARN: Code duplicated, block: B:378:0x083a  */
    /* JADX WARN: Code duplicated, block: B:379:0x083c  */
    /* JADX WARN: Code duplicated, block: B:382:0x0859  */
    /* JADX WARN: Code duplicated, block: B:383:0x085b  */
    /* JADX WARN: Code duplicated, block: B:386:0x087b  */
    /* JADX WARN: Code duplicated, block: B:387:0x087e  */
    /* JADX WARN: Code duplicated, block: B:390:0x088c  */
    /* JADX WARN: Code duplicated, block: B:391:0x088e  */
    /* JADX WARN: Code duplicated, block: B:394:0x089a  */
    /* JADX WARN: Code duplicated, block: B:395:0x089c  */
    /* JADX WARN: Code duplicated, block: B:398:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:399:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:402:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:403:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:406:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:407:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:410:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:411:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:414:0x08db  */
    /* JADX WARN: Code duplicated, block: B:415:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:418:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:419:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:422:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:423:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:426:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:427:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:432:0x0935  */
    /* JADX WARN: Code duplicated, block: B:437:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:441:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:444:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:445:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:447:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:450:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:451:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:455:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:465:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:470:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:473:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:529:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:532:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:534:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:536:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:539:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:543:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:544:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:547:0x0c51 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:549:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:552:0x0c71  */
    /* JADX WARN: Code duplicated, block: B:556:0x0c82  */
    /* JADX WARN: Code duplicated, block: B:557:0x0c94  */
    /* JADX WARN: Code duplicated, block: B:559:0x0ca4  */
    /* JADX WARN: Code duplicated, block: B:561:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:562:0x0cab  */
    /* JADX WARN: Code duplicated, block: B:564:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:566:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:569:0x0cca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:570:0x0ccc  */
    /* JADX WARN: Code duplicated, block: B:573:0x0cdc  */
    /* JADX WARN: Code duplicated, block: B:584:0x0d0d  */
    /* JADX WARN: Code duplicated, block: B:587:0x0d1f  */
    /* JADX WARN: Code duplicated, block: B:598:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:601:0x0d5b  */
    /* JADX WARN: Code duplicated, block: B:613:0x0d8f  */
    /* JADX WARN: Code duplicated, block: B:616:0x0da4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:618:0x0da8  */
    /* JADX WARN: Code duplicated, block: B:621:0x0dcd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:623:0x0dd2  */
    /* JADX WARN: Code duplicated, block: B:627:0x0e25  */
    /* JADX WARN: Code duplicated, block: B:628:0x0e30  */
    /* JADX WARN: Code duplicated, block: B:631:0x0e44  */
    /* JADX WARN: Code duplicated, block: B:637:0x0e58  */
    /* JADX WARN: Code duplicated, block: B:639:0x0e5c  */
    /* JADX WARN: Code duplicated, block: B:649:0x0e7d  */
    /* JADX WARN: Code duplicated, block: B:652:0x0e94  */
    /* JADX WARN: Code duplicated, block: B:654:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:667:0x0e52 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r100v0, types: [k93] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [w73] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String, nn1] */
    /* JADX WARN: Type inference failed for: r17v13, types: [k93] */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v34, types: [wn2] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60, types: [w73] */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v46, types: [w73] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v90 */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v104, types: [y73] */
    /* JADX WARN: Type inference failed for: r5v151 */
    /* JADX WARN: Type inference failed for: r6v78, types: [y73] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v30, types: [k93] */
    /* JADX WARN: Type inference failed for: r7v31, types: [k93] */
    /* JADX WARN: Type inference failed for: r7v32, types: [y73] */
    /* JADX WARN: Type inference failed for: r7v39, types: [k93] */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r9v17, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v19, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX INFO: renamed from: j */
    public static final void m7480j(final C0943ze c0943ze, final boolean z, final float f, final w73 w73Var, final y73 y73Var, final y73 y73Var2, final m83 m83Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, final w73 w73Var7, final m83 m83Var2, final m83 m83Var3, final m83 m83Var4, final lh6 lh6Var, final m83 m83Var5, final w73 w73Var8, final boolean z2, final boolean z3, final m83 m83Var6, k93 k93Var, final int i, final int i2) {
        Object obj;
        Object obj2;
        ?? arrayList;
        int i3;
        String str;
        ?? r3;
        Object objM271b;
        Object c0240ge;
        char c;
        String str2;
        int i4;
        int i5;
        ef5 ef5Var;
        C0769up c0769up;
        C0943ze c0943ze2;
        C0769up c0769up2;
        yi4 yi4Var;
        ef5 ef5Var2;
        e42 e42Var;
        ce4 ce4Var;
        String str3;
        boolean zM6070f;
        Object obj3;
        ef5 ef5Var3;
        String str4;
        boolean zM6070f2;
        Object obj4;
        ef5 ef5Var4;
        String str5;
        boolean zM6070f3;
        Object obj5;
        ef5 ef5Var5;
        String str6;
        boolean zM6070f4;
        Object objM6051Q;
        String str7;
        final C0421lb c0421lb;
        boolean zM6070f5;
        Object objM6051Q2;
        ef5 ef5Var6;
        ef5 ef5Var7;
        ef5 ef5Var8;
        boolean zM6070f6;
        bc1 bc1Var;
        long jM5801h;
        float f2;
        Object objM13004D;
        dd3 dd3VarM4473a;
        Object objM6051Q3;
        Object obj6;
        ef5 ef5Var9;
        boolean zM6070f7;
        Object obj7;
        float fMo859r0;
        final ob5 ob5VarM7531R;
        boolean zM6038D;
        dc4 dc4Var;
        final ef5 ef5Var10;
        final ef5 ef5Var11;
        Object objM6051Q4;
        Object obj8;
        boolean zM6070f8;
        Object obj9;
        boolean z4;
        boolean z5;
        boolean z6;
        final ef5 ef5Var12;
        int i6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        final ef5 ef5Var13;
        boolean zM6074h;
        final ef5 ef5Var14;
        za4 za4Var;
        ef5 ef5Var15;
        kz2 kz2Var;
        List list;
        ef5 ef5Var16;
        C0943ze c0943ze3;
        Object obj10;
        kz2 kz2Var2;
        yi4 yi4Var2;
        ef5 ef5Var17;
        boolean zM6070f9;
        C0769up c0769up3;
        byte b;
        Object obj11;
        boolean zM6070f10;
        Object obj12;
        byte b2;
        String str8;
        int i7;
        byte b3;
        int i8;
        Object obj13;
        ?? r4;
        ef5 ef5Var18;
        Object obj14;
        ef5 ef5Var19;
        int i9;
        ?? r7;
        byte b4;
        C0769up c0769up4;
        int i10;
        byte b5;
        j39 j39VarM7482l;
        String str9;
        String str10;
        za4 za4Var2;
        ?? r12;
        boolean zM6070f11;
        Object obj15;
        int i11;
        ?? r11;
        ?? r5;
        ?? r6;
        boolean zM6070f12;
        char c2;
        Object obj16;
        ef5 ef5Var20;
        boolean zM6070f13;
        Object obj17;
        ef5 ef5Var21;
        za4 za4Var3;
        String str11;
        ?? r9;
        j39 j39VarM7483m;
        Iterator it;
        Object next;
        String str12;
        ef5 ef5Var22;
        boolean zM6070f14;
        Object objM6051Q5;
        Object obj18;
        za4 za4Var4;
        List list2;
        Object next2;
        ef5 ef5Var23;
        boolean zM6070f15;
        Object objM6051Q6;
        Object obj19;
        boolean z18;
        boolean z19;
        Object obj20;
        Object next3;
        Object next4;
        String str13;
        List list3;
        int i12;
        ?? r10;
        Object obj21;
        boolean zM6074h2;
        Object obj22;
        c0943ze.getClass();
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        m83Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        w73Var5.getClass();
        w73Var6.getClass();
        k93Var.m6067d0(-48000156);
        int i13 = (i & 6) == 0 ? ((i & 8) == 0 ? k93Var.m6070f(c0943ze) : k93Var.m6074h(c0943ze) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i13 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i13 |= k93Var.m6064c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i13 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i13 |= k93Var.m6074h(y73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i13 |= k93Var.m6074h(y73Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i13 |= k93Var.m6074h(m83Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i13 |= k93Var.m6074h(w73Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i13 |= k93Var.m6074h(w73Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i13 |= k93Var.m6074h(w73Var4) ? 536870912 : 268435456;
        }
        int i14 = (k93Var.m6074h(w73Var5) ? 4 : 2) | (k93Var.m6074h(w73Var6) ? 32 : 16) | (k93Var.m6074h(w73Var7) ? 256 : 128) | (k93Var.m6070f(m83Var2) ? 2048 : 1024) | (k93Var.m6070f(m83Var3) ? 16384 : 8192) | (k93Var.m6070f(m83Var4) ? 131072 : 65536) | (k93Var.m6070f(lh6Var) ? 1048576 : 524288) | (k93Var.m6070f(m83Var5) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var8) ? 67108864 : 33554432) | (k93Var.m6072g(z2) ? 536870912 : 268435456);
        int i15 = (i2 & 6) == 0 ? i2 | (k93Var.m6072g(z3) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i15 |= k93Var.m6074h(m83Var6) ? 32 : 16;
        }
        int i16 = i15;
        if (k93Var.m6053T(i13 & 1, ((i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i16 & 19) == 18) ? false : true)) {
            final za4 za4Var5 = c0943ze.f43203a;
            int i17 = i13 & 57344;
            boolean z20 = i17 == 16384;
            Object objM6051Q7 = k93Var.m6051Q();
            C0769up c0769up5 = ti1.f33974a;
            if (z20 || objM6051Q7 == c0769up5) {
                C0534od c0534od = new C0534od(y73Var, (byte) 1);
                k93Var.m6083l0(c0534od);
                obj = c0534od;
            } else {
                obj = objM6051Q7;
            }
            r49 r49VarM2088y = cr4.m2088y((y73) obj, k93Var);
            cr4.m2067c(r49VarM2088y, k93Var, 0);
            Object[] objArr = {za4Var5 != null ? za4Var5.f43073b : null};
            Object objM6051Q8 = k93Var.m6051Q();
            Object obj23 = objM6051Q8;
            if (objM6051Q8 == c0769up5) {
                C0450m3 c0450m3 = new C0450m3((byte) 20);
                k93Var.m6083l0(c0450m3);
                obj23 = c0450m3;
            }
            ef5 ef5Var24 = (ef5) cp4.m2007N(objArr, (w73) obj23, k93Var, 48);
            Object[] objArr2 = {za4Var5 != null ? za4Var5.f43073b : null};
            Object objM6051Q9 = k93Var.m6051Q();
            Object obj24 = objM6051Q9;
            if (objM6051Q9 == c0769up5) {
                C0450m3 c0450m4 = new C0450m3((byte) 21);
                k93Var.m6083l0(c0450m4);
                obj24 = c0450m4;
            }
            ef5 ef5Var25 = (ef5) cp4.m2007N(objArr2, (w73) obj24, k93Var, 48);
            Object[] objArr3 = {za4Var5 != null ? za4Var5.f43073b : null};
            Object objM6051Q10 = k93Var.m6051Q();
            Object obj25 = objM6051Q10;
            if (objM6051Q10 == c0769up5) {
                C0450m3 c0450m5 = new C0450m3((byte) 22);
                k93Var.m6083l0(c0450m5);
                obj25 = c0450m5;
            }
            ef5 ef5Var26 = (ef5) cp4.m2007N(objArr3, (w73) obj25, k93Var, 48);
            Object[] objArr4 = {za4Var5 != null ? za4Var5.f43073b : null};
            Object objM6051Q11 = k93Var.m6051Q();
            if (objM6051Q11 == c0769up5) {
                C0450m3 c0450m6 = new C0450m3((byte) 23);
                k93Var.m6083l0(c0450m6);
                obj2 = c0450m6;
            } else {
                obj2 = objM6051Q11;
            }
            final ef5 ef5Var27 = (ef5) cp4.m2007N(objArr4, (w73) obj2, k93Var, 48);
            boolean zM6070f16 = k93Var.m6070f(za4Var5 != null ? za4Var5.f43073b : null);
            Object objM6051Q12 = k93Var.m6051Q();
            Object obj26 = objM6051Q12;
            if (zM6070f16 || objM6051Q12 == c0769up5) {
                ky5 ky5VarM4847q = i15.m4847q(null);
                k93Var.m6083l0(ky5VarM4847q);
                obj26 = ky5VarM4847q;
            }
            ef5 ef5Var28 = (ef5) obj26;
            boolean zM6070f17 = k93Var.m6070f(za4Var5 != null ? za4Var5.f43073b : null);
            Object objM6051Q13 = k93Var.m6051Q();
            Object obj27 = objM6051Q13;
            if (zM6070f17 || objM6051Q13 == c0769up5) {
                ky5 ky5VarM4847q2 = i15.m4847q(null);
                k93Var.m6083l0(ky5VarM4847q2);
                obj27 = ky5VarM4847q2;
            }
            ef5 ef5Var29 = (ef5) obj27;
            boolean zM6070f18 = k93Var.m6070f(za4Var5) | k93Var.m6070f(c0943ze.f43204b);
            Object objM6051Q14 = k93Var.m6051Q();
            String str14 = "";
            if (zM6070f18 || objM6051Q14 == c0769up5) {
                if (za4Var5 == null) {
                    arrayList = wn2.f38991i;
                    i17 = i17;
                } else {
                    List list4 = za4Var5.f43085n;
                    if (list4.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(yb1.m12566V(za4Var5.f43078g, 10));
                        for (Iterator it2 = r3.iterator(); it2.hasNext(); it2 = it2) {
                            arrayList2.add(new C0568pa((String) it2.next(), "", "", za4Var5.f43074c));
                        }
                        list4 = arrayList2;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj28 : list4) {
                        List list5 = list4;
                        if (!nl8.m7654p0(((C0568pa) obj28).f26978a)) {
                            arrayList3.add(obj28);
                        }
                        list4 = list5;
                    }
                    List list6 = list4;
                    arrayList = new ArrayList(yb1.m12566V(arrayList3, 10));
                    int size = arrayList3.size();
                    int i18 = 0;
                    while (i18 < size) {
                        Object obj29 = arrayList3.get(i18);
                        int i19 = i18 + 1;
                        ArrayList arrayList4 = arrayList3;
                        C0568pa c0568pa = (C0568pa) obj29;
                        int i20 = size;
                        fb4 fb4Var = c0943ze.f43204b;
                        String str15 = str14;
                        fb4 fb4Var2 = (fb4Var == null || !z14.m12812k(fb4Var.f9151b, c0568pa.f26978a)) ? null : fb4Var;
                        String strM5641b = c0568pa.f26979b;
                        if (nl8.m7654p0(strM5641b)) {
                            if (fb4Var2 != null && (strM5641b = fb4Var2.f9150a) != null) {
                                if (nl8.m7654p0(strM5641b)) {
                                    strM5641b = null;
                                }
                                if (strM5641b != null) {
                                    i3 = i19;
                                }
                            }
                            String str16 = za4Var5.f43079h;
                            i3 = i19;
                            strM5641b = (list6.size() != 1 || nl8.m7654p0(str16)) ? null : str16;
                            if (strM5641b == null) {
                                strM5641b = jd4.m5641b(mc4.f21911u8, new Object[0]);
                            }
                        } else {
                            i3 = i19;
                        }
                        String str17 = c0568pa.f26980c;
                        if (nl8.m7654p0(str17)) {
                            String str18 = fb4Var2 != null ? fb4Var2.f9155f : null;
                            str17 = str18 == null ? str15 : str18;
                        }
                        arrayList.add(C0568pa.m8340a(c0568pa, strM5641b, str17, null, 9));
                        size = i20;
                        arrayList3 = arrayList4;
                        str14 = str15;
                        i18 = i3;
                    }
                }
                str = str14;
                k93Var.m6083l0(arrayList);
                r3 = arrayList;
            } else {
                ef5Var29 = ef5Var29;
                i17 = i17;
                str = "";
                r3 = objM6051Q14;
            }
            final List list7 = (List) r3;
            final kz2 kz2Var3 = (kz2) k93Var.m6078j(oj1.f25526i);
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
            boolean zM6070f19 = k93Var.m6070f(c0943ze.f43205c) | k93Var.m6070f((String) ef5Var25.getValue());
            Object objM6051Q15 = k93Var.m6051Q();
            Object obj30 = objM6051Q15;
            if (zM6070f19 || objM6051Q15 == c0769up5) {
                ArrayList arrayListM2507z = ds7.m2507z((String) ef5Var25.getValue(), c0943ze.f43205c);
                k93Var.m6083l0(arrayListM2507z);
                obj30 = arrayListM2507z;
            }
            final List list8 = (List) obj30;
            boolean zM6070f20 = k93Var.m6070f(yi4VarM322a);
            Object objM6051Q16 = k93Var.m6051Q();
            if (zM6070f20 || objM6051Q16 == c0769up5) {
                objM271b = ae8.m271b(new C0128dc(yi4VarM322a, (byte) 1));
                k93Var.m6083l0(objM271b);
            } else {
                objM271b = objM6051Q16;
            }
            jg8 jg8Var = (jg8) objM271b;
            Boolean bool = (Boolean) jg8Var.getValue();
            bool.getClass();
            Object[] objArr5 = {bool, Boolean.valueOf(m7484n(ef5Var24)), Boolean.valueOf(c0943ze.f43209g), Boolean.valueOf(c0943ze.f43207e), Boolean.valueOf(c0943ze.f43208f), Boolean.valueOf(c0943ze.f43210h)};
            boolean zM6070f21 = k93Var.m6070f(jg8Var) | k93Var.m6070f(ef5Var24);
            int i21 = i13 & 14;
            boolean z21 = zM6070f21 | (i21 == 4 || ((i13 & 8) != 0 && k93Var.m6074h(c0943ze)));
            int i22 = i13 & 234881024;
            boolean z22 = z21 | (i22 == 67108864);
            Object objM6051Q17 = k93Var.m6051Q();
            if (z22 || objM6051Q17 == c0769up5) {
                c = 0;
                str2 = null;
                i4 = i22;
                i5 = i21;
                ef5Var = ef5Var24;
                c0769up = c0769up5;
                c0943ze2 = c0943ze;
                c0240ge = new C0240ge(c0943ze2, w73Var3, jg8Var, ef5Var, (nn1) null, (byte) 0);
                k93Var.m6083l0(c0240ge);
            } else {
                i4 = i22;
                c0240ge = objM6051Q17;
                i5 = i21;
                c0769up = c0769up5;
                ef5Var = ef5Var24;
                c = 0;
                str2 = null;
                c0943ze2 = c0943ze;
            }
            ni0.m7562n(objArr5, (m83) c0240ge, k93Var);
            Boolean boolValueOf = Boolean.valueOf(m7484n(ef5Var));
            String str19 = za4Var5 != null ? za4Var5.f43073b : str2;
            int i23 = i13 & 1879048192;
            boolean zM6070f22 = k93Var.m6070f(ef5Var) | (i23 == c) | k93Var.m6070f(yi4VarM322a) | k93Var.m6070f(ef5Var25);
            Object objM6051Q18 = k93Var.m6051Q();
            if (zM6070f22) {
                c0769up2 = c0769up;
            } else {
                c0769up2 = c0769up;
                if (objM6051Q18 != c0769up2) {
                    ef5Var2 = ef5Var25;
                    yi4Var = yi4VarM322a;
                }
                ni0.m7558l(boolValueOf, str19, (m83) objM6051Q18, k93Var);
                e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
                if (za4Var5 != null) {
                    str3 = za4Var5.f43076e;
                } else {
                    str3 = str2;
                }
                zM6070f = k93Var.m6070f(str3);
                Object objM6051Q19 = k93Var.m6051Q();
                obj3 = objM6051Q19;
                if (zM6070f || objM6051Q19 == c0769up2) {
                    ky5 ky5VarM4847q3 = i15.m4847q(str2);
                    k93Var.m6083l0(ky5VarM4847q3);
                    obj3 = ky5VarM4847q3;
                }
                ef5Var3 = (ef5) obj3;
                if (za4Var5 != null) {
                    str4 = za4Var5.f43076e;
                } else {
                    str4 = str2;
                }
                zM6070f2 = k93Var.m6070f(str4);
                Object objM6051Q20 = k93Var.m6051Q();
                obj4 = objM6051Q20;
                if (zM6070f2 || objM6051Q20 == c0769up2) {
                    ky5 ky5VarM4847q4 = i15.m4847q(str2);
                    k93Var.m6083l0(ky5VarM4847q4);
                    obj4 = ky5VarM4847q4;
                }
                ef5Var4 = (ef5) obj4;
                if (za4Var5 != null) {
                    str5 = za4Var5.f43076e;
                } else {
                    str5 = str2;
                }
                zM6070f3 = k93Var.m6070f(str5);
                Object objM6051Q21 = k93Var.m6051Q();
                obj5 = objM6051Q21;
                if (zM6070f3 || objM6051Q21 == c0769up2) {
                    ky5 ky5VarM4847q5 = i15.m4847q(str2);
                    k93Var.m6083l0(ky5VarM4847q5);
                    obj5 = ky5VarM4847q5;
                }
                ef5Var5 = (ef5) obj5;
                if (za4Var5 != null) {
                    str6 = za4Var5.f43077f;
                } else {
                    str6 = str2;
                }
                zM6070f4 = k93Var.m6070f(str6);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q == c0769up2) {
                    if (za4Var5 != null || (str7 = za4Var5.f43077f) == null) {
                        objM6051Q = str2;
                    } else {
                        objM6051Q = AbstractC0127db.m2286a(str7);
                    }
                    k93Var.m6083l0(objM6051Q);
                }
                c0421lb = (C0421lb) objM6051Q;
                lx5 lx5VarM7485o = m7485o(ef5Var3);
                zM6070f5 = k93Var.m6070f(ef5Var4) | k93Var.m6070f(ef5Var3) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(ef5Var5);
                objM6051Q2 = k93Var.m6051Q();
                if (!zM6070f5 || objM6051Q2 == c0769up2) {
                    ef5Var6 = ef5Var4;
                    objM6051Q2 = new C0349je(ef5Var3, e42Var, ce4Var, ef5Var6, ef5Var5, (nn1) null);
                    ef5Var7 = ef5Var3;
                    ef5Var8 = ef5Var5;
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    ef5Var6 = ef5Var4;
                    ef5Var8 = ef5Var5;
                    ef5Var7 = ef5Var3;
                }
                ni0.m7560m(lx5VarM7485o, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0661: INVOKE 
                      (r5v79 'lx5VarM7485o' lx5)
                      (r34v6 ?? I:??[OBJECT, ARRAY])
                      (r35v4 'ce4Var' ce4)
                      (wrap m83:0x065f: CHECK_CAST (m83) (r0v39 'objM6051Q2' java.lang.Object))
                      (r100v0 'k93Var' ?? I:k93)
                     STATIC call: ni0.m(java.lang.Object, java.lang.Object, java.lang.Object, m83, k93):void A[MD:(java.lang.Object, java.lang.Object, java.lang.Object, m83, k93):void (m)] (LINE:161) in method: ne.j(ze, boolean, float, w73, y73, y73, m83, w73, w73, w73, w73, w73, w73, m83, m83, m83, lh6, m83, w73, boolean, boolean, m83, k93, int, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r34v6 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 3893
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0498ne.m7480j(ze, boolean, float, w73, y73, y73, m83, w73, w73, w73, w73, w73, w73, m83, m83, m83, lh6, m83, w73, boolean, boolean, m83, k93, int, int):void");
            }

            /* JADX INFO: renamed from: k */
            public static final boolean m7481k(ef5 ef5Var) {
                return ((Boolean) ef5Var.getValue()).booleanValue();
            }

            /* JADX INFO: renamed from: l */
            public static final j39 m7482l(ef5 ef5Var) {
                return (j39) ef5Var.getValue();
            }

            /* JADX INFO: renamed from: m */
            public static final j39 m7483m(ef5 ef5Var) {
                return (j39) ef5Var.getValue();
            }

            /* JADX INFO: renamed from: n */
            public static final boolean m7484n(ef5 ef5Var) {
                return ((Boolean) ef5Var.getValue()).booleanValue();
            }

            /* JADX INFO: renamed from: o */
            public static final lx5 m7485o(ef5 ef5Var) {
                return (lx5) ef5Var.getValue();
            }

            /* JADX INFO: renamed from: p */
            public static final boolean m7486p(ef5 ef5Var) {
                return ((Boolean) ef5Var.getValue()).booleanValue();
            }

            /* JADX WARN: Code duplicated, block: B:47:0x01bf  */
            /* JADX WARN: Code duplicated, block: B:49:0x01cb  */
            /* JADX WARN: Code duplicated, block: B:50:0x01cd  */
            /* JADX WARN: Code duplicated, block: B:56:0x01da  */
            /* JADX WARN: Code duplicated, block: B:59:0x01f8  */
            /* JADX INFO: renamed from: q */
            public static final void m7487q(String str, y73 y73Var, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
                y73 y73Var2;
                C0769up c0769up;
                int i2;
                boolean z;
                Object objM6051Q;
                boolean z2;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(-108888678);
                int i3 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | (k93Var2.m6070f(ob5Var) ? 2048 : 1024);
                if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                    Object objM6051Q2 = k93Var2.m6051Q();
                    C0769up c0769up2 = ti1.f33974a;
                    if (objM6051Q2 == c0769up2) {
                        objM6051Q2 = new qz2();
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    qz2 qz2Var = (qz2) objM6051Q2;
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (objM6051Q3 == c0769up2) {
                        objM6051Q3 = new C0461me(qz2Var, null, (byte) 0);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    ni0.m7556k((m83) objM6051Q3, k93Var2, dc9.f5870a);
                    ob5 ob5VarM7533T = ni0.m7533T(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(ob5Var, 1.0f), 52.0f), ot7.m8136b(26.0f)), jo7.m5801h(4279900698L), e65.f7205r), 16.0f, 0.0f, 4.0f, 0.0f, 10);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    pr3 pr3VarM12505A = y95.m12505A();
                    lb5 lb5Var = lb5.f19503i;
                    lq3.m6935a(pr3VarM12505A, null, ob8.m7970n(lb5Var, 20.0f), f23708b, k93Var2, 3504, 0);
                    ob5 ob5VarM6236p = kf2.m6236p(tc5.m10165h(lb5Var, 10.0f, k93Var2, 1.0f, true), qz2Var);
                    long j = bc1.f2451e;
                    lx8 lx8Var = new lx8(j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, 0L, null, 16777180);
                    te8 te8Var = new te8(j);
                    u74 u74Var = new u74(0, 0, 3, 119);
                    boolean z3 = (i3 & 896) == 256;
                    Object objM6051Q4 = k93Var2.m6051Q();
                    if (z3) {
                        c0769up = c0769up2;
                    } else {
                        c0769up = c0769up2;
                        if (objM6051Q4 == c0769up) {
                        }
                        int i4 = (i3 & 14) | 102236160;
                        i2 = i3 & 112;
                        C0769up c0769up3 = c0769up;
                        k93Var2 = k93Var;
                        gw0.m4313b(str, y73Var, ob5VarM6236p, false, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q4, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-301487655, new C0793vc(str, (byte) 1), k93Var2), k93Var2, i4 | i2, 221184, 15896);
                        y73Var2 = y73Var;
                        if (str.length() > 0) {
                            k93Var2.m6065c0(-2104494930);
                            if (i2 == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objM6051Q = k93Var2.m6051Q();
                            if (!z || objM6051Q == c0769up3) {
                                z2 = false;
                                objM6051Q = new C0313id(y73Var2, (byte) 0);
                                k93Var2.m6083l0(objM6051Q);
                            } else {
                                z2 = false;
                            }
                            z14.m12806d((w73) objM6051Q, null, false, null, null, ni0.f23857r, k93Var2, 1572864, 62);
                            k93Var2.m6090p(z2);
                        } else {
                            k93Var2.m6065c0(-814687316);
                            k93Var2.m6090p(false);
                        }
                        k93Var2.m6090p(true);
                    }
                    objM6051Q4 = new C0790v9(w73Var, (byte) 1);
                    k93Var2.m6083l0(objM6051Q4);
                    int i5 = (i3 & 14) | 102236160;
                    i2 = i3 & 112;
                    C0769up c0769up4 = c0769up;
                    k93Var2 = k93Var;
                    gw0.m4313b(str, y73Var, ob5VarM6236p, false, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q4, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-301487655, new C0793vc(str, (byte) 1), k93Var2), k93Var2, i5 | i2, 221184, 15896);
                    y73Var2 = y73Var;
                    if (str.length() > 0) {
                        k93Var2.m6065c0(-2104494930);
                        if (i2 == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objM6051Q = k93Var2.m6051Q();
                        if (z) {
                            z2 = false;
                            objM6051Q = new C0313id(y73Var2, (byte) 0);
                            k93Var2.m6083l0(objM6051Q);
                        } else {
                            z2 = false;
                            objM6051Q = new C0313id(y73Var2, (byte) 0);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        z14.m12806d((w73) objM6051Q, null, false, null, null, ni0.f23857r, k93Var2, 1572864, 62);
                        k93Var2.m6090p(z2);
                    } else {
                        k93Var2.m6065c0(-814687316);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                } else {
                    y73Var2 = y73Var;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0348jd(str, y73Var2, w73Var, ob5Var, i, (byte) 0);
                }
            }

            /* JADX WARN: Code duplicated, block: B:38:0x0066  */
            /* JADX WARN: Code duplicated, block: B:39:0x0068  */
            /* JADX WARN: Code duplicated, block: B:42:0x0071 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:43:0x0073  */
            /* JADX WARN: Code duplicated, block: B:46:0x0084  */
            /* JADX WARN: Code duplicated, block: B:47:0x0086  */
            /* JADX WARN: Code duplicated, block: B:52:0x0092  */
            /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
            /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:59:0x0129  */
            /* JADX WARN: Code duplicated, block: B:61:0x015e  */
            /* JADX WARN: Code duplicated, block: B:63:0x017e  */
            /* JADX WARN: Code duplicated, block: B:66:0x0188  */
            /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
            /* JADX INFO: renamed from: r */
            public static final void m7488r(final String str, final ob5 ob5Var, final float f, boolean z, k93 k93Var, final int i, final int i2) {
                int i3;
                boolean z2;
                int i4;
                boolean z3;
                final boolean z4;
                hj7 hj7VarM6095u;
                Context context;
                boolean z5;
                boolean z6;
                Object objM6051Q;
                br3 br3Var;
                lb5 lb5Var;
                lb5 lb5Var2;
                boolean z7;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(12720657);
                if ((i & 6) == 0) {
                    i3 = (k93Var2.m6070f(str) ? 4 : 2) | i;
                } else {
                    i3 = i;
                }
                if ((i & 48) == 0) {
                    i3 |= k93Var2.m6070f(ob5Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i3 |= k93Var2.m6064c(f) ? 256 : 128;
                }
                int i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        z2 = z;
                        i3 |= k93Var2.m6072g(z2) ? 2048 : 1024;
                    }
                    i4 = i3;
                    if ((i4 & 1171) != 1170) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var2.m6053T(i4 & 1, z3)) {
                        if (i5 != 0) {
                            z2 = false;
                        }
                        context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
                        boolean zM6070f = k93Var2.m6070f(context);
                        if ((i4 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = zM6070f | z5;
                        objM6051Q = k93Var2.m6051Q();
                        if (z6 || objM6051Q == ti1.f33974a) {
                            yq3 yq3Var = new yq3(context);
                            yq3Var.f42225c = str;
                            er3.m3149a(yq3Var, 200);
                            objM6051Q = yq3Var.m12708a();
                            k93Var2.m6083l0(objM6051Q);
                        }
                        br3Var = (br3) objM6051Q;
                        ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(f)), jo7.m5801h(4280295456L), e65.f7205r);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(te4.f33812a0);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                        tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var2);
                        tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                        pr3 pr3VarM3834w = fy5.m3834w();
                        lb5Var = lb5.f19503i;
                        boolean z8 = z2;
                        lq3.m6935a(pr3VarM3834w, null, ob8.m7970n(lb5Var, 24.0f), f23708b, k93Var2, 3504, 0);
                        if (nl8.m7654p0(str)) {
                            lb5Var2 = lb5Var;
                            z7 = false;
                            k93Var2 = k93Var2;
                            k93Var2.m6065c0(783188567);
                        } else {
                            k93Var2.m6065c0(783098233);
                            z7 = false;
                            lb5Var2 = lb5Var;
                            k93Var2 = k93Var;
                            l14.m6457d(br3Var, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                        }
                        k93Var2.m6090p(z7);
                        tt4.m10380f((i4 >> 9) & 14, k93Var2, uz0.f36301a.mo10593a(lb5Var2), 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0175: INVOKE 
                              (wrap int:0x0173: ARITH (wrap int:0x0171: ARITH (r12v0 'i4' int) >> (9 int) A[WRAPPED] (LINE:370)) & (14 int) A[WRAPPED] (LINE:372))
                              (r15v4 'k93Var2' k93)
                              (wrap ob5:0x016d: INVOKE (wrap uz0:0x016b: SGET  A[WRAPPED] (LINE:364) uz0.a uz0), (r2v3 'lb5Var2' lb5) VIRTUAL call: uz0.a(ob5):ob5 A[MD:(ob5):ob5 (m), WRAPPED] (LINE:366))
                              (r15v2 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
                             STATIC call: tt4.f(int, k93, ob5, boolean):void A[MD:(int, k93, ob5, boolean):void (m)] (LINE:374) in method: ne.r(java.lang.String, ob5, float, boolean, k93, int, int):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v2 ??
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 410
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0498ne.m7488r(java.lang.String, ob5, float, boolean, k93, int, int):void");
                    }

                    /* JADX INFO: renamed from: s */
                    public static final void m7489s(String str, nb3 nb3Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
                        int i2;
                        k93Var.m6067d0(-715687716);
                        if ((i & 6) == 0) {
                            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= (i & 64) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 32 : 16;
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
                        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                            lb5 lb5Var = lb5.f19503i;
                            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(lb5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13);
                            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                            int iHashCode = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l = k93Var.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
                            ni1.f23866d.getClass();
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(te4.f33812a0);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var);
                            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                            int i3 = i2;
                            mt7 mt7Var = ot7.f26218a;
                            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
                            bh1 bh1VarM2831y = e72.m2831y(350514110, new C0756uc(w73Var, (byte) 0), k93Var);
                            int i4 = nb3.f23497d | 196608 | ((i3 >> 3) & 14);
                            e72.m2809c(nb3Var, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var, i4, 24);
                            e72.m2809c(nb3Var, ot7.m8136b(28.0f), ob8.m7964h(new if4(1.0f, true), 46.0f), null, 0L, e72.m2831y(-721274841, new C0793vc(str, (byte) 0), k93Var), k93Var, i4, 24);
                            e72.m2809c(nb3Var, ot7.m8136b(28.0f), ob8.m7964h(ob8.m7974r(lb5Var, w73Var2 != null ? 92.0f : 46.0f), 46.0f), null, 0L, e72.m2831y(-1136601658, new C0821w3(w73Var2, w73Var3), k93Var), k93Var, i4, 24);
                            k93Var.m6090p(true);
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new C0830wc(str, nb3Var, w73Var, w73Var2, w73Var3, i, (byte) 0);
                        }
                    }

                    /* JADX INFO: renamed from: t */
                    public static final void m7490t(int i, w73 w73Var, w73 w73Var2, k93 k93Var, j39 j39Var, String str, boolean z) {
                        j39 j39Var2;
                        k93 k93Var2 = k93Var;
                        k93Var2.m6067d0(-1322600404);
                        int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | (k93Var2.m6070f(str) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | (k93Var2.m6074h(w73Var2) ? 2048 : 1024) | (k93Var2.m6072g(z) ? 16384 : 8192);
                        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                            lb5 lb5Var = lb5.f19503i;
                            ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob8.m7962f(lb5Var, 1.0f), 0.0f, false, null, new tr7(0), w73Var, 7), 0.0f, 8.0f, 1);
                            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                            int iHashCode = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l = k93Var2.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                            ni1.f23866d.getClass();
                            k93Var2.m6071f0();
                            boolean z2 = k93Var2.f17469S;
                            dc4 dc4Var = te4.f33812a0;
                            if (z2) {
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
                            String strM5503c = j39Var.m5503c();
                            if (nl8.m7654p0(strM5503c)) {
                                strM5503c = str;
                            }
                            m7488r(strM5503c, ob8.m7970n(lb5Var, 42.0f), 9.0f, z, k93Var2, ((i2 >> 3) & 7168) | 432, 0);
                            if4 if4Var = new if4(1.0f, true);
                            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l2 = k93Var2.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(dc4Var);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                            pw8.m8565b(j39Var.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                            pw8.m8565b(j39Var.f15654d, null, f23708b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                            k93Var.m6090p(true);
                            j39Var2 = j39Var;
                            qp4.m8843b(w73Var2, ob8.m7970n(lb5Var, 48.0f), false, null, null, e72.m2831y(74438130, new C0867xc(j39Var2, (byte) 0), k93Var), k93Var, ((i2 >> 9) & 14) | 196656, 28);
                            k93Var2 = k93Var;
                            k93Var2.m6090p(true);
                        } else {
                            j39Var2 = j39Var;
                            k93Var2.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var2.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new C0904yc(j39Var2, str, w73Var, w73Var2, z, i);
                        }
                    }

                    /* JADX INFO: renamed from: u */
                    public static final void m7491u(int i, k93 k93Var) {
                        k93Var.m6067d0(-1008061111);
                        if (k93Var.m6053T(i & 1, i != 0)) {
                            lb5 lb5Var = lb5.f19503i;
                            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                            int iHashCode = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l = k93Var.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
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
                            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                            qh1 qh1Var2 = fv7.f10074E;
                            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            qh1 qh1Var3 = fv7.f10076G;
                            tt4.m10372G(qh1Var3, k93Var, numValueOf);
                            tt4.m10369D(k93Var);
                            qh1 qh1Var4 = fv7.f10073D;
                            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                            m7476f(ob8.m7970n(lb5Var, 42.0f), 9.0f, k93Var, 54, 0);
                            if4 if4Var = new if4(1.0f, true);
                            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
                            int iHashCode2 = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l2 = k93Var.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, if4Var);
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(dc4Var);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
                            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                            m7476f(ob8.m7964h(ob8.m7962f(lb5Var, 0.82f), 16.0f), 0.0f, k93Var, 6, 2);
                            m7476f(ob8.m7964h(ob8.m7962f(lb5Var, 0.5f), 12.0f), 0.0f, k93Var, 6, 2);
                            k93Var.m6090p(true);
                            k93Var.m6090p(true);
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 4);
                        }
                    }
                }
