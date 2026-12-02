package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cy6 {

    /* JADX INFO: renamed from: a */
    public static final oo4 f5275a;

    static {
        ox5 ox5Var = new ox5(Float.valueOf(0.0f), new bc1(bc1.f2454h));
        Float fValueOf = Float.valueOf(0.48f);
        long j = bc1.f2448b;
        f5275a = C0958zt.m13108E(new ox5[]{ox5Var, new ox5(fValueOf, new bc1(bc1.m1005c(0.05f, j))), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.79f, j)))}, 0.0f, 14);
    }

    /* JADX INFO: renamed from: a */
    public static final void m2164a(String str, String str2, ob5 ob5Var, float f, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1505993710);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128) | (k93Var2.m6064c(f) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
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
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            float f2 = 2.0f * f;
            lb5 lb5Var = lb5.f19503i;
            int i3 = (i2 & 14) | 384;
            m2165b(i3, jo7.m5801h(4281826851L), k93Var2, e72.m2814h(ob8.m7970n(jo7.m5784G(lb5Var, 0.0f, f2, 1), 39.0f * f), ot7.f26218a), str);
            float f3 = 55.0f * f;
            float f4 = 18.0f * f;
            pw8.m8565b(str2, ob8.m7974r(jo7.m5783F(lb5Var, f3, f2), 145.0f * f), bc1.f2451e, qu4.m8963s(12.4f * f, 4294967296L), null, null, cp4.m1996C(k93Var), 0L, null, null, qu4.m8963s(f4, 4294967296L), 2, false, 1, 0, null, null, k93Var, ((i2 >> 3) & 14) | 384, 24960, 239464);
            pw8.m8565b(ec4.m2880a((dl8) bk8.f2882p0.getValue(), new Object[0], k93Var), jo7.m5783F(lb5Var, 205.0f * f, 3.0f * f), jo7.m5801h(4287270279L), qu4.m8963s(12.0f * f, 4294967296L), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8963s(f4, 4294967296L), 0, false, 0, 0, null, null, k93Var, 384, 0, 259944);
            k93Var2 = k93Var;
            m2165b(i3, jo7.m5801h(4281826851L), k93Var2, e72.m2814h(ob8.m7971o(jo7.m5783F(lb5Var, f3, 36.0f * f), 157.0f * f, 165.0f * f), ot7.m8136b(f4)), str);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new by6(str, str2, ob5Var, f, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2165b(int i, long j, k93 k93Var, ob5 ob5Var, String str) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(789988455);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5Var, j, e65.f7205r);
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
            if (str == null || nl8.m7654p0(str)) {
                k93Var2.m6065c0(-1720198593);
                pw8.m8565b("GIF", null, bc1.m1005c(0.28f, bc1.f2451e), qu4.m8959o(12), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597830, 0, 261930);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1720372038);
                l14.m6457d(str, null, ob8.m7960d(lb5.f19503i, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, (i2 & 14) | 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new eb7(str, ob5Var, j, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2166c(float f, int i, k93 k93Var, ob5 ob5Var, String str) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(34120854);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var2.m6064c(f) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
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
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            float f2 = 5.0f * f;
            lb5 lb5Var = lb5.f19503i;
            m2165b((i2 & 14) | 384, jo7.m5801h(4283976014L), k93Var2, e72.m2814h(ob8.m7970n(jo7.m5784G(lb5Var, 0.0f, f2, 1), 61.0f * f), ot7.m8136b(14.0f * f)), str);
            ob5 ob5VarM5783F = jo7.m5783F(lb5Var, 77.0f * f, 12.0f * f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM5783F);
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
            pw8.m8565b("good", null, bc1.f2451e, qu4.m8963s(23.0f * f, 4294967296L), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8963s(30.0f * f, 4294967296L), 0, false, 0, 0, null, null, k93Var, 1573254, 0, 259882);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, f2));
            pw8.m8565b(ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var), null, jo7.m5801h(4290098613L), qu4.m8963s(13.0f * f, 4294967296L), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8963s(19.0f * f, 4294967296L), 0, false, 1, 0, null, null, k93Var, 384, 24576, 243562);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf((byte) 4, f, i, ob5Var, (Object) str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m2167d(String str, String str2, ob5 ob5Var, float f, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-636867748);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128) | (k93Var2.m6064c(f) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM2814h = e72.m2814h(ob5Var, ot7.m8136b(28.0f * f));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2814h);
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
            lb5 lb5Var = lb5.f19503i;
            int i3 = i2 & 14;
            m2165b(i3 | 432, jo7.m5801h(4279189868L), k93Var2, ob8.m7960d(lb5Var, 1.0f), str);
            qz0.m9034a(C0863x8.m11968o(ob8.m7960d(lb5Var, 1.0f), f5275a, null, 6), k93Var2, 6);
            float f2 = 18.0f * f;
            m2165b(i3 | 384, jo7.m5801h(4279189868L), k93Var2, e72.m2814h(ob8.m7970n(jo7.m5783F(lb5Var, f2, 16.0f * f), 47.0f * f), ot7.f26218a), str);
            pw8.m8565b(str2, ni0.m7530Q(ob8.m7962f(uz0.f36301a.m10834b(lb5Var, fv7.f10111p), 1.0f), f2, f2), bc1.f2451e, qu4.m8963s(14.4f * f, 4294967296L), null, null, cp4.m1996C(k93Var), 0L, null, null, qu4.m8963s(21.0f * f, 4294967296L), 2, false, 1, 0, null, null, k93Var, ((i2 >> 3) & 14) | 384, 24960, 239464);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new by6(str, str2, ob5Var, f, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m2168e(dy6 dy6Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        k93 k93Var2;
        dy6Var.getClass();
        k93Var.m6067d0(-1133629503);
        int i2 = (k93Var.m6070f(dy6Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | 3072;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            k93Var.m6065c0(1503747972);
            C0255gt c0255gtM2006M = cp4.m2006M((i2 >> 6) & 14, k93Var, z);
            k93Var.m6090p(false);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 16);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            C0863x8.m11953b(e38.m2743a(ob5Var, (y73) objM6051Q), fv7.f10109n, e72.m2831y(-1381144789, new C0821w3(dy6Var, c0255gtM2006M, (byte) 23), k93Var), k93Var2, 3120, 4);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9((Object) dy6Var, (Object) ob5Var, z, i, (byte) 10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final float m2169f(float f, float f2) {
        return ((float) Math.sin((f + f2) * 2.0f * 3.1415927f)) * (1.0f - cp4.m2005L(f, 0.84f, 0.96f)) * cp4.m2005L(f, 0.05f, 0.15f);
    }
}
