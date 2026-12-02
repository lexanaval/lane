package p000;

import android.graphics.ColorMatrixColorFilter;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n20 {

    /* JADX INFO: renamed from: a */
    public static final List f23134a;

    /* JADX INFO: renamed from: b */
    public static final long f23135b;

    /* JADX INFO: renamed from: c */
    public static final long f23136c;

    /* JADX INFO: renamed from: d */
    public static final long f23137d;

    static {
        int i = bc1.f2456j;
        f23134a = zl5.m13005E(new pe8(bc1.f2448b, 4539628427559682703L, 2.0f, 0.98f, 0.6f), new pe8(jo7.m5801h(4286611584L), 4539628425455652045L, 1.8f, 0.9f, 0.8f));
        f23135b = jo7.m5801h(4279045389L);
        f23136c = jo7.m5801h(4288059030L);
        f23137d = jo7.m5801h(4293961131L);
    }

    /* JADX INFO: renamed from: a */
    public static final void m7407a(final fb4 fb4Var, final o20 o20Var, final String str, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final y73 y73Var, final w73 w73Var6, final w73 w73Var7, final w73 w73Var8, ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        final ob5 ob5Var2;
        ob5 ob5VarM2743a;
        ef5 ef5Var;
        qh1 qh1Var;
        long j;
        boolean z;
        k93 k93Var2;
        qh1 qh1Var2;
        boolean z2;
        C0769up c0769up;
        k93 k93Var3 = k93Var;
        fb4Var.getClass();
        o20Var.getClass();
        String str2 = o20Var.f24720n;
        w00 w00Var = o20Var.f24711e;
        boolean z3 = o20Var.f24709c;
        boolean z4 = o20Var.f24716j;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        w73Var5.getClass();
        y73Var.getClass();
        w73Var6.getClass();
        w73Var7.getClass();
        w73Var8.getClass();
        k93Var3.m6067d0(-1937601118);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var3.m6070f(fb4Var) : k93Var3.m6074h(fb4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var3.m6070f(o20Var) : k93Var3.m6074h(o20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var3.m6070f(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var3.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var3.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var3.m6074h(w73Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= k93Var3.m6074h(w73Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var3.m6074h(w73Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var3.m6074h(y73Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= k93Var3.m6074h(w73Var6) ? 536870912 : 268435456;
        }
        int i3 = i2;
        int i4 = (k93Var3.m6074h(w73Var7) ? 4 : 2) | (k93Var3.m6074h(w73Var8) ? 32 : 16) | 384;
        if (k93Var3.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            Object[] objArr = {fb4Var.f9151b};
            Object objM6051Q = k93Var3.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = new C0061bk((byte) 22);
                k93Var3.m6083l0(objM6051Q);
            }
            ef5 ef5Var2 = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var3, 48);
            boolean z5 = o20Var.f24718l || o20Var.f24719m;
            boolean zM3357y = f95.m3357y(k93Var3);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            nk3 nk3Var = e65.f7205r;
            boolean z6 = z5;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, f23135b, nk3Var);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z7 = k93Var3.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z7) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var3 = fv7.f10075F;
            tt4.m10372G(qh1Var3, k93Var3, s15VarM9036c);
            qh1 qh1Var4 = fv7.f10074E;
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var5 = fv7.f10076G;
            tt4.m10372G(qh1Var5, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var6 = fv7.f10073D;
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P);
            m7409c(fb4Var, w00Var != null, k93Var3, fb4.f9148q | (i3 & 14));
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            WeakHashMap weakHashMap = nn9.f24117w;
            ob5 ob5VarM12570D = yb4.m12570D(ob5VarM7960d2, s05.m9513l(k93Var3).f24129l);
            if (z4) {
                k93Var3.m6065c0(530823647);
                Object objM6051Q2 = k93Var3.m6051Q();
                if (objM6051Q2 == c0769up2) {
                    objM6051Q2 = new C0099cm((byte) 17);
                    k93Var3.m6083l0(objM6051Q2);
                }
                ob5VarM2743a = e38.m2743a(lb5Var, (y73) objM6051Q2);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(530824560);
                k93Var3.m6090p(false);
                ob5VarM2743a = lb5Var;
            }
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ob5VarM12570D.mo6714D(ob5VarM2743a), 22.0f, 0.0f, 2), 0.0f, 16.0f, 0.0f, 12.0f, 5);
            C0890xz c0890xz = r00.f29642c;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var3, 0);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7533T);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var3, xc1VarM11457a);
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var5, k93Var3);
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P2);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode3 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l3 = k93Var3.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM7962f);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var3, s15VarM9036c2);
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var3, qh1Var5, k93Var3);
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P3);
            w73 w73Var9 = z4 ? w73Var7 : w73Var;
            boolean z8 = !z6;
            String strM5641b = jd4.m5641b(mc4.f21653e0, new Object[0]);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long j2 = bc1.f2451e;
            C0769up c0769up3 = c0769up2;
            qp4.m8843b(w73Var9, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.035f, j2), nk3Var), 1.0f, bc1.m1005c(0.13f, j2), mt7Var), z8, strM5641b, null, iz1.f15388a, k93Var3, 196608, 16);
            k93Var3.m6090p(true);
            C0863x8.m11953b(ob8.m7962f(new if4(1.0f, true), 1.0f), null, e72.m2831y(1355383412, new k20(o20Var, zM3357y, w73Var2, fb4Var, z6, w73Var4, ef5Var2), k93Var3), k93Var3, 3072, 6);
            lb5 lb5Var2 = lb5Var;
            ob5 ob5VarM340i = AbstractC0021ak.m340i(ob8.m7962f(lb5Var2, 1.0f), z4 ? 0.0f : 1.0f);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, fv7.f10118w, k93Var3, 48);
            int iHashCode4 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l4 = k93Var3.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM340i);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var3, xc1VarM11457a2);
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var3, qh1Var5, k93Var3);
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P4);
            if (z3) {
                k93Var3.m6065c0(1473588116);
                z = false;
                String strM5641b2 = jd4.m5641b(mc4.f21247Cd, new Object[0]);
                ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), 48.0f, 0.0f, 2);
                boolean zM6070f = k93Var3.m6070f(ef5Var2) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && k93Var3.m6074h(o20Var))) | ((i3 & 458752) == 131072);
                Object objM6051Q3 = k93Var3.m6051Q();
                if (zM6070f) {
                    c0769up = c0769up3;
                } else {
                    c0769up = c0769up3;
                    if (objM6051Q3 == c0769up) {
                    }
                    w73 w73Var10 = (w73) objM6051Q3;
                    bh1 bh1VarM2831y = e72.m2831y(-681053627, new z10(o20Var, (byte) 1), k93Var3);
                    ef5Var = ef5Var2;
                    qh1Var2 = qh1Var3;
                    qh1Var = qh1Var4;
                    c0769up3 = c0769up;
                    j = j2;
                    qp4.m8843b(w73Var10, ob5VarM7966j, false, strM5641b2, null, bh1VarM2831y, k93Var3, 196656, 20);
                    k93Var2 = k93Var3;
                    k93Var2.m6090p(false);
                }
                objM6051Q3 = new C0053bc(o20Var, w73Var3, ef5Var2, (byte) 4);
                k93Var3.m6083l0(objM6051Q3);
                w73 w73Var11 = (w73) objM6051Q3;
                bh1 bh1VarM2831y2 = e72.m2831y(-681053627, new z10(o20Var, (byte) 1), k93Var3);
                ef5Var = ef5Var2;
                qh1Var2 = qh1Var3;
                qh1Var = qh1Var4;
                c0769up3 = c0769up;
                j = j2;
                qp4.m8843b(w73Var11, ob5VarM7966j, false, strM5641b2, null, bh1VarM2831y2, k93Var3, 196656, 20);
                k93Var2 = k93Var3;
                k93Var2.m6090p(false);
            } else {
                ef5Var = ef5Var2;
                qh1Var = qh1Var4;
                j = j2;
                z = false;
                k93Var2 = k93Var3;
                qh1Var2 = qh1Var3;
                tc5.m10179v(k93Var2, 1710123538, lb5Var2, 48.0f, k93Var2);
                k93Var2.m6090p(false);
            }
            String str3 = o20Var.f24722p;
            if (str3 == null || z4) {
                str3 = null;
            }
            if (str3 == null) {
                k93Var2.m6065c0(1474323838);
                k93Var2.m6090p(z);
            } else {
                k93Var2.m6065c0(1474323839);
                k93 k93Var4 = k93Var2;
                lb5Var2 = lb5Var2;
                pw8.m8565b(str3, ni0.m7533T(lb5Var2, 0.0f, 0.0f, 0.0f, 10.0f, 7), f23137d, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var4, 25008, 0, 260968);
                k93Var2 = k93Var4;
                k93Var2.m6090p(z);
            }
            if (!z3 || str2 == 0) {
                k93Var2.m6065c0(1474673550);
            } else {
                k93Var2.m6065c0(1710136581);
                m7410d(str2, w73Var2, k93Var2, (i3 >> 9) & 112);
            }
            k93Var2.m6090p(z);
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 10.0f, 0.0f, 0.0f, 13);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode5 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l5 = k93Var2.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7533T2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var, k93Var2, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var2, qh1Var5, k93Var2);
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P5);
            k93 k93Var5 = k93Var2;
            qp4.m8843b(w73Var5, C0863x8.m11969p(e72.m2814h(ob8.m7966j(new if4(1.0f, true), 54.0f, 0.0f, 2), ot7.m8136b(24.0f)), z3 ? j : bc1.m1005c(0.24f, j), nk3Var), z3 && !z6, null, null, e72.m2831y(-1350916722, new C0821w3(o20Var, str, (byte) 7), k93Var2), k93Var5, ((i3 >> 21) & 14) | 196608, 24);
            k93Var3 = k93Var5;
            if (w00Var != null) {
                k93Var3.m6065c0(1114538787);
                qp4.m8843b(w73Var8, C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 54.0f), mt7Var), jo7.m5801h(4294945970L), nk3Var), z8, jd4.m5641b(mc4.f21817oa, new Object[0]), null, e72.m2831y(-1523027991, new z10(o20Var, (byte) 2), k93Var3), k93Var3, ((i4 >> 3) & 14) | 196608, 16);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(1115068298);
                k93Var3.m6090p(false);
            }
            k93Var3.m6090p(true);
            k93Var3.m6090p(true);
            k93Var3.m6090p(true);
            if (((Boolean) ef5Var.getValue()).booleanValue()) {
                k93Var3.m6065c0(530998062);
                boolean zM6070f2 = k93Var3.m6070f(ef5Var);
                Object objM6051Q4 = k93Var3.m6051Q();
                if (zM6070f2 || objM6051Q4 == c0769up3) {
                    objM6051Q4 = new C0126da(ef5Var, (byte) 10);
                    k93Var3.m6083l0(objM6051Q4);
                }
                int i5 = i3 >> 9;
                fy5.m3812a(o20Var, (w73) objM6051Q4, w73Var3, w73Var4, k93Var3, o20.f24706q | ((i3 >> 3) & 14) | (i5 & 896) | (i5 & 7168));
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(-718800486);
                k93Var3.m6090p(false);
            }
            if (z4) {
                k93Var3.m6065c0(531003296);
                int i6 = i3 >> 3;
                int i7 = o20.f24706q | (i6 & 14) | (i6 & 112);
                int i8 = i3 >> 18;
                vv6.m11115a(o20Var, str, y73Var, w73Var6, w73Var7, k93Var3, i7 | (i8 & 896) | (i8 & 7168) | ((i4 << 12) & 57344));
                k93Var3 = k93Var3;
                z2 = false;
            } else {
                z2 = false;
                k93Var3.m6065c0(-718682438);
            }
            k93Var3.m6090p(z2);
            k93Var3.m6090p(true);
            ob5Var2 = lb5Var2;
        } else {
            k93Var3.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: l20
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    n20.m7407a(fb4Var, o20Var, str, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, y73Var, w73Var6, w73Var7, w73Var8, ob5Var2, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7408b(float f, int i, int i2, k93 k93Var, ob5 ob5Var, String str) {
        int i3;
        ob5 ob5Var2;
        boolean z;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-316148021);
        if ((i & 6) == 0) {
            i3 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var2.m6064c(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5Var2 = i4 != 0 ? lb5Var : ob5Var;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var2, f), ot7.f26218a), jo7.m5801h(4280624421L), e65.f7205r);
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
            lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var, 0.55f * f), f23136c, k93Var2, 3120, 0);
            if (str == null || nl8.m7654p0(str)) {
                z = true;
                k93Var2.m6065c0(-2058293231);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-2058415278);
                z = true;
                l14.m6457d(str, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, (i3 & 14) | 12583344, 0, 8056);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z);
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new g20(str, f, ob5Var2, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX INFO: renamed from: c */
    public static final void m7409c(fb4 fb4Var, boolean z, k93 k93Var, int i) {
        int i2;
        byte b;
        k93 k93Var2;
        String str;
        lb5 lb5Var;
        ob5 ob5VarM11968o;
        ib4 ib4Var;
        k93Var.m6067d0(-1003008012);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? k93Var.m6070f(fb4Var) : k93Var.m6074h(fb4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            cb4 cb4Var = fb4Var.f9164o;
            if (cb4Var == null || (ib4Var = cb4Var.f4032c) == null || (str = ib4Var.f14190d) == null) {
                str = fb4Var.f9156g;
                if (nl8.m7654p0(str)) {
                    str = null;
                }
                if (str == null) {
                    str = fb4Var.f9155f;
                    if (nl8.m7654p0(str)) {
                        str = null;
                    }
                }
            } else {
                if (nl8.m7654p0(str)) {
                    str = null;
                }
                if (str == null) {
                    str = fb4Var.f9156g;
                    if (nl8.m7654p0(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = fb4Var.f9155f;
                        if (nl8.m7654p0(str)) {
                            str = null;
                        }
                    }
                }
            }
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                float[] fArr = {0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
                jc1 jc1Var = new jc1(new ColorMatrixColorFilter(fArr));
                jc1Var.f15997b = fArr;
                k93Var.m6083l0(jc1Var);
                objM6051Q = jc1Var;
            }
            fc1 fc1Var = (fc1) objM6051Q;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7960d);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            if (str != null) {
                k93Var.m6065c0(958616168);
                lb5Var = lb5Var2;
                b = 0;
                l14.m6457d(str, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, z ? 0.28f : 0.42f, fc1Var, 0, false, null, k93Var, 817889712, 0, 7288);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                lb5Var = lb5Var2;
                b = 0;
                k93Var2 = k93Var;
                k93Var2.m6065c0(958800680);
                k93Var2.m6090p(false);
            }
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            if (z) {
                ob5VarM11968o = k15.m5965v(lb5Var, bc1.f2454h, f23134a, null, 12);
            } else {
                long j = bc1.f2448b;
                ob5VarM11968o = C0863x8.m11968o(lb5Var, new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.1f, j)), new bc1(bc1.m1005c(0.4f, j)), new bc1(bc1.m1005c(0.98f, f23135b))), null, 0L, 2139095040L, 0), null, 6);
            }
            qz0.m9034a(ob5VarM7960d2.mo6714D(ob5VarM11968o), k93Var2, b);
            k93Var2.m6090p(true);
        } else {
            b = 0;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m20(fb4Var, z, i, b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7410d(String str, w73 w73Var, k93 k93Var, int i) {
        int i2;
        w73 w73Var2;
        k93 k93Var2 = k93Var;
        str.getClass();
        w73Var.getClass();
        k93Var2.m6067d0(-1294489007);
        if ((i & 6) == 0) {
            i2 = i | (k93Var2.m6070f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5Var);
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
            pw8.m8565b(str, null, f23137d, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 24960, 0, 260970);
            w73Var2 = w73Var;
            k93Var2 = k93Var;
            qp4.m8843b(w73Var2, ob8.m7966j(lb5Var, 48.0f, 0.0f, 2), false, null, null, iz1.f15389b, k93Var2, ((i3 >> 3) & 14) | 196656, 28);
            k93Var2.m6090p(true);
        } else {
            w73Var2 = w73Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f20(str, w73Var2, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7411e(fb4 fb4Var, float f, k93 k93Var, int i) {
        int i2;
        String str;
        long j;
        String str2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(274077308);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(fb4Var) : k93Var2.m6074h(fb4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6064c(f) ? 32 : 16;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            cb4 cb4Var = fb4Var.f9164o;
            String str3 = null;
            ib4 ib4Var = cb4Var != null ? cb4Var.f4032c : null;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7966j(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14), f, 0.0f, 2), 0.0f, ((gb2) nv4.m7756o(new gb2(0.3f * f), new gb2(40.0f), new gb2(160.0f))).f10801i, 0.0f, 16.0f, 5);
            kx0 kx0Var = fv7.f10118w;
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29645f, kx0Var, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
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
            xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, kx0Var, k93Var2, 48);
            ib4 ib4Var2 = ib4Var;
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            m7408b(64.0f, 48, 4, k93Var2, null, fb4Var.f9155f);
            String str4 = fb4Var.f9150a;
            long j2 = bc1.f2451e;
            q03 q03VarM1996C = cp4.m1996C(k93Var2);
            long jM8959o = qu4.m8959o(22);
            ob5 ob5VarM7533T2 = ni0.m7533T(lb5Var, 0.0f, 20.0f, 0.0f, 0.0f, 13);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new C0099cm((byte) 16);
                k93Var2.m6083l0(objM6051Q);
            }
            pw8.m8565b(str4, e38.m2744b(ob5VarM7533T2, false, (y73) objM6051Q), j2, jM8959o, null, null, q03VarM1996C, 0L, null, new ir8(3), 0L, 2, false, 2, 0, null, null, k93Var, 24960, 24960, 240488);
            k93 k93Var3 = k93Var;
            if (ib4Var2 == null || (str = ib4Var2.f14191e) == null || nl8.m7654p0(str)) {
                str = null;
            }
            if (str == null) {
                k93Var3.m6065c0(-653528843);
                k93Var3.m6090p(false);
                j = j2;
            } else {
                k93Var3.m6065c0(-653528842);
                pw8.m8565b(str, ni0.m7533T(lb5Var, 0.0f, 20.0f, 0.0f, 0.0f, 13), j2, qu4.m8959o(15), null, null, cp4.m1996C(k93Var3), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var, 25008, 0, 260968);
                j = j2;
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            }
            if (ib4Var2 == null) {
                k93Var3.m6065c0(-653289275);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(-653289274);
                String strM12066q0 = xb1.m12066q0(r00.m9055G(new String[]{jo7.m5781D(ib4Var2.f14187a), jo7.m5781D(ib4Var2.f14188b)}), " - ", null, null, null, 62);
                if (nl8.m7654p0(strM12066q0)) {
                    k93Var3.m6065c0(-1963913256);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(-1964051640);
                    pw8.m8565b(strM12066q0, ni0.m7533T(lb5Var, 0.0f, 24.0f, 0.0f, 0.0f, 13), f23136c, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 25008, 0, 261992);
                    k93Var3 = k93Var;
                    k93Var3.m6090p(false);
                }
                k93Var3.m6090p(false);
            }
            pw8.m8565b(ec4.m2880a((dl8) bk8.f2849Y.getValue(), new Object[0], k93Var3), ni0.m7533T(lb5Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), f23136c, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 25008, 0, 261992);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            if (ib4Var2 != null && (str2 = ib4Var2.f14189c) != null && !nl8.m7654p0(str2)) {
                str3 = str2;
            }
            if (str3 == null) {
                k93Var2.m6065c0(2000919258);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(2000919259);
                pw8.m8565b(str3, ni0.m7533T(lb5Var, 0.0f, 28.0f, 0.0f, 0.0f, 13), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), qu4.m8959o(21), 0, false, 0, 0, null, null, k93Var2, 25008, 48, 258920);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new j20(fb4Var, f, i);
        }
    }
}
