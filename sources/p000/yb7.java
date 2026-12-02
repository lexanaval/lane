package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yb7 {

    /* JADX INFO: renamed from: a */
    public static final yb7 f41646a = new yb7();

    /* JADX INFO: renamed from: b */
    public static final mt7 f41647b = ot7.f26218a;

    /* JADX INFO: renamed from: c */
    public static final float f41648c = 80.0f;

    /* JADX INFO: renamed from: d */
    public static final float f41649d = 80.0f;

    /* JADX INFO: renamed from: e */
    public static final float f41650e = 3.0f;

    /* JADX INFO: renamed from: a */
    public final void m12597a(final hc7 hc7Var, final boolean z, final ob5 ob5Var, final long j, long j2, float f, k93 k93Var, final int i) {
        long j3;
        final float f2;
        int i2;
        float f3;
        k93Var.m6067d0(-1076870256);
        int i3 = i | (k93Var.m6070f(hc7Var) ? 4 : 2);
        if ((i & 48) == 0) {
            i3 |= k93Var.m6072g(z) ? 32 : 16;
        }
        int i4 = i3 | (k93Var.m6070f(ob5Var) ? 256 : 128) | 65536;
        if (k93Var.m6053T(i4 & 1, (599187 & i4) != 599186)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i2 = i4 & (-458753);
                f3 = f41649d;
            } else {
                k93Var.m6056W();
                i2 = i4 & (-458753);
                f3 = f;
            }
            k93Var.m6091q();
            j3 = j2;
            m12598b(hc7Var, z, ob5Var, f3, null, j, 0.0f, e72.m2831y(298232649, new kj6(z, j3, hc7Var), k93Var), k93Var, (i2 & 14) | 12582912 | (i2 & 112) | (i2 & 896) | 100859904);
            f2 = f3;
        } else {
            j3 = j2;
            k93Var.m6056W();
            f2 = f;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final long j4 = j3;
            hj7VarM6095u.f12920d = new m83() { // from class: sb7
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f32054i.m12597a(hc7Var, z, ob5Var, j, j4, f2, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12598b(final hc7 hc7Var, final boolean z, final ob5 ob5Var, final float f, mt7 mt7Var, final long j, float f2, final bh1 bh1Var, k93 k93Var, final int i) {
        final hc7 hc7Var2;
        int i2;
        yb7 yb7Var;
        final mt7 mt7Var2;
        final float f3;
        int i3;
        mt7 mt7Var3;
        Object obj;
        final mt7 mt7Var4;
        k93Var.m6067d0(-1341144489);
        if ((i & 6) == 0) {
            hc7Var2 = hc7Var;
            i2 = (k93Var.m6070f(hc7Var2) ? 4 : 2) | i;
        } else {
            hc7Var2 = hc7Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6064c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6068e(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            yb7Var = this;
            i2 |= k93Var.m6070f(yb7Var) ? 67108864 : 33554432;
        } else {
            yb7Var = this;
        }
        if (k93Var.m6053T(i2 & 1, (38347923 & i2) != 38347922)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i3 = i2 & (-3727361);
                mt7Var3 = f41647b;
                f3 = f41650e;
            } else {
                k93Var.m6056W();
                i3 = i2 & (-3727361);
                mt7Var3 = mt7Var;
                f3 = f2;
            }
            int i4 = i3;
            k93Var.m6091q();
            int i5 = ac7.f527a;
            ob5 ob5VarM7970n = ob8.m7970n(ob5Var, 40.0f);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new oa7((byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM6766s = ld0.m6766s(ob5VarM7970n, (y73) objM6051Q);
            boolean zM6064c = ((i4 & 14) == 4) | ((i4 & 112) == 32) | ((((i4 & 7168) ^ 3072) > 2048 && k93Var.m6064c(f)) || (i4 & 3072) == 2048) | k93Var.m6064c(f3) | k93Var.m6070f(mt7Var3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6064c || objM6051Q2 == c0769up) {
                mt7Var4 = mt7Var3;
                obj = new n83() { // from class: tb7
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                        final l36 l36VarMo30s = ((o15) obj3).mo30s(((nl1) obj4).f24018a);
                        int i6 = l36VarMo30s.f19043i;
                        int i7 = l36VarMo30s.f19044j;
                        final hc7 hc7Var3 = hc7Var2;
                        final boolean z2 = z;
                        final float f4 = f;
                        final float f5 = f3;
                        final mt7 mt7Var5 = mt7Var4;
                        return ((u15) obj2).mo7507T(i6, i7, xn2.f40641i, new y73() { // from class: wb7
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj5) {
                                final hc7 hc7Var4 = hc7Var3;
                                final boolean z3 = z2;
                                final float f6 = f4;
                                final float f7 = f5;
                                final mt7 mt7Var6 = mt7Var5;
                                k36.m6001n((k36) obj5, l36VarMo30s, 0, 0, new y73() { // from class: xb7
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj6) {
                                        ar7 ar7Var = (ar7) obj6;
                                        hc7 hc7Var5 = hc7Var4;
                                        boolean z4 = ((Number) hc7Var5.f12539a.m8478e()).floatValue() > 0.0f || z3;
                                        ar7Var.m560D((((Number) hc7Var5.f12539a.m8478e()).floatValue() * ar7Var.mo849H0(f6)) - Float.intBitsToFloat((int) (ar7Var.f1570z & 4294967295L)));
                                        ar7Var.m574s(z4 ? ar7Var.f1547B.mo184b() * f7 : 0.0f);
                                        ar7Var.m575u(mt7Var6);
                                        ar7Var.m565f(true);
                                        return dc9.f5870a;
                                    }
                                }, 4);
                                return dc9.f5870a;
                            }
                        });
                    }
                };
                k93Var.m6083l0(obj);
            } else {
                obj = objM6051Q2;
                mt7Var4 = mt7Var3;
            }
            ob5 ob5VarM11969p = C0863x8.m11969p(l14.m6477y(ob5VarM6766s, (n83) obj), j, mt7Var4);
            int i6 = ((i4 >> 12) & 7168) | 48;
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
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
            bh1Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i6 >> 6) & 112) | 6));
            k93Var.m6090p(true);
            mt7Var2 = mt7Var4;
        } else {
            k93Var.m6056W();
            mt7Var2 = mt7Var;
            f3 = f2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final yb7 yb7Var2 = yb7Var;
            hj7VarM6095u.f12920d = new m83() { // from class: ub7
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    this.f35389i.m12598b(hc7Var, z, ob5Var, f, mt7Var2, j, f3, bh1Var, (k93) obj2, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}
