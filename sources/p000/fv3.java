package p000;

import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fv3 {

    /* JADX INFO: renamed from: a */
    public static final List f10062a = zl5.m13004D(new pe8(jo7.m5801h(4282466625L), 4539628425455819817L, 1.0f, 0.65f, 0.45f));

    /* JADX INFO: renamed from: a */
    public static final void m3676a(int i, w73 w73Var, k93 k93Var, ob5 ob5Var) {
        int i2;
        ob5 ob5Var2;
        w73Var.getClass();
        k93Var.m6067d0(1230157253);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            ob5Var2 = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(ob5Var2, 48.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long j = bc1.f2451e;
            z14.m12806d(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.015f, j), e65.f7205r), 1.0f, bc1.m1005c(0.1f, j), mt7Var), false, null, null, C0863x8.f39928g, k93Var, (i3 & 14) | 1572864, 60);
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ev3(w73Var, ob5Var2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m3677b(String str, boolean z, boolean z2, w73 w73Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        boolean z3;
        hj7 hj7VarM6095u;
        ob5 ob5Var3;
        str.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1962949445);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var.m6070f(ob5Var2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                if (i4 != 0) {
                    ob5Var3 = lb5.f19503i;
                } else {
                    ob5Var3 = ob5Var2;
                }
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(ob5Var3, 1.0f), 56.0f);
                mt7 mt7VarM8136b = ot7.m8136b(25.0f);
                iw5 iw5Var = h21.f12063a;
                o99.m7857c(w73Var, ob5VarM7964h, z, mt7VarM8136b, h21.m4358a(bc1.f2451e, jo7.m5801h(4279045389L), jo7.m5801h(4282071867L), nv3.f24433a, k93Var, 0), null, null, null, e72.m2831y(-861074091, new cv3(z2, str, (byte) 0), k93Var), k93Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 896), 480);
                ob5Var2 = ob5Var3;
            } else {
                k93Var.m6056W();
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new dv3(str, z, z2, w73Var, ob5Var2, i, i2);
            }
        }
        i3 |= 24576;
        ob5Var2 = ob5Var;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i3 & 1, z3)) {
            if (i4 != 0) {
                ob5Var3 = lb5.f19503i;
            } else {
                ob5Var3 = ob5Var2;
            }
            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(ob5Var3, 1.0f), 56.0f);
            mt7 mt7VarM8136b2 = ot7.m8136b(25.0f);
            iw5 iw5Var2 = h21.f12063a;
            o99.m7857c(w73Var, ob5VarM7964h2, z, mt7VarM8136b2, h21.m4358a(bc1.f2451e, jo7.m5801h(4279045389L), jo7.m5801h(4282071867L), nv3.f24433a, k93Var, 0), null, null, null, e72.m2831y(-861074091, new cv3(z2, str, (byte) 0), k93Var), k93Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 896), 480);
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new dv3(str, z, z2, w73Var, ob5Var2, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x03f1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX INFO: renamed from: c */
    public static final void m3678c(pv3 pv3Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, k93 k93Var, int i) {
        Object obj;
        float fM7752k;
        boolean z;
        String strM2880a;
        long jM5801h;
        String strM2880a2;
        String strM2880a3;
        C0769up c0769up;
        Object objM6051Q;
        int i2;
        pv3 pv3Var2 = pv3Var;
        k93 k93Var2 = k93Var;
        pv3Var2.getClass();
        boolean z2 = pv3Var2.f27923e;
        String str = pv3Var2.f27932n;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var2.m6067d0(2003027965);
        int i3 = i | (k93Var2.m6070f(pv3Var2) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var2) ? 256 : 128) | 3072;
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            x36 x36Var = pv3Var2.f27921c;
            boolean zM12812k = z14.m12812k(x36Var != null ? x36Var.f39674c : null, "FAILED");
            if (z14.m12812k(x36Var != null ? x36Var.f39674c : null, "COMPLETED")) {
                fM7752k = 1.0f;
            } else {
                fM7752k = nv4.m7752k(x36Var != null ? x36Var.f39676e : 0, 0, 99) / 100.0f;
            }
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(fM7752k, x11.m11780Q(280, 0, null, 6), "import-progress", k93Var2, 3120, 20);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5965v = k15.m5965v(ob8.m7960d(lb5Var, 1.0f), iv3.f15262a, f10062a, null, 12);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM5965v);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            WeakHashMap weakHashMap = nn9.f24117w;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob5VarM7960d, s05.m9513l(k93Var2).f24129l), 24.0f, 0.0f, 2), 0.0f, 20.0f, 0.0f, 24.0f, 5);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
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
            m3676a((i3 >> 3) & 14, w73Var, k93Var2, null);
            ob5 ob5VarM7962f = ob8.m7962f(new if4(1.0f, true), 1.0f);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14), 0.0f, 32.0f, 1);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
            if (zM12812k) {
                k93Var2.m6065c0(-840753415);
                z = false;
                strM2880a = ec4.m2880a((dl8) oj8.f25614J0.getValue(), new Object[0], k93Var2);
            } else {
                z = false;
                k93Var2.m6065c0(-840751564);
                strM2880a = ec4.m2880a((dl8) bk8.f2846V.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(z);
            long j = bc1.f2451e;
            int i4 = z;
            iz1.m5361h(strM2880a, j, null, 0, 0L, 0L, k93Var, 48, 60);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 22.0f));
            if (str == null) {
                k93Var.m6065c0(-840743687);
                strM2880a2 = ec4.m2880a((dl8) tk8.f34312w0.getValue(), new Object[i4], k93Var);
                k93Var.m6090p(i4);
                jM5801h = nv3.f24433a;
            } else {
                k93Var.m6065c0(-840744369);
                k93Var.m6090p(i4);
                jM5801h = jo7.m5801h(4294091426L);
                strM2880a2 = str;
            }
            pw8.m8565b(strM2880a2, null, jM5801h, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(23), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 38.0f));
            if ((x36Var != null ? x36Var.f39678g : null) != null) {
                k93Var.m6065c0(-840726874);
                strM2880a3 = ec4.m2880a((dl8) bk8.f2843T.getValue(), new Object[]{Integer.valueOf(x36Var.f39677f), x36Var.f39678g}, k93Var);
                k93Var.m6090p(i4);
            } else if (zM12812k) {
                k93Var.m6065c0(-840722574);
                strM2880a3 = ec4.m2880a((dl8) bk8.f2835P.getValue(), new Object[i4], k93Var);
                k93Var.m6090p(i4);
            } else {
                k93Var.m6065c0(-840719942);
                strM2880a3 = ec4.m2880a((dl8) xj8.f40435O0.getValue(), new Object[i4], k93Var);
                k93Var.m6090p(i4);
            }
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(14);
            Object objM6051Q2 = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = new cn3((byte) 12);
                k93Var.m6083l0(objM6051Q2);
            }
            pw8.m8565b(strM2880a3, e38.m2744b(lb5Var, i4, (y73) objM6051Q2), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
            if ((x36Var != null ? x36Var.f39678g : null) != null || zM12812k) {
                k93Var2.m6065c0(-291731891);
                boolean zM6070f = k93Var2.m6070f(jg8VarM8873b);
                Object objM6051Q3 = k93Var2.m6051Q();
                if (zM6070f) {
                    c0769up = c0769up2;
                } else {
                    c0769up = c0769up2;
                    if (objM6051Q3 == c0769up) {
                    }
                    w73 w73Var3 = (w73) objM6051Q3;
                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 3.0f), ot7.m8136b(2.0f));
                    long jM5801h2 = jo7.m5801h(4281413937L);
                    objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new cn3((byte) 13);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    la7.m6676b(w73Var3, ob5VarM2814h, j, jM5801h2, 0, 0.0f, (y73) objM6051Q, k93Var2, 1772928, 16);
                    i2 = 0;
                    k93Var2.m6090p(false);
                }
                objM6051Q3 = new h50(jg8VarM8873b, (byte) 10);
                k93Var2.m6083l0(objM6051Q3);
                w73 w73Var4 = (w73) objM6051Q3;
                ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 3.0f), ot7.m8136b(2.0f));
                long jM5801h3 = jo7.m5801h(4281413937L);
                objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new cn3((byte) 13);
                    k93Var2.m6083l0(objM6051Q);
                }
                la7.m6676b(w73Var4, ob5VarM2814h2, j, jM5801h3, 0, 0.0f, (y73) objM6051Q, k93Var2, 1772928, 16);
                i2 = 0;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-292054942);
                la7.m6677c(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 3.0f), ot7.m8136b(2.0f)), j, jo7.m5801h(4281413937L), 0, 0.0f, k93Var2, 432);
                i2 = 0;
                k93Var2.m6090p(false);
            }
            if (str != null || zM12812k) {
                tc5.m10179v(k93Var2, -291210037, lb5Var, 28.0f, k93Var2);
                String strM2880a4 = ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[i2], k93Var2);
                pv3Var2 = pv3Var;
                boolean z4 = pv3Var2.f27922d;
                m3677b(strM2880a4, (z4 || z2) ? false : true, z4 || z2, w73Var2, null, k93Var2, (i3 << 3) & 7168, 16);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-290792963);
                k93Var2.m6090p(i2);
                pv3Var2 = pv3Var;
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            obj = lb5Var;
        } else {
            k93Var2.m6056W();
            obj = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) pv3Var2, w73Var, (Object) w73Var2, obj, i, (byte) 16);
        }
    }
}
