package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mp8 {

    /* JADX INFO: renamed from: a */
    public static final float f22604a;

    /* JADX INFO: renamed from: b */
    public static final float f22605b;

    /* JADX INFO: renamed from: c */
    public static final float f22606c;

    /* JADX INFO: renamed from: d */
    public static final float f22607d;

    /* JADX INFO: renamed from: e */
    public static final float f22608e;

    /* JADX INFO: renamed from: f */
    public static final md8 f22609f;

    static {
        float f = vv6.f37637T;
        f22604a = f;
        f22605b = vv6.f37651d0;
        f22606c = vv6.f37645a0;
        float f2 = vv6.f37641X;
        f22607d = f2;
        f22608e = (f2 - f) / 2.0f;
        f22609f = new md8(0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m7278a(boolean z, ob5 ob5Var, boolean z2, kp8 kp8Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        kp8 kp8Var2;
        kp8 kp8Var3;
        int i2;
        ob5 ob5Var3;
        kp8 kp8Var4;
        k93Var.m6067d0(-263339167);
        int i3 = i | (k93Var.m6072g(z) ? 4 : 2) | 3456 | (k93Var.m6072g(z2) ? 16384 : 8192) | 1638400;
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            lb5 lb5Var = lb5.f19503i;
            if (i4 == 0 || k93Var.m6036B()) {
                nc1 nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                kp8 kp8Var5 = nc1Var.f23592d0;
                long j = nc1Var.f23605p;
                if (kp8Var5 == null) {
                    long jM8381b = pc1.m8381b(nc1Var, vv6.f37636S);
                    long jM8381b2 = pc1.m8381b(nc1Var, vv6.f37639V);
                    long j2 = bc1.f2454h;
                    long jM8381b3 = pc1.m8381b(nc1Var, vv6.f37638U);
                    long jM8381b4 = pc1.m8381b(nc1Var, vv6.f37649c0);
                    long jM8381b5 = pc1.m8381b(nc1Var, vv6.f37655f0);
                    long jM8381b6 = pc1.m8381b(nc1Var, vv6.f37647b0);
                    long jM8381b7 = pc1.m8381b(nc1Var, vv6.f37653e0);
                    long jM5811r = jo7.m5811r(bc1.m1005c(vv6.f37623F, pc1.m8381b(nc1Var, vv6.f37622E)), j);
                    long jM8381b8 = pc1.m8381b(nc1Var, vv6.f37626I);
                    float f = vv6.f37627J;
                    kp8Var3 = new kp8(jM8381b, jM8381b2, j2, jM8381b3, jM8381b4, jM8381b5, jM8381b6, jM8381b7, jM5811r, jo7.m5811r(bc1.m1005c(f, jM8381b8), j), j2, jo7.m5811r(bc1.m1005c(vv6.f37625H, pc1.m8381b(nc1Var, vv6.f37624G)), j), jo7.m5811r(bc1.m1005c(vv6.f37629L, pc1.m8381b(nc1Var, vv6.f37628K)), j), jo7.m5811r(bc1.m1005c(f, pc1.m8381b(nc1Var, vv6.f37632O)), j), jo7.m5811r(bc1.m1005c(f, pc1.m8381b(nc1Var, vv6.f37633P)), j), jo7.m5811r(bc1.m1005c(vv6.f37631N, pc1.m8381b(nc1Var, vv6.f37630M)), j));
                    nc1Var.f23592d0 = kp8Var3;
                } else {
                    kp8Var3 = kp8Var5;
                }
                i2 = i3 & (-458753);
                ob5Var3 = lb5Var;
                kp8Var4 = kp8Var3;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-458753);
                ob5Var3 = ob5Var;
                kp8Var4 = kp8Var;
            }
            k93Var.m6091q();
            k93Var.m6065c0(1768510810);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ee5();
                k93Var.m6083l0(objM6051Q);
            }
            k93Var.m6090p(false);
            m7279b(ob8.m7968l(ob8.m7979w(ob5Var3.mo6714D(lb5Var), 2), f22606c, f22607d), z, z2, kp8Var4, (ee5) objM6051Q, p78.m8320a(vv6.f37634Q, k93Var), k93Var, ((i2 << 3) & 112) | ((i2 >> 6) & 896) | 24576);
            kp8Var2 = kp8Var4;
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            kp8Var2 = kp8Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gm0(z, ob5Var2, z2, (Object) kp8Var2, i, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7279b(final ob5 ob5Var, final boolean z, final boolean z2, final kp8 kp8Var, final ee5 ee5Var, final k78 k78Var, k93 k93Var, final int i) {
        int i2;
        long j;
        long j2;
        long j3;
        k93Var.m6067d0(-670917213);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(kp8Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6070f(ee5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6070f(k78Var) ? 1048576 : 524288;
        }
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            if (z2) {
                j = z ? kp8Var.f18424b : kp8Var.f18428f;
            } else {
                j = z ? kp8Var.f18432j : kp8Var.f18436n;
            }
            if (z2) {
                j2 = z ? kp8Var.f18423a : kp8Var.f18427e;
            } else {
                j2 = z ? kp8Var.f18431i : kp8Var.f18435m;
            }
            k78 k78VarM8320a = p78.m8320a(vv6.f37643Z, k93Var);
            float f = vv6.f37642Y;
            long j4 = j2;
            if (z2) {
                j3 = z ? kp8Var.f18425c : kp8Var.f18429g;
            } else {
                j3 = z ? kp8Var.f18433k : kp8Var.f18437o;
            }
            ob5 ob5VarM11969p = C0863x8.m11969p(kg3.m6292o(ob5Var, f, j3, k78VarM8320a), j, k78VarM8320a);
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
            ob5 ob5VarM11969p2 = C0863x8.m11969p(kx3.m6415a(uz0.f36301a.m10834b(lb5.f19503i, fv7.f10108m).mo6714D(new jy8(ee5Var, z, qu4.m8970z(pc5.f27110j, k93Var))), ee5Var, qr7.m8924a(4, vv6.f37640W / 2.0f)), j4, k78Var);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            k93Var.m6065c0(1236071411);
            k93Var.m6090p(false);
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: lp8
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mp8.m7279b(ob5Var, z, z2, kp8Var, ee5Var, k78Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}
