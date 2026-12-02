package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i47 {

    /* JADX INFO: renamed from: a */
    public static final long f13745a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f13746b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: c */
    public static final long f13747c = jo7.m5801h(4294934407L);

    /* JADX INFO: renamed from: d */
    public static final long f13748d = jo7.m5801h(4280163870L);

    /* JADX INFO: renamed from: e */
    public static final long f13749e = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: f */
    public static final long f13750f = jo7.m5801h(4279769112L);

    /* JADX INFO: renamed from: g */
    public static final long f13751g;

    /* JADX INFO: renamed from: h */
    public static final long f13752h;

    /* JADX INFO: renamed from: i */
    public static final List f13753i;

    /* JADX INFO: renamed from: j */
    public static final ob5 f13754j;

    static {
        long j = bc1.f2451e;
        f13751g = bc1.m1005c(0.06f, j);
        f13752h = bc1.m1005c(0.09f, j);
        f13753i = zl5.m13004D(new pe8(jo7.m5801h(4281742902L), 4546834185511239680L, 0.85f, 0.4f, 0.43f));
        f13754j = ni0.m7530Q(ob8.m7966j(ob8.m7962f(lb5.f19503i, 1.0f), 88.0f, 0.0f, 2), 14.0f, 12.0f);
    }

    /* JADX INFO: renamed from: a */
    public static final void m4869a(z37 z37Var, ArrayList arrayList, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        k93Var.m6067d0(1148496920);
        int i2 = i | (k93Var.m6066d(z37Var.ordinal()) ? 4 : 2) | (k93Var.m6070f(arrayList) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(y73Var) ? 2048 : 1024);
        byte b = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            AbstractC0395km.m6331a(true, w73Var, ob8.m7974r(lb5.f19503i, 152.0f), 1082130432L, null, null, ot7.m8136b(24.0f), f13749e, 0.0f, b04.m764b(0.5f, f13751g), e72.m2831y(1809956157, new e47(z37Var, arrayList, y73Var, b), k93Var), k93Var, ((i2 >> 3) & 112) | 918556038);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f47((Object) z37Var, (Object) arrayList, (Object) w73Var, (Object) y73Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4870b(final String str, final String str2, final z37 z37Var, final ArrayList arrayList, final boolean z, final boolean z2, final boolean z3, final w73 w73Var, final w73 w73Var2, final y73 y73Var, k93 k93Var, final int i) {
        boolean z4;
        byte b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1073572969);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6066d(z37Var.ordinal()) ? 256 : 128) | (k93Var2.m6070f(arrayList) ? 2048 : 1024) | (k93Var2.m6072g(z) ? 16384 : 8192) | (k93Var2.m6072g(z2) ? 131072 : 65536) | (k93Var2.m6072g(z3) ? 1048576 : 524288) | (k93Var2.m6074h(w73Var) ? 8388608 : 4194304) | (k93Var2.m6074h(w73Var2) ? 67108864 : 33554432) | (k93Var2.m6074h(y73Var) ? 536870912 : 268435456);
        if (k93Var2.m6053T(i2 & 1, (i2 & 306783379) != 306783378)) {
            C0964zz c0964zz = new C0964zz(12.0f, true, new fr2((byte) 3));
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(c0964zz, lx0Var, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, f13754j);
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
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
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
            long j = bc1.f2451e;
            int i3 = i2 & 14;
            pw8.m8565b(str, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, i3 | 24960, 48, 259946);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long j2 = f13746b;
            pw8.m8565b(str2, null, j2, qu4.m8958n(10.5d), null, null, q03VarM1997D, 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, ((i2 >> 3) & 14) | 24960, 48, 259946);
            k93Var.m6090p(true);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            String strM4876h = m4876h(z37Var);
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(lb5Var, 48.0f, 0.0f, 2), 0.0f, z, jd4.m5641b(mc4.f21249D0, new Object[0]), new tr7(0), w73Var, 1);
            boolean zM6070f = (i3 == 4) | ((i2 & 458752) == 131072) | k93Var.m6070f(strM4876h);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                z4 = z2;
                objM6051Q = new C0753u9((Object) str, z4, (Object) strM4876h, (byte) 12);
                k93Var.m6083l0(objM6051Q);
            } else {
                z4 = z2;
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM2744b);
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
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7975s(lb5Var, 76.0f, 0.0f, 2), 36.0f, 0.0f, 2);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM7530Q = ni0.m7530Q(kg3.m6292o(C0863x8.m11969p(ob5VarM7966j, f13748d, mt7Var), 0.5f, f13751g, mt7Var), 10.0f, 7.0f);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                b = 14;
                objM6051Q2 = new yy6(b);
                k93Var.m6083l0(objM6051Q2);
            } else {
                b = 14;
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarM7530Q, (y73) objM6051Q2);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29645f, lx0Var, k93Var, 54);
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM2743a);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P5);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            pw8.m8565b(strM4876h, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), (z || z4) ? j : j2, qu4.m8959o(b), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 1, 0, null, null, k93Var, 24576, 24624, 243560);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 8.0f));
            lq3.m6935a(ld0.m6737E(), null, ob8.m7970n(lb5Var, 14.0f), (z || z2) ? j : j2, k93Var, 432, 0);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            if (z3) {
                k93Var2.m6065c0(762365464);
                int i4 = i2 >> 18;
                m4869a(z37Var, arrayList, w73Var2, y73Var, k93Var2, ((i2 >> 6) & 126) | (i4 & 896) | (i4 & 7168));
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(762454837);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, str2, z37Var, arrayList, z, z2, z3, w73Var, w73Var2, y73Var, i) { // from class: d47

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f5508i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f5509j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ z37 f5510k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ArrayList f5511l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f5512m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f5513n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ boolean f5514o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ w73 f5515p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ w73 f5516q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ y73 f5517r;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    i47.m4870b(this.f5508i, this.f5509j, this.f5510k, this.f5511l, this.f5512m, this.f5513n, this.f5514o, this.f5515p, this.f5516q, this.f5517r, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4871c(String str, w73 w73Var, k93 k93Var, int i) {
        byte b;
        String strM2880a;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-60451939);
        byte b2 = 16;
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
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
            if (str == null) {
                k93Var2.m6065c0(-1242606245);
                strM2880a = ec4.m2880a((dl8) tj8.f34131e.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1242606524);
                k93Var2.m6090p(false);
                strM2880a = str;
            }
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(12);
            long jM8959o2 = qu4.m8959o(18);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6(b2);
                k93Var2.m6083l0(objM6051Q);
            }
            b = 1;
            pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q), f13746b, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
            k93Var2 = k93Var;
            o99.m7873s(w73Var, null, false, null, null, null, e65.f7201n, k93Var2, ((i2 >> 3) & 14) | 805306368, 510);
            k93Var2.m6090p(true);
        } else {
            b = 1;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new sb1(str, w73Var, i, b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4872d(ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1607381420);
        if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
            xo4.m12268c(k93Var, C0863x8.m11969p(ob5Var, f13752h, ot7.m8136b(5.0f)));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4873e(int i, k93 k93Var) {
        k93 k93Var2;
        k93Var.m6067d0(199325713);
        if (k93Var.m6053T(i & 1, i != 0)) {
            int iCompareTo = ((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8027m);
            ob5 ob5VarM6216A = lb5.f19503i;
            if (iCompareTo >= 0) {
                k93Var.m6065c0(-1827255828);
                ob5VarM6216A = kf2.m6216A(ob5VarM6216A, lq4.m6961v(null, k93Var, 2), k93Var, 70, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1827182823);
                k93Var.m6090p(false);
            }
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6((byte) 13);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            m4875g(e38.m2743a(ob5VarM6216A, (y73) objM6051Q), true, e65.f7200m, k93Var2, 432, 0);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ff6(i, (byte) 15);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m4874f(final l47 l47Var, final w73 w73Var, final w73 w73Var2, final m83 m83Var, final float f, ob5 ob5Var, jy7 jy7Var, k93 k93Var, final int i) {
        int i2;
        float f2;
        final ob5 ob5Var2;
        final jy7 jy7Var2;
        int i3;
        jy7 jy7VarM6740H;
        ob5 ob5Var3;
        l47Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        m83Var.getClass();
        k93Var.m6067d0(217012320);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(l47Var) : k93Var.m6074h(l47Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f2 = f;
            i2 |= k93Var.m6064c(f2) ? 16384 : 8192;
        } else {
            f2 = f;
        }
        int i4 = 196608 | i2;
        if ((1572864 & i) == 0) {
            i4 = 720896 | i2;
        }
        if (k93Var.m6053T(i4 & 1, (599187 & i4) != 599186)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i3 = i4 & (-3670017);
                jy7VarM6740H = ld0.m6740H(k93Var);
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                i3 = i4 & (-3670017);
                ob5Var3 = ob5Var;
                jy7VarM6740H = jy7Var;
            }
            int i5 = i3;
            k93Var.m6091q();
            af9 af9Var = l47Var.f19124b;
            boolean zM6072g = k93Var.m6072g(l47Var.f19123a) | k93Var.m6070f(af9Var != null ? Boolean.valueOf(af9Var.m288a()) : null);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6072g || objM6051Q == ti1.f33974a) {
                objM6051Q = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            String strM2880a = ec4.m2880a((dl8) kk8.f18213t0.getValue(), new Object[0], k93Var);
            bh1 bh1VarM2831y = e72.m2831y(1375447277, new C0747u3(af9Var, l47Var, w73Var2, ef5Var, m83Var), k93Var);
            int i6 = (i5 & 112) | 100859904;
            int i7 = i5 >> 6;
            int i8 = i6 | (i7 & 896) | (i7 & 7168);
            jy7 jy7Var3 = jy7VarM6740H;
            ob5 ob5Var4 = ob5Var3;
            u68.m10642a(strM2880a, w73Var, f2, ob5Var4, jy7Var3, "privacy_compact_title", f13753i, null, bh1VarM2831y, k93Var, i8, 128);
            ob5Var2 = ob5Var4;
            jy7Var2 = jy7Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: g47
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i47.m4874f(l47Var, w73Var, w73Var2, m83Var, f, ob5Var2, jy7Var2, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0175  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x0222  */
    /* JADX WARN: Code duplicated, block: B:54:0x0244  */
    /* JADX WARN: Code duplicated, block: B:58:0x02df  */
    /* JADX WARN: Code duplicated, block: B:60:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:64:0x0307 A[LOOP:1: B:62:0x0301->B:64:0x0307, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x033a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0349  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX INFO: renamed from: g */
    public static final void m4875g(ob5 ob5Var, boolean z, bh1 bh1Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        ob5 ob5Var3;
        boolean z5;
        k93 k93Var2;
        hj7 hj7VarM6095u;
        lb5 lb5Var;
        ob5 ob5Var4;
        boolean z6;
        boolean z7;
        ob5 ob5Var5;
        w73 w73Var;
        qh1 qh1Var;
        k93 k93Var3;
        String str;
        List list;
        C0890xz c0890xz;
        qh1 qh1Var2;
        Object objM6051Q;
        qh1 qh1Var3;
        qh1 qh1Var4;
        C0890xz c0890xz2;
        List list2;
        w73 w73Var2;
        qh1 qh1Var5;
        lb5 lb5Var2;
        kx0 kx0Var;
        qh1 qh1Var6;
        ?? r1;
        k93 k93Var4;
        w73 w73Var3;
        Iterator itM8190r;
        k93 k93Var5 = k93Var;
        qh1 qh1Var7 = fv7.f10073D;
        qh1 qh1Var8 = fv7.f10076G;
        qh1 qh1Var9 = fv7.f10074E;
        qh1 qh1Var10 = fv7.f10075F;
        kx0 kx0Var2 = fv7.f10117v;
        k93Var5.m6067d0(781967018);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            ob5Var2 = ob5Var;
        } else {
            ob5Var2 = ob5Var;
            i3 = i | (k93Var5.m6070f(ob5Var2) ? 4 : 2);
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= k93Var5.m6072g(z2) ? 32 : 16;
            }
            z3 = 0;
            if ((i3 & 147) != 146) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var5.m6053T(i3 & 1, z4)) {
                lb5Var = lb5.f19503i;
                if (i4 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i5 != 0) {
                    z6 = false;
                } else {
                    z6 = z2;
                }
                ob5 ob5VarM7962f = ob8.m7962f(ob5Var4, 1.0f);
                xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(26.0f, true, new fr2((byte) 3)), kx0Var2, k93Var5, 6);
                int iHashCode = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l = k93Var5.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM7962f);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                z7 = k93Var5.f17469S;
                ob5Var5 = ob5Var4;
                w73Var = te4.f33812a0;
                if (z7) {
                    k93Var5.m6080k(w73Var);
                } else {
                    k93Var5.m6089o0();
                }
                tt4.m10372G(qh1Var10, k93Var5, xc1VarM11457a);
                tt4.m10372G(qh1Var9, k93Var5, n16VarM6082l);
                ml1.m7232t(iHashCode, k93Var5, qh1Var8, k93Var5);
                tt4.m10372G(qh1Var7, k93Var5, ob5VarM11941P);
                k93Var5.m6065c0(-573054235);
                qh1Var = qh1Var7;
                k93Var3 = k93Var5;
                for (ox5 ox5Var : zl5.m13005E(new ox5(jd4.m5641b(mc4.f21870s, new Object[0]), zl5.m13005E(new a47(b47.f2066i, jd4.m5641b(mc4.f21677f9, new Object[0]), jd4.m5641b(mc4.f21382Ld, new Object[0])), new a47(b47.f2067j, jd4.m5641b(mc4.f21352Jd, new Object[0]), jd4.m5641b(mc4.f21367Kd, new Object[0])))), new ox5(jd4.m5641b(mc4.f21453Q9, new Object[0]), zl5.m13004D(new a47(b47.f2068k, jd4.m5641b(mc4.f21633ca, new Object[0]), jd4.m5641b(mc4.f21427Od, new Object[0])))), new ox5(jd4.m5641b(mc4.f21554X5, new Object[0]), zl5.m13005E(new a47(b47.f2069l, jd4.m5641b(mc4.f21942w9, new Object[0]), jd4.m5641b(mc4.f21397Md, new Object[0])), new a47(b47.f2070m, jd4.m5641b(mc4.f21926v8, new Object[0]), jd4.m5641b(mc4.f21412Nd, new Object[0])))))) {
                    str = (String) ox5Var.f26456i;
                    list = (List) ox5Var.f26457j;
                    c0890xz = r00.f29642c;
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var2, k93Var3, z3);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(w73Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var10, k93Var3, xc1VarM11457a2);
                    tt4.m10372G(qh1Var9, k93Var3, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var3, qh1Var8, k93Var3);
                    qh1Var2 = qh1Var;
                    tt4.m10372G(qh1Var2, k93Var3, ob5VarM11941P2);
                    if (z6) {
                        k93Var3.m6065c0(200564905);
                        ob5 ob5VarM7964h = ob8.m7964h(lb5Var, 20.0f);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, z3);
                        int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l3 = k93Var3.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM7964h);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(w73Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var10, k93Var3, s15VarM9036c);
                        tt4.m10372G(qh1Var9, k93Var3, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var3, qh1Var8, k93Var3);
                        tt4.m10372G(qh1Var2, k93Var3, ob5VarM11941P3);
                        m4872d(ob8.m7964h(ob8.m7974r(lb5Var, 110.0f), 12.0f), k93Var3, 6);
                        k93Var3.m6090p(true);
                        k93Var3.m6090p(z3);
                        list2 = list;
                        qh1Var3 = qh1Var8;
                        qh1Var5 = qh1Var9;
                        qh1Var6 = qh1Var10;
                        kx0Var = kx0Var2;
                        w73Var2 = w73Var;
                        lb5Var2 = lb5Var;
                        c0890xz2 = c0890xz;
                        qh1Var4 = qh1Var2;
                        r1 = z3;
                        k93Var4 = k93Var3;
                    } else {
                        k93Var3.m6065c0(200808224);
                        qh1 qh1Var11 = qh1Var8;
                        qh1 qh1Var12 = qh1Var9;
                        long j = bc1.f2451e;
                        q03 q03VarM1997D = cp4.m1997D(k93Var3);
                        long jM8959o = qu4.m8959o(14);
                        long jM8959o2 = qu4.m8959o(20);
                        objM6051Q = k93Var3.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new yy6((byte) 17);
                            k93Var3.m6083l0(objM6051Q);
                        }
                        qh1Var3 = qh1Var11;
                        qh1Var4 = qh1Var2;
                        c0890xz2 = c0890xz;
                        list2 = list;
                        w73Var2 = w73Var;
                        qh1Var5 = qh1Var12;
                        lb5Var2 = lb5Var;
                        kx0Var = kx0Var2;
                        qh1Var6 = qh1Var10;
                        pw8.m8565b(str, e38.m2744b(lb5Var, z3, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                        k93 k93Var6 = k93Var;
                        r1 = 0;
                        k93Var6.m6090p(false);
                        k93Var4 = k93Var6;
                    }
                    lb5 lb5Var3 = lb5Var2;
                    ob5 ob5VarM11969p = C0863x8.m11969p(ov6.m8180h(lb5Var3, 24.0f, k93Var4, lb5Var3, 1.0f), f13745a, ot7.m8136b(24.0f));
                    kx0Var2 = kx0Var;
                    xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz2, kx0Var2, k93Var4, r1);
                    int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l4 = k93Var4.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, ob5VarM11969p);
                    k93Var4.m6071f0();
                    w73Var3 = w73Var2;
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(w73Var3);
                    } else {
                        k93Var4.m6089o0();
                    }
                    qh1 qh1Var13 = qh1Var6;
                    tt4.m10372G(qh1Var13, k93Var4, xc1VarM11457a3);
                    qh1 qh1Var14 = qh1Var5;
                    tt4.m10372G(qh1Var14, k93Var4, n16VarM6082l4);
                    qh1 qh1Var15 = qh1Var3;
                    ml1.m7232t(iHashCode4, k93Var4, qh1Var15, k93Var4);
                    qh1 qh1Var16 = qh1Var4;
                    itM8190r = ov6.m8190r(k93Var4, ob5VarM11941P4, qh1Var16, -1254063353, list2);
                    while (itM8190r.hasNext()) {
                        bh1Var.mo25g((a47) itM8190r.next(), k93Var4, 48);
                    }
                    ov6.m8196x(k93Var4, r1, true, true);
                    z3 = r1;
                    lb5Var = lb5Var3;
                    qh1Var10 = qh1Var13;
                    qh1Var = qh1Var16;
                    w73Var = w73Var3;
                    qh1Var8 = qh1Var15;
                    qh1Var9 = qh1Var14;
                    ob5Var5 = ob5Var5;
                    k93Var3 = k93Var4;
                }
                k93Var3.m6090p(z3);
                k93Var3.m6090p(true);
                z5 = z6;
                ob5Var3 = ob5Var5;
                k93Var2 = k93Var3;
            } else {
                k93Var5.m6056W();
                ob5Var3 = ob5Var2;
                z5 = z2;
                k93Var2 = k93Var5;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new h47(ob5Var3, z5, bh1Var, i, i2, (byte) 0);
            }
        }
        i3 |= 48;
        z2 = z;
        z3 = 0;
        if ((i3 & 147) != 146) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (k93Var5.m6053T(i3 & 1, z4)) {
            lb5Var = lb5.f19503i;
            if (i4 != 0) {
                ob5Var4 = lb5Var;
            } else {
                ob5Var4 = ob5Var2;
            }
            if (i5 != 0) {
                z6 = false;
            } else {
                z6 = z2;
            }
            ob5 ob5VarM7962f2 = ob8.m7962f(ob5Var4, 1.0f);
            xc1 xc1VarM11457a4 = wc1.m11457a(new C0964zz(26.0f, true, new fr2((byte) 3)), kx0Var2, k93Var5, 6);
            int iHashCode5 = Long.hashCode(k93Var5.f17470T);
            n16 n16VarM6082l5 = k93Var5.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var5, ob5VarM7962f2);
            ni1.f23866d.getClass();
            k93Var5.m6071f0();
            z7 = k93Var5.f17469S;
            ob5Var5 = ob5Var4;
            w73Var = te4.f33812a0;
            if (z7) {
                k93Var5.m6080k(w73Var);
            } else {
                k93Var5.m6089o0();
            }
            tt4.m10372G(qh1Var10, k93Var5, xc1VarM11457a4);
            tt4.m10372G(qh1Var9, k93Var5, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var5, qh1Var8, k93Var5);
            tt4.m10372G(qh1Var7, k93Var5, ob5VarM11941P5);
            k93Var5.m6065c0(-573054235);
            qh1Var = qh1Var7;
            k93Var3 = k93Var5;
            while (r26.hasNext()) {
                str = (String) ox5Var.f26456i;
                list = (List) ox5Var.f26457j;
                c0890xz = r00.f29642c;
                xc1 xc1VarM11457a5 = wc1.m11457a(c0890xz, kx0Var2, k93Var3, z3);
                int iHashCode6 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l6 = k93Var3.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, lb5Var);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(w73Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var10, k93Var3, xc1VarM11457a5);
                tt4.m10372G(qh1Var9, k93Var3, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var3, qh1Var8, k93Var3);
                qh1Var2 = qh1Var;
                tt4.m10372G(qh1Var2, k93Var3, ob5VarM11941P6);
                if (z6) {
                    k93Var3.m6065c0(200564905);
                    ob5 ob5VarM7964h2 = ob8.m7964h(lb5Var, 20.0f);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10108m, z3);
                    int iHashCode7 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l7 = k93Var3.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var3, ob5VarM7964h2);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(w73Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var10, k93Var3, s15VarM9036c2);
                    tt4.m10372G(qh1Var9, k93Var3, n16VarM6082l7);
                    ml1.m7232t(iHashCode7, k93Var3, qh1Var8, k93Var3);
                    tt4.m10372G(qh1Var2, k93Var3, ob5VarM11941P7);
                    m4872d(ob8.m7964h(ob8.m7974r(lb5Var, 110.0f), 12.0f), k93Var3, 6);
                    k93Var3.m6090p(true);
                    k93Var3.m6090p(z3);
                    list2 = list;
                    qh1Var3 = qh1Var8;
                    qh1Var5 = qh1Var9;
                    qh1Var6 = qh1Var10;
                    kx0Var = kx0Var2;
                    w73Var2 = w73Var;
                    lb5Var2 = lb5Var;
                    c0890xz2 = c0890xz;
                    qh1Var4 = qh1Var2;
                    r1 = z3;
                    k93Var4 = k93Var3;
                } else {
                    k93Var3.m6065c0(200808224);
                    qh1 qh1Var17 = qh1Var8;
                    qh1 qh1Var18 = qh1Var9;
                    long j2 = bc1.f2451e;
                    q03 q03VarM1997D2 = cp4.m1997D(k93Var3);
                    long jM8959o3 = qu4.m8959o(14);
                    long jM8959o4 = qu4.m8959o(20);
                    objM6051Q = k93Var3.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new yy6((byte) 17);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    qh1Var3 = qh1Var17;
                    qh1Var4 = qh1Var2;
                    c0890xz2 = c0890xz;
                    list2 = list;
                    w73Var2 = w73Var;
                    qh1Var5 = qh1Var18;
                    lb5Var2 = lb5Var;
                    kx0Var = kx0Var2;
                    qh1Var6 = qh1Var10;
                    pw8.m8565b(str, e38.m2744b(lb5Var, z3, (y73) objM6051Q), j2, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                    k93 k93Var7 = k93Var;
                    r1 = 0;
                    k93Var7.m6090p(false);
                    k93Var4 = k93Var7;
                }
                lb5 lb5Var4 = lb5Var2;
                ob5 ob5VarM11969p2 = C0863x8.m11969p(ov6.m8180h(lb5Var4, 24.0f, k93Var4, lb5Var4, 1.0f), f13745a, ot7.m8136b(24.0f));
                kx0Var2 = kx0Var;
                xc1 xc1VarM11457a6 = wc1.m11457a(c0890xz2, kx0Var2, k93Var4, r1);
                int iHashCode8 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l8 = k93Var4.m6082l();
                ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var4, ob5VarM11969p2);
                k93Var4.m6071f0();
                w73Var3 = w73Var2;
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(w73Var3);
                } else {
                    k93Var4.m6089o0();
                }
                qh1 qh1Var19 = qh1Var6;
                tt4.m10372G(qh1Var19, k93Var4, xc1VarM11457a6);
                qh1 qh1Var110 = qh1Var5;
                tt4.m10372G(qh1Var110, k93Var4, n16VarM6082l8);
                qh1 qh1Var111 = qh1Var3;
                ml1.m7232t(iHashCode8, k93Var4, qh1Var111, k93Var4);
                qh1 qh1Var112 = qh1Var4;
                itM8190r = ov6.m8190r(k93Var4, ob5VarM11941P8, qh1Var112, -1254063353, list2);
                while (itM8190r.hasNext()) {
                    bh1Var.mo25g((a47) itM8190r.next(), k93Var4, 48);
                }
                ov6.m8196x(k93Var4, r1, true, true);
                z3 = r1;
                lb5Var = lb5Var4;
                qh1Var10 = qh1Var19;
                qh1Var = qh1Var112;
                w73Var = w73Var3;
                qh1Var8 = qh1Var111;
                qh1Var9 = qh1Var110;
                ob5Var5 = ob5Var5;
                k93Var3 = k93Var4;
            }
            k93Var3.m6090p(z3);
            k93Var3.m6090p(true);
            z5 = z6;
            ob5Var3 = ob5Var5;
            k93Var2 = k93Var3;
        } else {
            k93Var5.m6056W();
            ob5Var3 = ob5Var2;
            z5 = z2;
            k93Var2 = k93Var5;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new h47(ob5Var3, z5, bh1Var, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final String m4876h(z37 z37Var) {
        int iOrdinal = z37Var.ordinal();
        if (iOrdinal == 0) {
            return jd4.m5641b(mc4.f21338J, new Object[0]);
        }
        if (iOrdinal == 1) {
            return jd4.m5641b(mc4.f21644d6, new Object[0]);
        }
        if (iOrdinal == 2) {
            return jd4.m5641b(mc4.f21407N8, new Object[0]);
        }
        fr2.m3615n();
        return null;
    }
}
