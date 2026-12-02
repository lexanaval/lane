package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g16 {

    /* JADX INFO: renamed from: a */
    public static final long f10347a = jo7.m5801h(4287203721L);

    /* JADX INFO: renamed from: b */
    public static final long f10348b = bc1.m1005c(0.1f, bc1.f2451e);

    /* JADX INFO: renamed from: c */
    public static final List f10349c = zl5.m13005E(new pe8(jo7.m5801h(4281681230L), 4542510732878796554L, 1.4f, 0.66f, 0.74f), new pe8(jo7.m5801h(4280758841L), 4570613191390747689L, 0.9f, 0.45f, 0.33f));

    /* JADX INFO: renamed from: a */
    public static final void m3900a(String str, y73 y73Var, w73 w73Var, if4 if4Var, k93 k93Var, int i) {
        int i2;
        y73 y73Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-516544580);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6070f(if4Var) ? 2048 : 1024;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new qz2();
                k93Var2.m6083l0(objM6051Q);
            }
            qz2 qz2Var = (qz2) objM6051Q;
            mt7 mt7VarM8135a = ot7.m8135a(50);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(if4Var, 56.0f), mt7VarM8135a);
            long j = bc1.f2451e;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.015f, j), e65.f7205r), 1.0f, f10348b, mt7VarM8135a);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new g40(qz2Var, (byte) 1);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM7533T = ni0.m7533T(ds7.m2498q(ob5VarM6292o, false, null, null, (w73) objM6051Q2, 15), 18.0f, 0.0f, str.length() == 0 ? 18.0f : 0.0f, 0.0f, 10);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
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
            int i3 = i2;
            lq3.m6935a(y95.m12505A(), null, ob8.m7970n(lb5.f19503i, 22.0f), jo7.m5801h(4284047719L), k93Var2, 3504, 0);
            ob5 ob5VarM6236p = kf2.m6236p(new if4(1.0f, true), qz2Var);
            Object objM6051Q3 = k93Var2.m6051Q();
            byte b = 14;
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = new xs5(b);
                k93Var2.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM6236p, false, (y73) objM6051Q3);
            te8 te8Var = new te8(j);
            lx8 lx8Var = new lx8(j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, 0L, null, 16777180);
            u74 u74Var = new u74(0, 0, 3, 116);
            boolean z = (i3 & 896) == 256;
            Object objM6051Q4 = k93Var2.m6051Q();
            if (z || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0790v9(w73Var, (byte) 7);
                k93Var2.m6083l0(objM6051Q4);
            }
            int i4 = i3 & 112;
            k93Var2 = k93Var;
            gw0.m4313b(str, y73Var, ob5VarM2744b, false, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q4, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-1501802181, new C0793vc(str, b), k93Var2), k93Var2, (i3 & 14) | 102236160 | i4, 221184, 15896);
            y73Var2 = y73Var;
            if (str.length() > 0) {
                k93Var2.m6065c0(-1293236558);
                boolean z2 = i4 == 32;
                Object objM6051Q5 = k93Var2.m6051Q();
                if (z2 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new C0313id(y73Var2, (byte) 15);
                    k93Var2.m6083l0(objM6051Q5);
                }
                z14.m12806d((w73) objM6051Q5, null, false, null, null, ni0.f23864y, k93Var2, 1572864, 62);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1435418134);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            y73Var2 = y73Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(str, y73Var2, w73Var, if4Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m3901b(int i, k93 k93Var) {
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        k93Var.m6067d0(477493377);
        if (k93Var.m6053T(i & 1, i != 0)) {
            lb5 lb5Var = lb5.f19503i;
            float f = 1.0f;
            ob5 ob5VarM6216A = kf2.m6216A(ob8.m7962f(lb5Var, 1.0f), null, k93Var, 6, 1);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new xs5((byte) 18);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarM6216A, (y73) objM6051Q);
            byte b = 3;
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(12.0f, true, new fr2(b)), kx0Var, k93Var, 6);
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
            k93Var.m6065c0(266074358);
            int i2 = 0;
            while (i2 < b) {
                ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, f), 0.0f, 8.0f, 1);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7531R);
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
                ob5 ob5VarM2814h = e72.m2814h(ob8.m7970n(lb5Var, 52.0f), ot7.f26218a);
                long j = bc1.f2451e;
                long jM1005c = bc1.m1005c(0.07f, j);
                nk3 nk3Var = e65.f7205r;
                qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var), k93Var, 0);
                int i3 = i2;
                ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 14.0f, 0.0f, 0.0f, 0.0f, 14);
                xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, kx0Var, k93Var, 0);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7533T);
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
                qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7971o(lb5Var, 150.0f, 17.0f), ot7.m8136b(6.0f)), bc1.m1005c(0.07f, j), nk3Var), k93Var, 0);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 8.0f));
                qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7971o(lb5Var, 100.0f, 13.0f), ot7.m8136b(5.0f)), bc1.m1005c(0.05f, j), nk3Var), k93Var, 0);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
                i2 = i3 + 1;
                b = 3;
                f = 1.0f;
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yi5(i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x0247  */
    /* JADX WARN: Code duplicated, block: B:52:0x025b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0265  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m3902c(String str, String str2, w73 w73Var, k93 k93Var, int i, int i2) {
        int i3;
        w73 w73Var2;
        int i4;
        boolean z;
        w73 w73Var3;
        hj7 hj7VarM6095u;
        w73 w73Var4;
        lb5 lb5Var;
        boolean z2;
        dc4 dc4Var;
        long j;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1070089088);
        if ((i & 6) == 0) {
            i3 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var2.m6070f(str2) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                w73Var2 = w73Var;
                i3 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i4 & 1, z)) {
                if (i5 != 0) {
                    w73Var4 = null;
                } else {
                    w73Var4 = w73Var2;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                s15 s15VarM9036c = qz0.m9036c(new mx0(0.0f, -0.25f), false);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7960d);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z2 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z2) {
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
                ob5 ob5VarM6747Q = ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM6747Q);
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
                vv6.m11118d(hr3.m4698b((ae2) ud2.f35467i.getValue(), k93Var2, 0), null, ob8.m7971o(lb5Var, 44.0f, 38.0f), null, null, 0.0f, null, k93Var2, 440, 120);
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 16.0f));
                j = bc1.f2451e;
                pw8.m8565b(str, null, j, qu4.m8959o(19), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var, (i4 & 14) | 1597824, 0, 260906);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 10.0f));
                pw8.m8565b(str2, null, f10347a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, ((i4 >> 3) & 14) | 24960, 48, 258922);
                k93Var2 = k93Var;
                if (w73Var4 != null) {
                    tc5.m10179v(k93Var2, -1353117425, lb5Var, 14.0f, k93Var2);
                    pw8.m8565b(ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var2), ni0.m7530Q(C0863x8.m11969p(ds7.m2498q(e72.m2814h(lb5Var, ot7.m8135a(50)), false, null, new tr7(0), w73Var4, 11), bc1.m1005c(0.05f, j), e65.f7205r), 22.0f, 14.0f), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-1352703234);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                w73Var3 = w73Var4;
            } else {
                k93Var2.m6056W();
                w73Var3 = w73Var2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new vz0(str, str2, w73Var3, i, i2, (byte) 1);
            }
        }
        i3 |= 384;
        w73Var2 = w73Var;
        i4 = i3;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var2.m6053T(i4 & 1, z)) {
            if (i5 != 0) {
                w73Var4 = null;
            } else {
                w73Var4 = w73Var2;
            }
            lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            s15 s15VarM9036c2 = qz0.m9036c(new mx0(0.0f, -0.25f), false);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7960d2);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            z2 = k93Var2.f17469S;
            dc4Var = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c2);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var2, numValueOf2);
            tt4.m10369D(k93Var2);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P3);
            ob5 ob5VarM6747Q2 = ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14);
            xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM6747Q2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var7, k93Var2);
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P4);
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35467i.getValue(), k93Var2, 0), null, ob8.m7971o(lb5Var, 44.0f, 38.0f), null, null, 0.0f, null, k93Var2, 440, 120);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 16.0f));
            j = bc1.f2451e;
            pw8.m8565b(str, null, j, qu4.m8959o(19), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var, (i4 & 14) | 1597824, 0, 260906);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 10.0f));
            pw8.m8565b(str2, null, f10347a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, ((i4 >> 3) & 14) | 24960, 48, 258922);
            k93Var2 = k93Var;
            if (w73Var4 != null) {
                tc5.m10179v(k93Var2, -1353117425, lb5Var, 14.0f, k93Var2);
                pw8.m8565b(ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var2), ni0.m7530Q(C0863x8.m11969p(ds7.m2498q(e72.m2814h(lb5Var, ot7.m8135a(50)), false, null, new tr7(0), w73Var4, 11), bc1.m1005c(0.05f, j), e65.f7205r), 22.0f, 14.0f), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1352703234);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            w73Var3 = w73Var4;
        } else {
            k93Var2.m6056W();
            w73Var3 = w73Var2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vz0(str, str2, w73Var3, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m3903d(float f, w73 w73Var, y73 y73Var, j16 j16Var, k93 k93Var, int i) {
        j16 j16Var2;
        int i2;
        j16 j16Var3;
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-1161461644);
        int i3 = i | (k93Var.m6064c(f) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | 1024;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-7169);
                    j16Var3 = (j16) x11.m11772I(fk7.m3566a(j16.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-7169);
                j16Var3 = j16Var;
            }
            k93Var.m6091q();
            i16 i16Var = (i16) fy5.m3832u(j16Var3.f15533c, k93Var, 0).getValue();
            boolean zM6074h = k93Var.m6074h(j16Var3);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                bt5 bt5Var = new bt5(1, j16Var3, j16.class, "updateQuery", "updateQuery(Ljava/lang/String;)V", 0, (byte) 6);
                k93Var.m6083l0(bt5Var);
                objM6051Q = bt5Var;
            }
            y73 y73Var2 = (y73) ((x83) objM6051Q);
            boolean zM6074h2 = k93Var.m6074h(j16Var3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new dy4(0, j16Var3, j16.class, "submitSearch", "submitSearch()V", 0, (byte) 16);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var2 = (w73) ((x83) objM6051Q2);
            boolean zM6074h3 = k93Var.m6074h(j16Var3);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q3 == c0769up) {
                dy4 dy4Var = new dy4(0, j16Var3, j16.class, "retry", "retry()V", 0, (byte) 17);
                k93Var.m6083l0(dy4Var);
                objM6051Q3 = dy4Var;
            }
            int i4 = (i2 << 3) & 112;
            int i5 = i2 << 12;
            m3904e(i16Var, f, y73Var2, w73Var2, (w73) ((x83) objM6051Q3), w73Var, y73Var, null, k93Var, i4 | (458752 & i5) | (i5 & 3670016));
            j16Var2 = j16Var3;
        } else {
            k93Var.m6056W();
            j16Var2 = j16Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ia0(f, w73Var, y73Var, j16Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:110:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:113:0x0422  */
    /* JADX WARN: Code duplicated, block: B:114:0x0426  */
    /* JADX WARN: Code duplicated, block: B:117:0x043d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0440  */
    /* JADX WARN: Code duplicated, block: B:121:0x0443  */
    /* JADX WARN: Code duplicated, block: B:123:0x0446  */
    /* JADX WARN: Code duplicated, block: B:125:0x0449  */
    /* JADX WARN: Code duplicated, block: B:127:0x047e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0487  */
    /* JADX WARN: Code duplicated, block: B:131:0x0495  */
    /* JADX WARN: Code duplicated, block: B:132:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:139:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:142:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0500  */
    /* JADX WARN: Code duplicated, block: B:149:0x050f  */
    /* JADX WARN: Code duplicated, block: B:152:0x053a  */
    /* JADX WARN: Code duplicated, block: B:153:0x054b  */
    /* JADX WARN: Code duplicated, block: B:154:0x057b  */
    /* JADX INFO: renamed from: e */
    public static final void m3904e(i16 i16Var, float f, y73 y73Var, w73 w73Var, w73 w73Var2, w73 w73Var3, y73 y73Var2, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        C0769up c0769up;
        int iOrdinal;
        boolean z;
        boolean z2;
        boolean z3;
        Object objM6051Q;
        boolean z4;
        y73 y73Var3 = y73Var2;
        k93 k93Var2 = k93Var;
        i16Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        y73Var3.getClass();
        k93Var2.m6067d0(486081174);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(i16Var) : k93Var2.m6074h(i16Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6064c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6074h(y73Var3) ? 1048576 : 524288;
        }
        int i3 = i2 | 12582912;
        if (k93Var2.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
            kz2 kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
            e42 e42Var = (e42) k93Var2.m6078j(oj1.f25525h);
            k93Var2.m6065c0(-1027414577);
            WeakHashMap weakHashMap = nn9.f24117w;
            float fMo854b0 = e42Var.mo854b0(s05.m9513l(k93Var2).f24120c.m5833e().f24595d);
            k93Var2.m6090p(false);
            Object objM6051Q2 = k93Var2.m6051Q();
            lb5 lb5Var = lb5.f19503i;
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = k15.m5965v(lb5Var, jo7.m5801h(4279045389L), f10349c, null, 12);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarMo6714D = ob8.m7960d(lb5Var, 1.0f).mo6714D((ob5) objM6051Q2);
            boolean zM6074h = k93Var2.m6074h(kz2Var);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up2) {
                objM6051Q3 = new n40(kz2Var, (byte) 3);
                k93Var2.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarMo6714D, kz2Var, (PointerInputEventHandler) objM6051Q3);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM1243a);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z5) {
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
            ob5 ob5VarM5440H = j15.m5440H(ob8.m7960d(lb5Var, 1.0f));
            gb2 gb2Var = new gb2(f);
            gb2 gb2Var2 = new gb2(fMo854b0);
            if (gb2Var.compareTo(gb2Var2) < 0) {
                gb2Var = gb2Var2;
            }
            ob5 ob5VarM7531R = ni0.m7531R(ni0.m7533T(ob5VarM5440H, 0.0f, 18.0f, 0.0f, gb2Var.f10801i, 5), 24.0f, 0.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
            boolean zM6074h2 = k93Var2.m6074h(kz2Var) | ((458752 & i3) == 131072);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6074h2 || objM6051Q4 == c0769up2) {
                objM6051Q4 = new C0164ec(kz2Var, w73Var3, (byte) 3);
                k93Var2.m6083l0(objM6051Q4);
            }
            w73 w73Var4 = (w73) objM6051Q4;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long j = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.02f, j);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var);
            long j2 = f10348b;
            z14.m12806d(w73Var4, kg3.m6292o(ob5VarM11969p, 1.0f, j2, mt7Var), false, null, null, ni0.f23862w, k93Var, 1572864, 60);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 22.0f));
            String strM2880a = ec4.m2880a((dl8) cj8.f4484n.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(25);
            p13 p13Var = p13.f26602n;
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == c0769up2) {
                objM6051Q5 = new xs5((byte) 17);
                k93Var.m6083l0(objM6051Q5);
            }
            pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q5), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 22.0f, k93Var, lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM8180h);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            String str = i16Var.f13609a;
            boolean zM6074h3 = ((i3 & 7168) == 2048) | k93Var.m6074h(kz2Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h3) {
                c0769up = c0769up2;
            } else {
                c0769up = c0769up2;
                if (objM6051Q6 == c0769up) {
                }
                C0769up c0769up3 = c0769up;
                m3900a(str, y73Var, (w73) objM6051Q6, new if4(1.0f, true), k93Var, (i3 >> 3) & 112);
                ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 56.0f), mt7Var), bc1.m1005c(0.015f, j), nk3Var), 1.0f, j2, mt7Var);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM6292o);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P4);
                lq3.m6935a(o99.m7834E(), ec4.m2880a((dl8) kk8.f18127A0.getValue(), new Object[0], k93Var), v15.m10875G(ob8.m7970n(lb5Var, 24.0f), -45.0f), jo7.m5801h(4284047719L), k93Var, 3072, 0);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, true, true, lb5Var, 18.0f));
                ob5 ob5VarMo6714D2 = ob8.m7962f(lb5Var, 1.0f).mo6714D(new if4(1.0f, true));
                s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l5 = k93Var2.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarMo6714D2);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c3);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
                iOrdinal = i16Var.f13610b.ordinal();
                if (iOrdinal != 0) {
                    y73Var3 = y73Var2;
                    k93Var2.m6065c0(-1621117332);
                    m3902c(ec4.m2880a((dl8) xj8.f40474n0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) cj8.f4433L.getValue(), new Object[0], k93Var2), null, k93Var2, 0, 4);
                    k93Var2.m6090p(false);
                } else if (iOrdinal != 1) {
                    y73Var3 = y73Var2;
                    k93Var2.m6065c0(-1621111884);
                    m3902c(ec4.m2880a((dl8) xj8.f40474n0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) xj8.f40420H.getValue(), new Object[0], k93Var2), null, k93Var2, 0, 4);
                    k93Var2.m6090p(false);
                } else if (iOrdinal != 2) {
                    y73Var3 = y73Var2;
                    k93Var2.m6065c0(-1621106387);
                    m3901b(0, k93Var2);
                    k93Var2.m6090p(false);
                } else if (iOrdinal != 3) {
                    k93Var2.m6065c0(-1621103306);
                    if (i16Var.f13611c.isEmpty()) {
                        k93Var2.m6065c0(1285412446);
                        z4 = false;
                        m3902c(ec4.m2880a((dl8) gk8.f11364N0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) tk8.f34255Q0.getValue(), new Object[0], k93Var2), null, k93Var2, 0, 4);
                        k93Var2.m6090p(false);
                        y73Var3 = y73Var2;
                    } else {
                        k93Var2.m6065c0(1285626377);
                        C0964zz c0964zz = new C0964zz(12.0f, true, new fr2((byte) 3));
                        ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                        if ((i3 & 14) != 4 || ((i3 & 8) != 0 && k93Var2.m6074h(i16Var))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zM6074h4 = z | k93Var2.m6074h(kz2Var);
                        if ((i3 & 3670016) == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zM6074h4 | z2;
                        objM6051Q = k93Var2.m6051Q();
                        if (!z3 || objM6051Q == c0769up3) {
                            y73Var3 = y73Var2;
                            objM6051Q = new kf3((Object) i16Var, (Object) kz2Var, (Object) y73Var3, (byte) 23);
                            k93Var2.m6083l0(objM6051Q);
                        } else {
                            y73Var3 = y73Var2;
                        }
                        zl5.m13026e(ob5VarM7960d, null, null, c0964zz, null, null, false, null, (y73) objM6051Q, k93Var2, 24582, 494);
                        k93Var2 = k93Var2;
                        z4 = false;
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(z4);
                } else {
                    if (iOrdinal == 4) {
                        throw tc5.m10163f(-1621118115, k93Var2, false);
                    }
                    k93Var2.m6065c0(-1621076810);
                    m3902c(ec4.m2880a((dl8) oj8.f25610H0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) oj8.f25599C.getValue(), new Object[0], k93Var2), w73Var2, k93Var2, (i3 >> 6) & 896, 0);
                    k93Var2.m6090p(false);
                    y73Var3 = y73Var2;
                }
                ov6.m8196x(k93Var2, true, true, true);
                ob5Var2 = lb5Var;
            }
            objM6051Q6 = new C0164ec(w73Var, kz2Var);
            k93Var.m6083l0(objM6051Q6);
            C0769up c0769up4 = c0769up;
            m3900a(str, y73Var, (w73) objM6051Q6, new if4(1.0f, true), k93Var, (i3 >> 3) & 112);
            ob5 ob5VarM6292o2 = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 56.0f), mt7Var), bc1.m1005c(0.015f, j), nk3Var), 1.0f, j2, mt7Var);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode6 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l6 = k93Var.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM6292o2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c4);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P6);
            lq3.m6935a(o99.m7834E(), ec4.m2880a((dl8) kk8.f18127A0.getValue(), new Object[0], k93Var), v15.m10875G(ob8.m7970n(lb5Var, 24.0f), -45.0f), jo7.m5801h(4284047719L), k93Var, 3072, 0);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, true, true, lb5Var, 18.0f));
            ob5 ob5VarMo6714D3 = ob8.m7962f(lb5Var, 1.0f).mo6714D(new if4(1.0f, true));
            s15 s15VarM9036c5 = qz0.m9036c(mx0Var, false);
            int iHashCode7 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l7 = k93Var2.m6082l();
            ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var2, ob5VarMo6714D3);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c5);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l7);
            ml1.m7232t(iHashCode7, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P7);
            iOrdinal = i16Var.f13610b.ordinal();
            if (iOrdinal != 0) {
                y73Var3 = y73Var2;
                k93Var2.m6065c0(-1621117332);
                m3902c(ec4.m2880a((dl8) xj8.f40474n0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) cj8.f4433L.getValue(), new Object[0], k93Var2), null, k93Var2, 0, 4);
                k93Var2.m6090p(false);
            } else if (iOrdinal != 1) {
                y73Var3 = y73Var2;
                k93Var2.m6065c0(-1621111884);
                m3902c(ec4.m2880a((dl8) xj8.f40474n0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) xj8.f40420H.getValue(), new Object[0], k93Var2), null, k93Var2, 0, 4);
                k93Var2.m6090p(false);
            } else if (iOrdinal != 2) {
                y73Var3 = y73Var2;
                k93Var2.m6065c0(-1621106387);
                m3901b(0, k93Var2);
                k93Var2.m6090p(false);
            } else if (iOrdinal != 3) {
                k93Var2.m6065c0(-1621103306);
                if (i16Var.f13611c.isEmpty()) {
                    k93Var2.m6065c0(1285412446);
                    z4 = false;
                    m3902c(ec4.m2880a((dl8) gk8.f11364N0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) tk8.f34255Q0.getValue(), new Object[0], k93Var2), null, k93Var2, 0, 4);
                    k93Var2.m6090p(false);
                    y73Var3 = y73Var2;
                } else {
                    k93Var2.m6065c0(1285626377);
                    C0964zz c0964zz2 = new C0964zz(12.0f, true, new fr2((byte) 3));
                    ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                    if ((i3 & 14) != 4) {
                        z = true;
                    } else {
                        z = true;
                    }
                    boolean zM6074h5 = z | k93Var2.m6074h(kz2Var);
                    if ((i3 & 3670016) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zM6074h5 | z2;
                    objM6051Q = k93Var2.m6051Q();
                    if (z3) {
                        y73Var3 = y73Var2;
                        objM6051Q = new kf3((Object) i16Var, (Object) kz2Var, (Object) y73Var3, (byte) 23);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        y73Var3 = y73Var2;
                        objM6051Q = new kf3((Object) i16Var, (Object) kz2Var, (Object) y73Var3, (byte) 23);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    zl5.m13026e(ob5VarM7960d2, null, null, c0964zz2, null, null, false, null, (y73) objM6051Q, k93Var2, 24582, 494);
                    k93Var2 = k93Var2;
                    z4 = false;
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(z4);
            } else {
                if (iOrdinal == 4) {
                    throw tc5.m10163f(-1621118115, k93Var2, false);
                }
                k93Var2.m6065c0(-1621076810);
                m3902c(ec4.m2880a((dl8) oj8.f25610H0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) oj8.f25599C.getValue(), new Object[0], k93Var2), w73Var2, k93Var2, (i3 >> 6) & 896, 0);
                k93Var2.m6090p(false);
                y73Var3 = y73Var2;
            }
            ov6.m8196x(k93Var2, true, true, true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f16(i16Var, f, y73Var, w73Var, w73Var2, w73Var3, y73Var3, ob5Var2, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m3905f(re9 re9Var, w73 w73Var, k93 k93Var, int i) {
        String upperCase;
        lb5 lb5Var;
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1255530193);
        int i3 = i | ((i & 8) == 0 ? k93Var2.m6070f(re9Var) : k93Var2.m6074h(re9Var) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16);
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ds7.m2498q(e72.m2814h(ob8.m7962f(lb5Var2, 1.0f), ot7.m8136b(18.0f)), false, null, new tr7(0), w73Var, 11), 0.0f, 8.0f, 1);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 52.0f), ot7.f26218a), jo7.m5801h(4280890170L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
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
            String str = re9Var.f30383a;
            String str2 = re9Var.f30385c;
            Character chM7648j0 = nl8.m7648j0(str);
            if (chM7648j0 != null) {
                String strValueOf = String.valueOf(chM7648j0.charValue());
                strValueOf.getClass();
                upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } else {
                upperCase = "?";
            }
            long j = bc1.f2451e;
            pw8.m8565b(upperCase, null, j, qu4.m8959o(20), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            if (nl8.m7654p0(re9Var.f30387e)) {
                lb5Var = lb5Var2;
                i2 = 0;
                k93Var.m6065c0(1325888809);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1325748503);
                lb5Var = lb5Var2;
                l14.m6457d(re9Var.f30387e, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                i2 = 0;
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 14.0f));
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, i2);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            String str3 = re9Var.f30383a;
            if (nl8.m7654p0(str3)) {
                str3 = str2;
            }
            pw8.m8565b(str3, null, j, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 4.0f));
            String strConcat = "@".concat(nl8.m7661w0(str2, "@"));
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(13);
            long j2 = f10347a;
            pw8.m8565b(strConcat, null, j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
            lq3.m6935a(l14.m6473u(), null, ob8.m7970n(lb5Var, 22.0f), j2, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(re9Var, w73Var, i, (byte) 8);
        }
    }
}
