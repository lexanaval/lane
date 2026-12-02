package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mn1 {

    /* JADX INFO: renamed from: a */
    public static final in1 f22503a;

    static {
        we2 we2Var = AbstractC0841wn.f38968a;
        long j = bc1.f2451e;
        long j2 = bc1.f2448b;
        f22503a = new in1(j, j2, j2, bc1.m1005c(0.38f, j2), bc1.m1005c(0.38f, j2));
    }

    /* JADX INFO: renamed from: a */
    public static final void m7246a(in1 in1Var, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-527864079);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(in1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lx0 lx0Var = kn1.f18301a;
            ob5 ob5VarM6747Q = ld0.m6747Q(ni0.m7531R(mr9.m7292C(C0863x8.m11969p(y95.m12518O(ob5Var, 3.0f, ot7.m8136b(4.0f)), in1Var.f14882a, e65.f7205r)), 0.0f, kn1.f18304d, 1), ld0.m6740H(k93Var), false, 14);
            int i3 = (i2 << 3) & 7168;
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6747Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            bh1Var.mo25g(yc1.f41668a, k93Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 9, i, in1Var, ob5Var, bh1Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7247b(ob5 ob5Var, in1 in1Var, y73 y73Var, k93 k93Var, int i, int i2) {
        int i3;
        int i4;
        k93Var.m6067d0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (k93Var.m6070f(in1Var) ? 32 : 16);
        }
        int i7 = i4 | (k93Var.m6074h(y73Var) ? 256 : 128);
        if (k93Var.m6053T(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                ob5Var = lb5.f19503i;
            }
            if (i6 != 0) {
                in1Var = f22503a;
            }
            m7246a(in1Var, ob5Var, e72.m2831y(-250345048, new C0821w3(y73Var, in1Var, (byte) 10), k93Var), k93Var, ((i7 >> 3) & 14) | 384 | ((i7 << 3) & 112));
        } else {
            k93Var.m6056W();
        }
        ob5 ob5Var2 = ob5Var;
        in1 in1Var2 = in1Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa(ob5Var2, in1Var2, y73Var, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7248c(String str, boolean z, in1 in1Var, ob5 ob5Var, n83 n83Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6070f(in1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(n83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            lx0 lx0Var = kn1.f18301a;
            float f = kn1.f18303c;
            C0964zz c0964zz = new C0964zz(f, true, new fr2((byte) 3));
            boolean z2 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objM6051Q = k93Var2.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new ln1((byte) 0, w73Var, z);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7972p(ob8.m7962f(ds7.m2498q(ob5Var, z, str, null, (w73) objM6051Q, 12), 1.0f), 112.0f, 48.0f, 280.0f, 48.0f), f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(c0964zz, lx0Var, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            if (n83Var == null) {
                k93Var2.m6065c0(-1597947094);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1597947093);
                float f2 = kn1.f18305e;
                ob5 ob5VarM7969m = ob8.m7969m(lb5.f19503i, f2, 0.0f, f2, f2, 2);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7969m);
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
                n83Var.mo25g(new bc1(z ? in1Var.f14884c : in1Var.f14886e), k93Var2, 0);
                k93Var2.m6090p(true);
                k93Var2.m6090p(false);
            }
            long j = z ? in1Var.f14883b : in1Var.f14885d;
            AbstractC0021ak.m333b(str, new if4(1.0f, true), new lx8(j, kn1.f18308h, kn1.f18309i, null, null, kn1.f18311k, null, null, kn1.f18302b, 0, kn1.f18310j, null, 16613240), null, 0, false, 1, 0, null, null, k93Var2, (i3 & 14) | 1572864, 952);
            k93Var2 = k93Var2;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qw0(str, z, in1Var, ob5Var, n83Var, w73Var, i, (byte) 2);
        }
    }
}
