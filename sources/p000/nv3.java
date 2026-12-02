package p000;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nv3 {

    /* JADX INFO: renamed from: a */
    public static final long f24433a = jo7.m5801h(4287203721L);

    /* JADX INFO: renamed from: a */
    public static final void m7734a(final int i, final int i2, final w73 w73Var, k93 k93Var, final boolean z) {
        int i3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-822431450);
        if ((i2 & 6) == 0) {
            i3 = (k93Var2.m6066d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= k93Var2.m6074h(w73Var) ? 256 : 128;
        }
        int i4 = i3;
        if (k93Var2.m6053T(i4 & 1, (i4 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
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
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7962f2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            k93Var2.m6065c0(-302420540);
            int i5 = 0;
            while (i5 < 3) {
                boolean z3 = i5 == i + (-1);
                float f = z3 ? 2.2f : 1.0f;
                if (f <= 0.0d) {
                    qy3.m9032a("invalid weight; must be greater than zero");
                }
                if (f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                }
                xo4.m12268c(k93Var2, C0863x8.m11969p(ob8.m7964h(new if4(f, true), 2.0f), z3 ? bc1.f2451e : f24433a, ot7.m8136b(1.0f)));
                i5++;
            }
            xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, false, true, lb5Var, 20.0f));
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 50.0f);
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            iw5 iw5Var = h21.f12063a;
            k93Var2 = k93Var;
            o99.m7857c(w73Var, ob5VarM7964h, z, mt7VarM8136b, h21.m4358a(bc1.f2451e, jo7.m5801h(4279045389L), jo7.m5801h(4282071867L), jo7.m5801h(4280427042L), k93Var2, 0), null, null, null, z14.f42694d, k93Var2, ((i4 >> 6) & 14) | 805306416 | ((i4 << 3) & 896), 480);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: mv3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i2 | 1);
                    nv3.m7734a(i, iM4828F, w73Var, (k93) obj, z);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7735b(int i, w73 w73Var, k93 k93Var, int i2) {
        int i3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1765243568);
        if ((i2 & 6) == 0) {
            i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10115t, k93Var2, 54);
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
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long j = bc1.f2451e;
            z14.m12806d(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.015f, j), e65.f7205r), 1.0f, bc1.m1005c(0.1f, j), mt7Var), false, null, null, z14.f42693c, k93Var2, ((i3 >> 3) & 14) | 1572864, 60);
            pw8.m8565b(ec4.m2880a((dl8) tk8.f34254Q.getValue(), new Object[]{Integer.valueOf(i)}, k93Var2), null, f24433a, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new lv3(i, i2, w73Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7736c(jv3 jv3Var, int i, w73 w73Var, boolean z, w73 w73Var2, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i2) {
        int i3;
        boolean z2 = z;
        w73 w73Var3 = w73Var2;
        w73Var.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-799730635);
        if ((i2 & 6) == 0) {
            i3 = (k93Var.m6066d(jv3Var == null ? -1 : jv3Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6066d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= k93Var.m6072g(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= k93Var.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 1048576 : 524288;
        }
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(ob5Var, 1.0f), iv3.f15262a, e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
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
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            uz0 uz0Var = uz0.f36301a;
            lb5 lb5Var = lb5.f19503i;
            iv3.m5321a(jv3Var, uz0Var.mo10593a(lb5Var), k93Var, i3 & 14);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            WeakHashMap weakHashMap = nn9.f24117w;
            int i4 = i3;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob5VarM7960d, s05.m9513l(k93Var).f24129l), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 16.0f, 7);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T);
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
            ob5 ob5VarM7533T2 = ni0.m7533T(ld0.m6747Q(ob8.m7962f(yc1.m12600a(lb5Var), 1.0f), ld0.m6740H(k93Var), false, 14), 0.0f, 20.0f, 0.0f, 24.0f, 5);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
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
            int i5 = i4 >> 3;
            int i6 = i5 & 14;
            m7735b(i, w73Var, k93Var, i5 & 126);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 36.0f));
            bh1Var.mo25g(yc1.f41668a, k93Var, Integer.valueOf(((i4 >> 15) & 112) | 6));
            k93Var.m6090p(true);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
            int i7 = i4 >> 6;
            z2 = z;
            w73Var3 = w73Var2;
            m7734a(i, i6 | (i7 & 112) | (i7 & 896), w73Var3, k93Var, z2);
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new z50(jv3Var, i, w73Var, z2, w73Var3, ob5Var, bh1Var, i2);
        }
    }
}
