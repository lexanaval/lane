package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qx6 {

    /* JADX INFO: renamed from: a */
    public static final long f29528a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final List f29529b = zl5.m13005E(new bc1(jo7.m5801h(4285612861L)), new bc1(jo7.m5801h(4287137607L)), new bc1(jo7.m5801h(4286941573L)), new bc1(jo7.m5801h(4285953922L)), new bc1(jo7.m5801h(4286940549L)), new bc1(jo7.m5801h(4285039944L)));

    /* JADX INFO: renamed from: a */
    public static final void m9016a(final int i, final float f, final float f2, final lx8 lx8Var, final lx8 lx8Var2, final lx8 lx8Var3, k93 k93Var, final int i2) {
        int i3;
        k93 k93Var2;
        k93Var.m6067d0(1208192702);
        if ((i2 & 6) == 0) {
            i3 = (k93Var.m6066d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6064c(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= k93Var.m6064c(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= k93Var.m6070f(lx8Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= k93Var.m6070f(lx8Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= k93Var.m6070f(lx8Var3) ? 131072 : 65536;
        }
        int i4 = i3;
        if (k93Var.m6053T(i4 & 1, (i4 & 74899) != 74898)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            C0964zz c0964zz = new C0964zz(f, true, new fr2((byte) 3));
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0964zz, kx0Var, k93Var, 0);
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
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            String str = (String) m9023h().get(i);
            long j = bc1.f2451e;
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new mu6((byte) 12);
                k93Var.m6083l0(objM6051Q);
            }
            int i5 = i4 << 12;
            pw8.m8565b(str, e38.m2744b(ob5VarM7962f2, false, (y73) objM6051Q), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, lx8Var, k93Var, 384, i5 & 29360128, 131064);
            boolean z2 = (i4 & 14) == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                objM6051Q2 = m9021f(i);
                k93Var.m6083l0(objM6051Q2);
            }
            C0699st c0699st = (C0699st) objM6051Q2;
            xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(f2, true, new fr2((byte) 3)), kx0Var, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8566c(c0699st, null, jo7.m5801h(4287795858L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, lx8Var2, k93Var, 384, i5 & 234881024, 262138);
            k93Var2 = k93Var;
            if (i == 5) {
                k93Var2.m6065c0(-556761109);
                pw8.m8565b(jd4.m5641b(mc4.f21719i6, new Object[0]), ob8.m7962f(lb5Var, 1.0f), jo7.m5801h(4284637794L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, lx8Var3, k93Var2, 432, (i4 << 6) & 29360128, 131064);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-556602544);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: nx6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qx6.m9016a(i, f, f2, lx8Var, lx8Var2, lx8Var3, (k93) obj, i15.m4828F(i2 | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9017b(int i, w73 w73Var, k93 k93Var) {
        w73 w73Var2;
        k93 k93Var2;
        k93Var.m6067d0(-1427451474);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            w73Var2 = w73Var;
            k93Var2 = k93Var;
            qp4.m8843b(w73Var2, ob8.m7970n(lb5.f19503i, 46.0f), false, ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var), null, yb4.f41630f, k93Var2, (i2 & 14) | 196656, 20);
        } else {
            w73Var2 = w73Var;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0202fd((byte) 9, i, w73Var2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9018c(int i, int i2, k93 k93Var, ob5 ob5Var) {
        k93Var.m6067d0(-1859300259);
        int i3 = (k93Var.m6066d(i) ? 4 : 2) | i2 | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            yb4.m12575e(Integer.valueOf(i), ob5Var, x11.m11780Q(800, 0, null, 6), "premiumPalette", yb4.f41631g, k93Var, (i3 & 14) | 28032 | (i3 & 112), 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pk2(i, ob5Var, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9019d(rx6 rx6Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, boolean z, int i, y73 y73Var, w73 w73Var3, boolean z2, boolean z3, bh1 bh1Var, k93 k93Var, int i2) {
        k93 k93Var2;
        ob5 ob5Var2;
        bh1 bh1Var2;
        bh1 bh1Var3;
        ob5 ob5Var3;
        l12 l12Var;
        y73 y73Var2;
        C0769up c0769up;
        lb5 lb5Var;
        rx6Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-55662503);
        int i3 = i2 | (k93Var.m6070f(rx6Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | 3072 | (k93Var.m6072g(z) ? 16384 : 8192) | (k93Var.m6066d(i) ? 131072 : 65536) | (k93Var.m6074h(y73Var) ? 1048576 : 524288) | (k93Var.m6074h(w73Var3) ? 8388608 : 4194304) | (k93Var.m6072g(z2) ? 67108864 : 33554432) | (k93Var.m6072g(z3) ? 536870912 : 268435456);
        if (k93Var.m6053T(i3 & 1, (306783379 & i3) != 306783378)) {
            k93Var.m6058Y();
            int i4 = i2 & 1;
            lb5 lb5Var2 = lb5.f19503i;
            if (i4 == 0 || k93Var.m6036B()) {
                bh1Var3 = yb4.f41628d;
                ob5Var3 = lb5Var2;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var;
                bh1Var3 = bh1Var;
            }
            k93Var.m6091q();
            int iM7752k = nv4.m7752k(i, 0, m9023h().size() - 1);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = new ct6((byte) 3);
                k93Var.m6083l0(objM6051Q);
            }
            l12 l12VarM3710b = fx5.m3710b(iM7752k, (w73) objM6051Q, k93Var);
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(z3), k93Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q2);
            }
            zo1 zo1Var = (zo1) objM6051Q2;
            Boolean boolValueOf = Boolean.valueOf(z);
            ob5 ob5Var4 = ob5Var3;
            int i5 = i3 & 3670016;
            boolean zM6070f = ((i3 & 57344) == 16384) | k93Var.m6070f(l12VarM3710b) | (i5 == 1048576);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == c0769up2) {
                l12Var = l12VarM3710b;
                y73Var2 = y73Var;
                c0769up = c0769up2;
                lb5Var = lb5Var2;
                objM6051Q3 = new w60((Object) y73Var2, z, (Object) l12Var, (nn1) null, (byte) 7);
                k93Var.m6083l0(objM6051Q3);
            } else {
                y73Var2 = y73Var;
                lb5Var = lb5Var2;
                l12Var = l12VarM3710b;
                c0769up = c0769up2;
            }
            ni0.m7560m(l12Var, boolValueOf, y73Var2, (m83) objM6051Q3, k93Var);
            boolean z4 = i5 == 1048576;
            Object objM6051Q4 = k93Var.m6051Q();
            if (z4 || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0534od(y73Var2, (byte) 14);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7542b(y73Var2, (y73) objM6051Q4, k93Var);
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(ob5Var4, 1.0f), f29528a, e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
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
            m9018c(l12Var.m2599k(), 0, k93Var, uz0.f36301a.mo10593a(lb5Var));
            ob5 ob5VarM7531R = ni0.m7531R(j15.m5437E(ob8.m7960d(lb5Var, 1.0f)), 0.0f, 16.0f, 1);
            bh1 bh1VarM2831y = e72.m2831y(881086005, new ox6(l12Var, w73Var2, w73Var, ef5VarM4851u, z, rx6Var, bh1Var3, z2, w73Var3, zo1Var), k93Var);
            k93Var2 = k93Var;
            C0863x8.m11953b(ob5VarM7531R, null, bh1VarM2831y, k93Var2, 3072, 6);
            k93Var2.m6090p(true);
            ob5Var2 = ob5Var4;
            bh1Var2 = bh1Var3;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
            bh1Var2 = bh1Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0051ba(rx6Var, w73Var, w73Var2, ob5Var2, z, i, y73Var, w73Var3, z2, z3, bh1Var2, i2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9020e(int i, k93 k93Var, boolean z) {
        long jM8959o;
        int i2;
        k93Var.m6067d0(-1401838784);
        if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
            long j = bc1.f2451e;
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            if (z) {
                jM8959o = qu4.m8959o(18);
                i2 = 22;
            } else {
                jM8959o = qu4.m8959o(25);
                i2 = 29;
            }
            long jM8959o2 = qu4.m8959o(i2);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 13);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b("Lane\nPremium", e38.m2744b(lb5.f19503i, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1996C, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 390, 0, 259944);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fm0(z, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final C0699st m9021f(int i) {
        return i == 1 ? new C0699st(0, (String) m9022g().get(i), zl5.m13004D(new C0662rt(7, 11, new ff8(bc1.f2451e, 0L, p13.f26603o, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530)))) : new C0699st((String) m9022g().get(i));
    }

    /* JADX INFO: renamed from: g */
    public static final List m9022g() {
        return zl5.m13005E(jd4.m5641b(mc4.f21364Ka, new Object[0]), jd4.m5641b(mc4.f21496T7, new Object[0]), jd4.m5641b(mc4.f21240C6, new Object[0]), jd4.m5641b(mc4.f21739jb, new Object[0]), jd4.m5641b(mc4.f21583Z4, new Object[0]), jd4.m5641b(mc4.f21902u, new Object[0]));
    }

    /* JADX INFO: renamed from: h */
    public static final List m9023h() {
        return zl5.m13005E(jd4.m5641b(mc4.f21493T4, new Object[0]), jd4.m5641b(mc4.f21380Lb, new Object[0]), jd4.m5641b(mc4.f21868rd, new Object[0]), jd4.m5641b(mc4.f21852qd, new Object[0]), jd4.m5641b(mc4.f21750k7, new Object[0]), jd4.m5641b(mc4.f21836pd, new Object[0]));
    }
}
