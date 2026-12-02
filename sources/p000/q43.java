package p000;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q43 {

    /* JADX INFO: renamed from: a */
    public static final long f28331a;

    /* JADX INFO: renamed from: b */
    public static final long f28332b;

    static {
        int i = bc1.f2456j;
        f28331a = bc1.f2451e;
        f28332b = jo7.m5801h(4287203721L);
    }

    /* JADX INFO: renamed from: a */
    public static final void m8643a(final float f, final float f2, final w73 w73Var, ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        final ob5 ob5VarM7960d;
        int i3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1471333691);
        int i4 = i | (k93Var2.m6064c(f) ? 4 : 2);
        if ((i & 48) == 0) {
            i4 |= k93Var2.m6064c(f2) ? 32 : 16;
        }
        int i5 = i4 | (k93Var2.m6074h(w73Var) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            ob5VarM7960d = ob5Var;
        } else {
            ob5VarM7960d = ob5Var;
            i3 = i5 | (k93Var2.m6070f(ob5VarM7960d) ? 2048 : 1024);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            if (i6 != 0) {
                ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            }
            ob5 ob5VarM7533T = ni0.m7533T(ob5VarM7960d, 0.0f, f, 0.0f, f2, 5);
            ob5 ob5Var2 = ob5VarM7960d;
            C0890xz c0890xz = r00.f29642c;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var2, 0);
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
            m8647e(ni0.m7533T(lb5Var, 28.0f, 28.0f, 0.0f, 0.0f, 12), k93Var2, 6);
            ob5 ob5VarMo6714D = ob8.m7962f(lb5Var, 1.0f).mo6714D(new if4(1.0f, true));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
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
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, fv7.f10118w, k93Var2, 48);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            pw8.m8565b(ec4.m2880a((dl8) oj8.f25618L0.getValue(), new Object[0], k93Var2), null, f28331a, qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 12.0f));
            m8646d(ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var2), w73Var, null, 0.0f, k93Var2, (i3 >> 3) & 112, 12);
            ov6.m8196x(k93Var2, true, true, true);
            ob5VarM7960d = ob5Var2;
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: k43
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q43.m8643a(f, f2, w73Var, ob5VarM7960d, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8644b(final float f, final float f2, final boolean z, k93 k93Var, final int i) {
        ob5 ob5VarM6216A;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        C0890xz c0890xz = r00.f29642c;
        k93Var.m6067d0(1880269228);
        int i2 = i | (k93Var.m6064c(f) ? 4 : 2) | (k93Var.m6064c(f2) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7960d(lb5Var, 1.0f), 0.0f, f, 0.0f, f2, 5);
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            m8647e(ni0.m7533T(lb5Var, 28.0f, 28.0f, 0.0f, 0.0f, 12), k93Var, 6);
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 28.0f, 0.0f, 0.0f, 13);
            if (z) {
                k93Var.m6065c0(1400527883);
                ob5VarM6216A = kf2.m6216A(lb5Var, null, k93Var, 6, 1);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1400528362);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7533T2.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new iq2((byte) 20);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM2743a);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
            m8645c(ob8.m7964h(ob8.m7974r(ni0.m7533T(lb5Var, 28.0f, 0.0f, 0.0f, 0.0f, 14), 190.0f), 20.0f), null, k93Var, 6, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 30.0f));
            ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 28.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(30.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
            k93Var.m6065c0(623405861);
            int i3 = 0;
            while (i3 < 3) {
                xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, fv7.f10118w, k93Var, 48);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, lb5Var);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                int i4 = i3;
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a3);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P4);
                m8645c(ob8.m7970n(lb5Var, 64.0f), ot7.f26218a, k93Var, 6, 0);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 23.0f));
                m8645c(ob8.m7964h(ob8.m7974r(lb5Var, 80.0f), 12.0f), null, k93Var, 6, 2);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 17.0f));
                m8645c(ob8.m7964h(ob8.m7974r(lb5Var, 86.0f), 11.0f), null, k93Var, 6, 2);
                k93Var.m6090p(true);
                i3 = i4 + 1;
            }
            xo4.m12268c(k93Var, ov6.m8179g(k93Var, false, true, lb5Var, 28.0f));
            kx0 kx0Var2 = kx0Var;
            int i5 = 2;
            fy5.m3815d(ni0.m7531R(lb5Var, 28.0f, 0.0f, 2), 0.0f, bc1.m1005c(0.08f, bc1.f2451e), k93Var, 390, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 24.0f));
            lb5 lb5Var2 = lb5Var;
            float f3 = 28.0f;
            m8645c(ob8.m7964h(ob8.m7974r(ni0.m7533T(lb5Var, 28.0f, 0.0f, 0.0f, 0.0f, 14), 106.0f), 25.0f), null, k93Var, 6, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var2, 22.0f));
            k93Var.m6065c0(-1621361153);
            int i6 = 0;
            while (i6 < i5) {
                ob5 ob5VarM7530Q = ni0.m7530Q(lb5Var2, f3, 9.0f);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                kx0 kx0Var3 = kx0Var2;
                int iHashCode5 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l5 = k93Var.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7530Q);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P5);
                m8645c(ob8.m7970n(lb5Var2, 42.0f), ot7.f26218a, k93Var, 6, 0);
                lb5 lb5Var3 = lb5Var2;
                ob5 ob5VarM7533T3 = ni0.m7533T(lb5Var3, 14.0f, 0.0f, 0.0f, 0.0f, 14);
                xc1 xc1VarM11457a4 = wc1.m11457a(c0890xz, kx0Var3, k93Var, 0);
                int iHashCode6 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l6 = k93Var.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM7533T3);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a4);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P6);
                m8645c(ob8.m7964h(ob8.m7974r(lb5Var3, 94.0f), 14.0f), null, k93Var, 6, 2);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var3, 10.0f));
                m8645c(ob8.m7964h(ob8.m7974r(lb5Var3, 156.0f), 11.0f), null, k93Var, 6, 2);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
                i6++;
                i5 = 2;
                lb5Var2 = lb5Var3;
                kx0Var2 = kx0Var3;
                f3 = 28.0f;
            }
            ov6.m8196x(k93Var, false, true, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, f2, i, z) { // from class: l43

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f19113i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f19114j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f19115k;

                {
                    this.f19115k = z;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    q43.m8644b(this.f19113i, this.f19114j, this.f19115k, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8645c(ob5 ob5Var, mt7 mt7Var, k93 k93Var, int i, int i2) {
        k93Var.m6067d0(-1969388376);
        int i3 = (((i2 & 2) == 0 && k93Var.m6070f(mt7Var)) ? 32 : 16) | i;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
                int i4 = i2 & 2;
            } else if ((i2 & 2) != 0) {
                mt7Var = ot7.m8136b(6.0f);
            }
            k93Var.m6091q();
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob5Var, mt7Var), bc1.m1005c(0.08f, bc1.f2451e), e65.f7205r), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        mt7 mt7Var2 = mt7Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(ob5Var, mt7Var2, i, i2, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m8646d(final String str, final w73 w73Var, ob5 ob5Var, float f, k93 k93Var, final int i, final int i2) {
        int i3;
        ob5 ob5Var2;
        int i4;
        float f2;
        int i5;
        boolean z;
        final ob5 ob5Var3;
        final float f3;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        float f4;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1416410996);
        if ((i & 6) == 0) {
            i3 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var2.m6070f(ob5Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f2 = f;
                    if (k93Var2.m6064c(f2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var2.m6053T(i3 & 1, z)) {
                    if (i6 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i4 != 0) {
                        f4 = 14.0f;
                    } else {
                        f4 = f2;
                    }
                    ob5 ob5VarM7530Q = ni0.m7530Q(ds7.m2498q(e72.m2814h(ob5Var4, ot7.m8136b(12.0f)), false, null, new tr7(0), w73Var, 11), 2.0f, f4);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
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
                    ob5 ob5Var5 = ob5Var4;
                    pw8.m8565b(str, null, f28331a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, (i3 & 14) | 1597824, 48, 259882);
                    k93Var2 = k93Var2;
                    k93Var2.m6090p(true);
                    f3 = f4;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var2.m6056W();
                    ob5Var3 = ob5Var2;
                    f3 = f2;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: d43
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            q43.m8646d(str, w73Var, ob5Var3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i3 & 1, z)) {
                if (i6 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 != 0) {
                    f4 = 14.0f;
                } else {
                    f4 = f2;
                }
                ob5 ob5VarM7530Q2 = ni0.m7530Q(ds7.m2498q(e72.m2814h(ob5Var4, ot7.m8136b(12.0f)), false, null, new tr7(0), w73Var, 11), 2.0f, f4);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q2);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c2);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                ob5 ob5Var6 = ob5Var4;
                pw8.m8565b(str, null, f28331a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, (i3 & 14) | 1597824, 48, 259882);
                k93Var2 = k93Var2;
                k93Var2.m6090p(true);
                f3 = f4;
                ob5Var3 = ob5Var6;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: d43
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        q43.m8646d(str, w73Var, ob5Var3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 384;
        ob5Var2 = ob5Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                if (k93Var2.m6064c(f2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i3 & 1, z)) {
                if (i6 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 != 0) {
                    f4 = 14.0f;
                } else {
                    f4 = f2;
                }
                ob5 ob5VarM7530Q3 = ni0.m7530Q(ds7.m2498q(e72.m2814h(ob5Var4, ot7.m8136b(12.0f)), false, null, new tr7(0), w73Var, 11), 2.0f, f4);
                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7530Q3);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c3);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P3);
                ob5 ob5Var7 = ob5Var4;
                pw8.m8565b(str, null, f28331a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, (i3 & 14) | 1597824, 48, 259882);
                k93Var2 = k93Var2;
                k93Var2.m6090p(true);
                f3 = f4;
                ob5Var3 = ob5Var7;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: d43
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        q43.m8646d(str, w73Var, ob5Var3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var2.m6053T(i3 & 1, z)) {
            if (i6 != 0) {
                ob5Var4 = lb5.f19503i;
            } else {
                ob5Var4 = ob5Var2;
            }
            if (i4 != 0) {
                f4 = 14.0f;
            } else {
                f4 = f2;
            }
            ob5 ob5VarM7530Q4 = ni0.m7530Q(ds7.m2498q(e72.m2814h(ob5Var4, ot7.m8136b(12.0f)), false, null, new tr7(0), w73Var, 11), 2.0f, f4);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10105j, false);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7530Q4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c4);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P4);
            ob5 ob5Var8 = ob5Var4;
            pw8.m8565b(str, null, f28331a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, (i3 & 14) | 1597824, 48, 259882);
            k93Var2 = k93Var2;
            k93Var2.m6090p(true);
            f3 = f4;
            ob5Var3 = ob5Var8;
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
            f3 = f2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: d43
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q43.m8646d(str, w73Var, ob5Var3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m8647e(ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1701741962);
        if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
            String strM2880a = ec4.m2880a((dl8) oj8.f25683v0.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(24);
            long jM8959o2 = qu4.m8959o(33);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new iq2((byte) 17);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(ob5Var, false, (y73) objM6051Q), f28331a, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m8648f(final List list, final List list2, final Map map, final float f, final float f2, final yi4 yi4Var, final yi4 yi4Var2, final boolean z, final Set set, final boolean z2, final y73 y73Var, final long j, final boolean z3, final boolean z4, final boolean z5, final y73 y73Var2, final w73 w73Var, final w73 w73Var2, final bh1 bh1Var, k93 k93Var, final int i) {
        k93Var.m6067d0(1690901152);
        int i2 = i | (k93Var.m6070f(list) ? 4 : 2) | (k93Var.m6070f(list2) ? 32 : 16) | (k93Var.m6070f(map) ? 256 : 128) | (k93Var.m6064c(f) ? 2048 : 1024) | (k93Var.m6064c(f2) ? 16384 : 8192) | (k93Var.m6070f(yi4Var) ? 131072 : 65536) | (k93Var.m6070f(yi4Var2) ? 1048576 : 524288) | (k93Var.m6072g(z) ? 8388608 : 4194304) | (k93Var.m6070f(set) ? 67108864 : 33554432) | (k93Var.m6072g(z2) ? 536870912 : 268435456);
        int i3 = (k93Var.m6074h(y73Var) ? (char) 4 : (char) 2) | (k93Var.m6068e(j) ? ' ' : (char) 16) | (k93Var.m6072g(z3) ? (char) 256 : (char) 128) | (k93Var.m6072g(z4) ? (char) 2048 : (char) 1024) | (k93Var.m6072g(z5) ? (char) 16384 : (char) 8192) | (k93Var.m6074h(y73Var2) ? (char) 0 : (char) 0) | (k93Var.m6074h(w73Var) ? (char) 0 : (char) 0) | (k93Var.m6074h(w73Var2) ? (char) 0 : (char) 0) | (k93Var.m6074h(bh1Var) ? (char) 0 : (char) 0);
        if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (38347923 & i3) == 38347922) ? false : true)) {
            List listM12033M0 = z2 ? list : xb1.m12033M0(list, 2);
            long jMax = Math.max(j, list.size()) - ((long) listM12033M0.size());
            if (jMax < 0) {
                jMax = 0;
            }
            final boolean z6 = !z2 && (jMax > 0 || z3);
            ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
            iw5 iw5VarM7566p = ni0.m7566p(0.0f, f + 28.0f, 0.0f, f2 + 24.0f, 5);
            boolean zM6074h = ((i2 & 112) == 32) | ((i2 & 3670016) == 1048576) | ((i2 & 896) == 256) | ((i2 & 29360128) == 8388608) | ((i2 & 234881024) == 67108864) | ((458752 & i3) == 131072) | k93Var.m6074h(listM12033M0) | k93Var.m6072g(z6) | k93Var.m6068e(jMax) | ((i3 & 14) == 4) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((i3 & 7168) == 2048) | ((1879048192 & i2) == 536870912) | ((i3 & 3670016) == 1048576) | ((i3 & 29360128) == 8388608) | ((i3 & 234881024) == 67108864);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                final long j2 = jMax;
                final List list3 = listM12033M0;
                y73 y73Var3 = new y73() { // from class: m43
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        mi4 mi4Var = (mi4) obj;
                        mi4Var.getClass();
                        mi4.m7188S(mi4Var, "community-title", hz0.f13519l, 2);
                        List list4 = list2;
                        boolean zIsEmpty = list4.isEmpty();
                        Map map2 = map;
                        boolean z7 = z;
                        y73 y73Var4 = y73Var2;
                        byte b = 1;
                        if (!zIsEmpty) {
                            mi4.m7188S(mi4Var, "listening-heading", hz0.f13520m, 2);
                            mi4.m7188S(mi4Var, "listening-section", new bh1(1821511559, true, new e43(yi4Var2, list4, map2, z7, set, y73Var4)), 2);
                            mi4.m7188S(mi4Var, "community-divider", hz0.f13521n, 2);
                        }
                        mi4.m7188S(mi4Var, "friends-heading", hz0.f13522o, 2);
                        iq2 iq2Var = new iq2((byte) 16);
                        List list5 = list3;
                        mi4Var.m7191T(list5.size(), new C0236ga(iq2Var, list5, (byte) 24), new C0791va(list5, (byte) 13), new bh1(802480018, true, new am0(list5, map2, y73Var4, (byte) 3)));
                        boolean z8 = z6;
                        if (z8) {
                            mi4.m7188S(mi4Var, "footer:expand", new bh1(-1118569081, true, new C0012ab(j2, y73Var, b)), 2);
                        }
                        boolean z9 = z3;
                        boolean z10 = z4;
                        boolean z11 = z9 && z5 && !z10;
                        if ((z2 && (z9 || z10)) || z11) {
                            mi4.m7188S(mi4Var, "footer:more", new bh1(-1016092088, true, new C0683sd(z10, z11, w73Var, b)), 2);
                        }
                        mi4.m7188S(mi4Var, "badge-catalog-promo", new bh1(-1722501267, true, new C0658rp(b, w73Var2, z8)), 2);
                        bh1 bh1Var2 = bh1Var;
                        if (bh1Var2 != null) {
                            mi4.m7188S(mi4Var, "winter-tree", new bh1(-913615095, true, new f43(bh1Var2, z7, (byte) 0)), 2);
                        }
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(y73Var3);
                objM6051Q = y73Var3;
            }
            zl5.m13026e(ob5VarM7960d, yi4Var, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q, k93Var, ((i2 >> 12) & 112) | 6, 504);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(list, list2, map, f, f2, yi4Var, yi4Var2, z, set, z2, y73Var, j, z3, z4, z5, y73Var2, w73Var, w73Var2, bh1Var, i) { // from class: n43

                /* JADX INFO: renamed from: A */
                public final /* synthetic */ bh1 f23210A;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List f23211i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List f23212j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Map f23213k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ float f23214l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ float f23215m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ yi4 f23216n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ yi4 f23217o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ boolean f23218p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ Set f23219q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ boolean f23220r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ y73 f23221s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ long f23222t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ boolean f23223u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ boolean f23224v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ boolean f23225w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ y73 f23226x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ w73 f23227y;

                /* JADX INFO: renamed from: z */
                public final /* synthetic */ w73 f23228z;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    q43.m8648f(this.f23211i, this.f23212j, this.f23213k, this.f23214l, this.f23215m, this.f23216n, this.f23217o, this.f23218p, this.f23219q, this.f23220r, this.f23221s, this.f23222t, this.f23223u, this.f23224v, this.f23225w, this.f23226x, this.f23227y, this.f23228z, this.f23210A, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX INFO: renamed from: g */
    public static final void m8649g(final r43 r43Var, final List list, final Map map, final float f, final float f2, final yi4 yi4Var, final boolean z, final boolean z2, final Set set, final boolean z3, final boolean z4, final y73 y73Var, final w73 w73Var, final w73 w73Var2, final yi4 yi4Var2, final boolean z5, final y73 y73Var2, final long j, final boolean z6, final w73 w73Var3, final List list2, final bh1 bh1Var, k93 k93Var, final int i, final int i2) {
        int i3;
        int i4;
        k93 k93Var2;
        boolean z7;
        int i5;
        Object obj;
        ?? r3;
        boolean z8;
        boolean z9;
        k93 k93Var3 = k93Var;
        list.getClass();
        map.getClass();
        yi4Var.getClass();
        set.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var3.m6067d0(-1328963615);
        if ((i & 6) == 0) {
            i3 = (k93Var3.m6066d(r43Var.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? k93Var3.m6070f(list) : k93Var3.m6074h(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? k93Var3.m6070f(map) : k93Var3.m6074h(map) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var3.m6064c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var3.m6064c(f2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var3.m6070f(yi4Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var3.m6072g(z) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var3.m6072g(z2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= (i & 134217728) == 0 ? k93Var3.m6070f(set) : k93Var3.m6074h(set) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var3.m6072g(z3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var3.m6072g(z4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var3.m6074h(y73Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var3.m6074h(w73Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var3.m6074h(w73Var2) ? 2048 : 1024;
        }
        int i6 = i3;
        if ((i2 & 24576) == 0) {
            i4 |= k93Var3.m6070f(yi4Var2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= k93Var3.m6072g(z5) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= k93Var3.m6074h(y73Var2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= k93Var3.m6068e(j) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= k93Var3.m6072g(z6) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= k93Var3.m6074h(w73Var3) ? 536870912 : 268435456;
        }
        if (k93Var3.m6053T(i6 & 1, ((i6 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (((k93Var3.m6070f(list2) ? (char) 4 : (char) 2) | (k93Var3.m6074h(bh1Var) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            k93Var3.m6058Y();
            if ((i & 1) != 0 && !k93Var3.m6036B()) {
                k93Var3.m6056W();
            }
            k93Var3.m6091q();
            xv4 xv4Var = (xv4) k93Var3.m6078j(yv4.f42430a);
            final jy7 jy7VarM6740H = ld0.m6740H(k93Var3);
            Object[] objArr = {xv4Var, r43Var, yi4Var, jy7VarM6740H};
            int i7 = i6 & 14;
            boolean zM6070f = (i7 == 4) | k93Var3.m6070f(xv4Var) | ((i6 & 458752) == 131072) | k93Var3.m6070f(jy7VarM6740H);
            Object objM6051Q = k93Var3.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                z7 = true;
                i5 = i7;
                C0437lr c0437lr = new C0437lr(r43Var, xv4Var, yi4Var, jy7VarM6740H, (byte) 6);
                k93Var3.m6083l0(c0437lr);
                obj = c0437lr;
            } else {
                i5 = i7;
                z7 = true;
                obj = objM6051Q;
            }
            ni0.m7552i(objArr, (y73) obj, k93Var3);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7960d);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(te4.f33812a0);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var3);
            tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
            if (z2) {
                k93Var3.m6065c0(656087922);
                ob5 ob5VarMo10593a = uz0.f36301a.mo10593a(lb5Var);
                if (z) {
                    k93Var3.m6065c0(1683735077);
                    z9 = !f95.m3357y(k93Var3);
                    z8 = false;
                    k93Var3.m6090p(false);
                } else {
                    z8 = false;
                    k93Var3.m6065c0(656181072);
                    k93Var3.m6090p(false);
                    z9 = false;
                }
                dz0.m2626F(z8 ? 1 : 0, k93Var3, ob5VarMo10593a, z9);
                k93Var3.m6090p(z8);
                r3 = z8;
            } else {
                r3 = 0;
                k93Var3.m6065c0(656219579);
                k93Var3.m6090p(false);
            }
            k93 k93Var4 = k93Var;
            yb4.m12575e(r43Var, ob8.m7960d(lb5Var, 1.0f), x11.m11780Q(300, r3, qc4.f28607a, 2), "friends-content", e72.m2831y(697936949, new n83() { // from class: g43
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    bh1 bh1VarM2831y;
                    final r43 r43Var2 = (r43) obj2;
                    k93 k93Var5 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    r43Var2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var5.m6066d(r43Var2.ordinal()) ? 4 : 2;
                    }
                    if (k93Var5.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        int iOrdinal = r43Var2.ordinal();
                        final float f3 = f;
                        final float f4 = f2;
                        final boolean z10 = z;
                        if (iOrdinal != 0) {
                            w73 w73Var4 = w73Var3;
                            final bh1 bh1Var2 = bh1Var;
                            final r43 r43Var3 = r43Var;
                            if (iOrdinal != 1) {
                                final w73 w73Var5 = w73Var;
                                if (iOrdinal == 2) {
                                    k93Var5.m6065c0(702551339);
                                    q43.m8648f(list, list2, map, f3, f4, yi4Var, yi4Var2, z10, set, z5, y73Var2, j, z6, z3, z4, y73Var, w73Var5, w73Var4, bh1Var2, k93Var5, 0);
                                    k93Var5.m6090p(false);
                                } else {
                                    if (iOrdinal != 3) {
                                        throw tc5.m10163f(702512851, k93Var5, false);
                                    }
                                    k93Var5.m6065c0(702527527);
                                    if (bh1Var2 == null) {
                                        k93Var5.m6065c0(303523710);
                                        q43.m8643a(f3, f4, w73Var5, null, k93Var5, 0, 8);
                                        k93Var5.m6090p(false);
                                    } else {
                                        k93Var5.m6065c0(303653321);
                                        C0863x8.m11953b(ob8.m7960d(lb5.f19503i, 1.0f), null, e72.m2831y(1600470511, new n83() { // from class: j43
                                            @Override // p000.n83
                                            /* JADX INFO: renamed from: g */
                                            public final Object mo25g(Object obj5, Object obj6, Object obj7) {
                                                wz0 wz0Var = (wz0) obj5;
                                                k93 k93Var6 = (k93) obj6;
                                                int iIntValue2 = ((Integer) obj7).intValue();
                                                wz0Var.getClass();
                                                if ((iIntValue2 & 6) == 0) {
                                                    iIntValue2 |= k93Var6.m6070f(wz0Var) ? 4 : 2;
                                                }
                                                if (k93Var6.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                    float fM11728c = wz0Var.m11728c() * 0.38f;
                                                    float f5 = f3;
                                                    float f6 = fM11728c + f5;
                                                    lb5 lb5Var2 = lb5.f19503i;
                                                    ob5 ob5VarM7533T = ni0.m7533T(ld0.m6747Q(ob8.m7960d(lb5Var2, 1.0f), ld0.m6740H(k93Var6), false, 14), 0.0f, 0.0f, 0.0f, f4, 7);
                                                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var6, 0);
                                                    int iHashCode2 = Long.hashCode(k93Var6.f17470T);
                                                    n16 n16VarM6082l2 = k93Var6.m6082l();
                                                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var6, ob5VarM7533T);
                                                    ni1.f23866d.getClass();
                                                    k93Var6.m6071f0();
                                                    if (k93Var6.f17469S) {
                                                        k93Var6.m6080k(te4.f33812a0);
                                                    } else {
                                                        k93Var6.m6089o0();
                                                    }
                                                    tt4.m10372G(fv7.f10075F, k93Var6, xc1VarM11457a);
                                                    tt4.m10372G(fv7.f10074E, k93Var6, n16VarM6082l2);
                                                    tt4.m10372G(fv7.f10076G, k93Var6, Integer.valueOf(iHashCode2));
                                                    tt4.m10369D(k93Var6);
                                                    tt4.m10372G(fv7.f10073D, k93Var6, ob5VarM11941P2);
                                                    q43.m8643a(f5, 0.0f, w73Var5, ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), f6), k93Var6, 48, 0);
                                                    bh1Var2.mo25g(Boolean.valueOf(z10 && r43Var3 == r43Var2), k93Var6, 0);
                                                    k93Var6.m6090p(true);
                                                } else {
                                                    k93Var6.m6056W();
                                                }
                                                return dc9.f5870a;
                                            }
                                        }, k93Var5), k93Var5, 3078, 6);
                                        k93Var5.m6090p(false);
                                    }
                                    k93Var5.m6090p(false);
                                }
                            } else {
                                k93Var5.m6065c0(702516747);
                                if (bh1Var2 == null) {
                                    k93Var5.m6065c0(303395989);
                                    k93Var5.m6090p(false);
                                    bh1VarM2831y = null;
                                } else {
                                    k93Var5.m6065c0(303395990);
                                    bh1VarM2831y = e72.m2831y(1908742292, new x30(bh1Var2, z10, r43Var3, r43Var2), k93Var5);
                                    k93Var5.m6090p(false);
                                }
                                v43.m10948a(f3, f4, null, w73Var2, w73Var4, jy7VarM6740H, bh1VarM2831y, k93Var5, 0);
                                k93Var5.m6090p(false);
                            }
                        } else {
                            k93Var5.m6065c0(702512734);
                            q43.m8644b(f3, f4, z10, k93Var5, 0);
                            k93Var5.m6090p(false);
                        }
                    } else {
                        k93Var5.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var4), k93Var4, i5 | 27696, 0);
            k93Var4.m6090p(true);
            k93Var2 = k93Var4;
        } else {
            k93Var3.m6056W();
            k93Var2 = k93Var3;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: i43
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    q43.m8649g(r43Var, list, map, f, f2, yi4Var, z, z2, set, z3, z4, y73Var, w73Var, w73Var2, yi4Var2, z5, y73Var2, j, z6, w73Var3, list2, bh1Var, (k93) obj2, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }
}
