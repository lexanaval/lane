package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s29 {

    /* JADX INFO: renamed from: a */
    public static final long f31496a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final k99 f31497b = x11.m11780Q(250, 0, cf2.f4165b, 2);

    /* JADX INFO: renamed from: c */
    public static final k99 f31498c = x11.m11780Q(150, 0, null, 6);

    /* JADX INFO: renamed from: d */
    public static final tf8 f31499d = x11.m11775L(1.0f, 400.0f, null, 4);

    /* JADX INFO: renamed from: e */
    public static final o98 f31500e = o98.m7829a(p98.f26972a, x11.m11767B(x11.m11780Q(1400, 0, cf2.f4166c, 2), null, 0, 6), null, 220.0f, 30);

    /* JADX INFO: renamed from: a */
    public static final void m9557a(String str, w73 w73Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1040312222);
        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i | (k93Var.m6074h(w73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            b04.m765c(w73Var, new o82(3, false, false), e72.m2831y(-780061191, new sb1(w73Var, str), k93Var), k93Var, ((i2 >> 3) & 14) | 432);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new sb1(str, w73Var, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0125  */
    /* JADX WARN: Code duplicated, block: B:39:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m9558b(final String str, final w73 w73Var, ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        ob5 ob5Var2;
        boolean z;
        final ob5 ob5Var3;
        hj7 hj7VarM6095u;
        lb5 lb5Var;
        ob5 ob5Var4;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1622729797);
        int i3 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6074h(w73Var) ? 32 : 16);
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var2.m6070f(ob5Var2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i3 & 1, z)) {
                lb5Var = lb5.f19503i;
                if (i4 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                ob5 ob5VarM7962f = ob8.m7962f(ob5Var4, 1.0f);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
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
                int i5 = i3;
                pw8.m8565b(str, null, p19.f26649a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576, 48, 259946);
                k93Var2 = k93Var;
                qp4.m8843b(w73Var, ni0.m7531R(ob8.m7957a(lb5Var, 58.0f, 40.0f), 12.0f, 0.0f, 2), false, null, null, e72.f7255h, k93Var2, ((i5 >> 3) & 14) | 196656, 28);
                k93Var2.m6090p(true);
                ob5Var3 = ob5Var4;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: m29
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        s29.m9558b(str, w73Var, ob5Var3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 384;
        ob5Var2 = ob5Var;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var2.m6053T(i3 & 1, z)) {
            lb5Var = lb5.f19503i;
            if (i4 != 0) {
                ob5Var4 = lb5Var;
            } else {
                ob5Var4 = ob5Var2;
            }
            ob5 ob5VarM7962f2 = ob8.m7962f(ob5Var4, 1.0f);
            xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7962f2);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a2);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
            int i6 = i3;
            pw8.m8565b(str, null, p19.f26649a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 24576, 48, 259946);
            k93Var2 = k93Var;
            qp4.m8843b(w73Var, ni0.m7531R(ob8.m7957a(lb5Var, 58.0f, 40.0f), 12.0f, 0.0f, 2), false, null, null, e72.f7255h, k93Var2, ((i6 >> 3) & 14) | 196656, 28);
            k93Var2.m6090p(true);
            ob5Var3 = ob5Var4;
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: m29
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s29.m9558b(str, w73Var, ob5Var3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9559c(String str, boolean z, y73 y73Var, w73 w73Var, k93 k93Var, int i) {
        String str2;
        int i2;
        k93 k93Var2;
        boolean z2;
        ob5 ob5VarM1245c;
        String strM2880a;
        k93Var.m6067d0(1714509930);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (k93Var.m6070f(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            C0769up c0769up = ti1.f33974a;
            if (y73Var != null) {
                k93Var.m6065c0(-1623385336);
                if (z) {
                    k93Var.m6065c0(-1623390662);
                    strM2880a = ec4.m2880a((dl8) oj8.f25659j0.getValue(), new Object[0], k93Var);
                } else {
                    k93Var.m6065c0(-1623388936);
                    strM2880a = ec4.m2880a((dl8) xj8.f40454d0.getValue(), new Object[0], k93Var);
                }
                k93Var.m6090p(false);
                String str3 = strM2880a;
                tr7 tr7Var = new tr7(0);
                int i3 = i2 & 896;
                int i4 = i2 & 112;
                boolean z3 = (i3 == 256) | (i4 == 32);
                Object objM6051Q = k93Var.m6051Q();
                if (z3 || objM6051Q == c0769up) {
                    objM6051Q = new pu0(y73Var, z, (byte) 3);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, false, str3, tr7Var, (w73) objM6051Q, 3);
                Object[] objArr = {Boolean.valueOf(z), y73Var, w73Var};
                boolean z4 = (i3 == 256) | (i4 == 32) | ((i2 & 7168) == 2048);
                Object objM6051Q2 = k93Var.m6051Q();
                if (z4 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new n29(y73Var, z, w73Var);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5VarM1245c = bp8.m1245c(ob5VarM8834C, objArr, (PointerInputEventHandler) objM6051Q2);
                z2 = false;
                k93Var.m6090p(false);
            } else {
                z2 = false;
                k93Var.m6065c0(-1623371310);
                k93Var.m6090p(false);
                ob5VarM1245c = lb5Var;
            }
            ob5 ob5VarMo6714D = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 52.0f).mo6714D(ob5VarM1245c);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, z2);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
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
            long j = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            p13 p13Var = p13.f26603o;
            long jM8959o = qu4.m8959o(12);
            long jM8959o2 = qu4.m8959o(24);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = new nw8((byte) 13);
                k93Var.m6083l0(objM6051Q3);
            }
            pw8.m8565b(str2, e38.m2744b(lb5Var, false, (y73) objM6051Q3), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 1597824, 48, 259880);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd(str, z, y73Var, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9560d(f98 f98Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1823955191);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(f98Var) : k93Var.m6074h(f98Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM6216A = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(ob5VarM6216A, 1.0f), 2.0f);
            if (f98Var != null) {
                k93Var.m6065c0(474285863);
                ob5VarM6216A = kf2.m6216A(ob5VarM6216A, f98Var, k93Var, 70 | ((i2 << 3) & 112), 0);
            } else {
                k93Var.m6065c0(474286559);
            }
            k93Var.m6090p(false);
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7964h.mo6714D(ob5VarM6216A), jo7.m5801h(4281677109L), e65.f7205r);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new nw8((byte) 16);
                k93Var.m6083l0(objM6051Q);
            }
            xo4.m12268c(k93Var, e38.m2743a(ob5VarM11969p, (y73) objM6051Q));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new nk2((Object) f98Var, i, (byte) 8);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9561e(f98 f98Var, int i, k93 k93Var, int i2) {
        byte b;
        ob5 ob5VarM6216A;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        C0890xz c0890xz = r00.f29642c;
        k93Var.m6067d0(-1187702818);
        int i3 = (k93Var.m6074h(f98Var) ? 4 : 2) | i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            b = 3;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            if (f98Var != null) {
                k93Var.m6065c0(1078896622);
                ob5VarM6216A = kf2.m6216A(lb5Var, f98Var, k93Var, 70 | ((i3 << 3) & 112), 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1078897318);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7962f.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new nw8((byte) 17);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-1520694882);
            int i4 = 0;
            while (i4 < i) {
                ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 0.0f, 0.0f, 30.0f, 7);
                int i5 = i4;
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 0);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7970n(lb5Var, 32.0f), jo7.m5801h(4280756007L), ot7.f26218a));
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
                if4 if4Var = new if4(1.0f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7974r(lb5Var, 135.0f), 16.0f), jo7.m5801h(4280756007L), ot7.m8136b(4.0f)));
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
                k93Var.m6065c0(1568542019);
                int i6 = 0;
                while (i6 < 2) {
                    xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, i6 == 0 ? 0.95f : 0.72f), 13.0f), jo7.m5801h(4280756007L), ot7.m8136b(4.0f)));
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 8.0f));
                    i6++;
                }
                k93Var.m6090p(false);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
                i4 = i5 + 1;
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            b = 3;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new uq4(f98Var, i, i2, b);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m9562f(String str, boolean z, w73 w73Var, k93 k93Var, int i) {
        pr3 pr3VarM349r;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1344304234);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7964h(ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), p19.f26650b, 0.0f, 0.0f, 10.0f, 6), 34.0f), 0.0f, false, null, new tr7(0), w73Var, 7);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM8834C);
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
            ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 20.0f, 1.0f);
            long j = p19.f26649a;
            qz0.m9034a(C0863x8.m11969p(ob5VarM7971o, j, e65.f7205r), k93Var2, 0);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 10.0f));
            pw8.m8565b(str, null, j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24576, 0, 261994);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 4.0f));
            if (z) {
                pr3VarM349r = hz0.f13515E;
                if (pr3VarM349r == null) {
                    or3 or3Var = new or3("Outlined.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new oz5(7.41f, 15.41f));
                    arrayList.add(new nz5(12.0f, 10.83f));
                    arrayList.add(new vz5(4.59f, 4.58f));
                    arrayList.add(new nz5(18.0f, 14.0f));
                    arrayList.add(new vz5(-6.0f, -6.0f));
                    arrayList.add(new vz5(-6.0f, 6.0f));
                    arrayList.add(new vz5(1.41f, 1.41f));
                    arrayList.add(kz5.f18863c);
                    or3.m8122d(or3Var, arrayList, te8Var);
                    pr3VarM349r = or3Var.m8125e();
                    hz0.f13515E = pr3VarM349r;
                }
            } else {
                pr3VarM349r = AbstractC0021ak.m349r();
            }
            lq3.m6935a(pr3VarM349r, null, ob8.m7970n(lb5Var, 19.0f), j, k93Var2, 432, 0);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new g67(str, z, w73Var, i, (byte) 2);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17461. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: g */
    public static final void m9563g(p000.d39 r42, p000.c29 r43, p000.w73 r44, p000.y73 r45, p000.ob5 r46, long r47, p000.f98 r49, p000.yi4 r50, boolean r51, p000.y73 r52, p000.w73 r53, p000.y73 r54, p000.k93 r55, int r56) {
        /*
            Method dump skipped, instruction units count: 1746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s29.m9563g(d39, c29, w73, y73, ob5, long, f98, yi4, boolean, y73, w73, y73, k93, int):void");
    }

    /* JADX INFO: renamed from: h */
    public static final void m9564h(d39 d39Var, c29 c29Var, w73 w73Var, w73 w73Var2, y73 y73Var, k93 k93Var, int i) {
        int i2;
        y73 y73Var2;
        boolean z;
        f98 f98VarM6961v;
        d39 d39Var2 = d39Var;
        c29 c29Var2 = c29Var;
        k93 k93Var2 = k93Var;
        long j = d39Var2.f5439C;
        String str = d39Var2.f5447a;
        c29Var2.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var2.m6067d0(-602726153);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(d39Var2) : k93Var2.m6074h(d39Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(c29Var2) : k93Var2.m6074h(c29Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            y73Var2 = y73Var;
            i2 |= k93Var2.m6074h(y73Var2) ? 16384 : 8192;
        } else {
            y73Var2 = y73Var;
        }
        int i3 = i2 | 196608;
        boolean z2 = true;
        if (k93Var2.m6053T(i3 & 1, (i3 & 74899) != 74898)) {
            boolean zM6070f = k93Var2.m6070f(str) | k93Var2.m6068e(j);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            c98 c98VarM4224C = gp4.m4224C(null, k93Var2, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var2, 0);
            qe8 qe8Var = (qe8) k93Var2.m6078j(oj1.f25534q);
            int i4 = i3 >> 6;
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var2);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var, k93Var);
            boolean z3 = ((en4) vv6.m11127m(((mn4) k93Var2.m6078j(os4.f26174a)).mo1185g(), k93Var2).getValue()).compareTo(en4.f8027m) >= 0;
            if (d39Var2.f5451e || d39Var2.f5452f || d39Var2.f5453g) {
                z = true;
            } else {
                Collection collectionValues = d39Var2.f5457k.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            l19 l19Var = (l19) it.next();
                            Iterator it2 = it;
                            if (l19Var.f18946c || l19Var.f18947d) {
                                z = true;
                            } else {
                                it = it2;
                            }
                        }
                    }
                }
                z = false;
            }
            if (z3 && z) {
                k93Var2.m6065c0(600790800);
                f98VarM6961v = lq4.m6961v(f31500e, k93Var2, 0);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1444706470);
                k93Var2.m6090p(false);
                f98VarM6961v = null;
            }
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new iy5(c04.f3512a.mo6876m().m12c());
                k93Var2.m6083l0(objM6051Q2);
            }
            iy5 iy5Var = (iy5) objM6051Q2;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zM6072g = k93Var2.m6072g(z3);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6072g || objM6051Q3 == c0769up) {
                objM6051Q3 = new d53(z3, (ef5) iy5Var, (nn1) null, (byte) 5);
                k93Var2.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var2, boolValueOf);
            mt7 mt7VarM8137c = ot7.m8137c(34.0f, 34.0f, 12);
            long j2 = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.45f, bc1.f2448b);
            boolean zM6070f2 = k93Var2.m6070f(qe8Var) | k93Var2.m6070f(ef5VarM4851u);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q4 == c0769up) {
                objM6051Q4 = new e29(qe8Var, ef5VarM4851u, (byte) 0);
                k93Var2.m6083l0(objM6051Q4);
            }
            c29Var2 = c29Var;
            f98 f98Var = f98VarM6961v;
            d39Var2 = d39Var;
            iz1.m5362i((w73) objM6051Q4, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, mt7VarM8137c, f31496a, j2, jM1005c, null, new me8((byte) 11), null, e72.m2831y(871495691, new k29(d39Var2, c29Var2, w73Var2, y73Var2, f98Var, bz0VarM5341K, ef5Var, ef5VarM4851u, qe8Var, ef5VarM4851u2, iy5Var, (byte) 0), k93Var2), k93Var2, 907542528, 197040, 17464);
            k93Var2 = k93Var2;
            String str2 = d39Var2.f5446J;
            int i5 = i3 & 14;
            boolean z4 = i5 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(d39Var2));
            int i6 = i3 & 112;
            if (i6 != 32 && ((i3 & 64) == 0 || !k93Var2.m6074h(c29Var2))) {
                z2 = false;
            }
            boolean z5 = z4 | z2;
            Object objM6051Q5 = k93Var2.m6051Q();
            if (z5 || objM6051Q5 == c0769up) {
                objM6051Q5 = new m98(d39Var2, c29Var2, null, (byte) 8);
                k93Var2.m6083l0(objM6051Q5);
            }
            ni0.m7556k((m83) objM6051Q5, k93Var2, str2);
            k93Var2.m6061a0(600892041, k93Var2.m6042H(str, Long.valueOf(j)));
            boolean zM6070f3 = k93Var2.m6070f(bz0VarM5341K) | k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6070f(qe8Var) | k93Var2.m6070f(ef5VarM4851u2);
            Object objM6051Q6 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q6 == c0769up) {
                objM6051Q6 = new l29(ef5VarM4851u2, bz0VarM5341K, qe8Var, ef5VarM4851u, (byte) 0);
                k93Var2.m6083l0(objM6051Q6);
            }
            cp4.m2026i(d39Var2, c29Var2, (y73) objM6051Q6, k93Var2, d39.f5436K | i5 | i6 | (i4 & 7168));
            k93Var2.m6090p(false);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(d39Var2, c29Var2, w73Var, w73Var2, y73Var, i, (byte) 12);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m9565i(bz0 bz0Var, qe8 qe8Var, ef5 ef5Var, w73 w73Var) {
        if (!bz0Var.m1383c(true, new k50(w73Var, ef5Var, (byte) 9)) || qe8Var == null) {
            return;
        }
        ((u32) qe8Var).m10600a();
    }
}
