package p000;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ko9 {

    /* JADX INFO: renamed from: a */
    public static final long f18387a = jo7.m5801h(4279766798L);

    /* JADX INFO: renamed from: b */
    public static final long f18388b = jo7.m5801h(4294962902L);

    /* JADX INFO: renamed from: c */
    public static final long f18389c = jo7.m5801h(4291013275L);

    /* JADX INFO: renamed from: d */
    public static final List f18390d = zl5.m13005E(new pe8(jo7.m5801h(4288958534L), 4539628425434680525L, 1.0f, 0.55f, 0.84f), new pe8(jo7.m5801h(4287059019L), 4525216909630887690L, 0.95f, 0.28f, 0.66f));

    /* JADX INFO: renamed from: e */
    public static final List f18391e = zl5.m13005E(new pe8(jo7.m5801h(4286656306L), 4541790151210004644L, 1.05f, 0.48f, 0.8f), new pe8(jo7.m5801h(4288438864L), 4541790151214953923L, 0.87f, 0.44f, 0.76f));

    /* JADX INFO: renamed from: a */
    public static final void m6365a(boolean z, boolean z2, boolean z3, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(319612787);
        int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6072g(z2) ? 32 : 16) | (k93Var.m6072g(z3) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6070f(ob5Var) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            String strM2880a = ec4.m2880a(z ? (dl8) oj8.f25681u0.getValue() : (dl8) gj8.f11242Q.getValue(), new Object[0], k93Var);
            qp4.m8843b(w73Var, ob8.m7966j(C0863x8.m11969p(e72.m2814h(ob8.m7962f(ob5Var, 1.0f), ot7.m8136b(22.0f)), jo7.m5801h(4294173907L), e65.f7205r), 56.0f, 0.0f, 2), z3, strM2880a, null, e72.m2831y(-1614523511, new cv3(z2, strM2880a, (byte) 1), k93Var), k93Var, ((i2 >> 9) & 14) | 196608 | (i2 & 896), 16);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zl6(z, z2, z3, w73Var, ob5Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6366b(final float f, final float f2, final ob5 ob5Var, final ob5 ob5Var2, final ob5 ob5Var3, k93 k93Var, final int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1296953191);
        int i2 = i | (k93Var2.m6064c(f) ? 4 : 2) | (k93Var2.m6064c(f2) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128) | (k93Var2.m6070f(ob5Var2) ? 2048 : 1024) | (k93Var2.m6070f(ob5Var3) ? 16384 : 8192);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7966j(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14), f, 0.0f, 2), 0.0f, 10.0f, 1);
            C0769up c0769up = r00.f29644e;
            kx0 kx0Var = fv7.f10118w;
            xc1 xc1VarM11457a = wc1.m11457a(c0769up, kx0Var, k93Var2, 54);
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
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35456O.getValue(), k93Var2, 0), null, ob8.m7970n(ob5Var, f2), null, null, 0.0f, null, k93Var2, 56, 120);
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7975s(ob5Var2, 0.0f, 390.0f, 1), 12.0f, 12.0f);
            xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(12.0f, true, new fr2((byte) 3)), kx0Var, k93Var2, 54);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            String strM2880a = ec4.m2880a((dl8) gj8.f11241P.getValue(), new Object[0], k93Var2);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ei9((byte) 20);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(lb5Var, false, (y73) objM6051Q);
            p13 p13Var = p13.f26604p;
            long jM8959o = qu4.m8959o(27);
            long jM8959o2 = qu4.m8959o(33);
            ir8 ir8Var = new ir8(3);
            long j = f18388b;
            x93 x93Var = k03.f17102k;
            pw8.m8565b(strM2880a, ob5VarM2744b, j, jM8959o, null, p13Var, x93Var, 0L, null, ir8Var, jM8959o2, 0, false, 0, 0, null, null, k93Var, 1597824, 48, 258856);
            String strM2880a2 = ec4.m2880a((dl8) gj8.f11239N.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            pw8.m8565b(strM2880a2, null, f18389c, qu4.m8959o(16), null, null, q03VarM1997D, 0L, null, new ir8(3), qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
            k93Var.m6090p(true);
            pw8.m8565b(ec4.m2880a((dl8) gj8.f11240O.getValue(), new Object[0], k93Var), ni0.m7531R(ob5Var3, 0.0f, 8.0f, 1), jo7.m5801h(4293640089L), qu4.m8959o(22), new j13(1), null, x93Var, 0L, null, new ir8(3), qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258888);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, f2, ob5Var, ob5Var2, ob5Var3, i) { // from class: ho9

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f13133i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f13134j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ob5 f13135k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ob5 f13136l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ ob5 f13137m;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    ko9.m6366b(this.f13133i, this.f13134j, this.f13135k, this.f13136l, this.f13137m, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6367c(boolean z, boolean z2, k93 k93Var, int i) {
        int iM8695a;
        k93Var.m6067d0(-616091038);
        int i2 = (k93Var.m6072g(z) ? 4 : 2) | i | (k93Var.m6072g(z2) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new jf5(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            jf5 jf5Var = (jf5) objM6051Q;
            jf5Var.m5687H1(Boolean.valueOf(z));
            if (z2) {
                k93Var.m6065c0(-1572661795);
                k93Var.m6090p(false);
                iM8695a = 0;
            } else {
                k93Var.m6065c0(642006773);
                iM8695a = qc4.m8695a((EnumC0218ft) k93Var.m6078j(qc4.f28609c), 120);
                k93Var.m6090p(false);
            }
            hz0.m4749I(jf5Var, null, op2.m8099d(x11.m11780Q(iM8695a, 160, null, 4), 2), op2.m8100e(x11.m11780Q(iM8695a, 0, null, 6), 2), null, kg3.f17846w, k93Var, 196608, 18);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fp6(i, z, z2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m6368d(final long j, final ob5 ob5Var, final ob5 ob5Var2, final ob5 ob5Var3, k93 k93Var, final int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-168269388);
        int i2 = i | (k93Var2.m6068e(j) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16) | (k93Var2.m6070f(ob5Var2) ? 256 : 128) | (k93Var2.m6070f(ob5Var3) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            String strM2442a = dp9.m2442a(j);
            int i3 = j <= 2147483647L ? (int) j : ((int) (j % 100)) + 100;
            k93Var2.m6061a0(1501885852, k93Var2.m6078j(ec4.f7506a));
            String strM6123L = ka5.m6123L((zs6) dt6.f6680d.getValue(), i3, k93Var2);
            k93Var2.m6090p(false);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14), 0.0f, 14.0f, 1);
            kx0 kx0Var = fv7.f10118w;
            C0890xz c0890xz = r00.f29642c;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 48);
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
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35455N.getValue(), k93Var2, 0), null, ob8.m7970n(ob5Var, 102.0f), null, null, 0.0f, null, k93Var2, 56, 120);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 19.0f));
            int i4 = i2 >> 6;
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 48);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5Var2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            p13 p13Var = p13.f26604p;
            long jM8959o = qu4.m8959o(44);
            long jM8959o2 = qu4.m8959o(50);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ei9((byte) 19);
                k93Var2.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2442a, e38.m2744b(lb5Var, false, (y73) objM6051Q), f18388b, jM8959o, null, p13Var, k03.f17102k, 0L, null, new ir8(3), jM8959o2, 0, false, 0, 0, null, null, k93Var2, 1597824, 48, 258856);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 12.0f));
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o3 = qu4.m8959o(16);
            long jM8959o4 = qu4.m8959o(25);
            ir8 ir8Var = new ir8(3);
            long j2 = f18389c;
            pw8.m8565b(strM6123L, null, j2, jM8959o3, null, null, q03VarM1997D, 0L, null, ir8Var, jM8959o4, 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
            ov6.m8170A(k93Var, true, lb5Var, 21.0f, k93Var);
            pw8.m8565b(ec4.m2880a((dl8) gj8.f11238M.getValue(), new Object[0], k93Var), ob5Var3, j2, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var, (i4 & 112) | 24960, 48, 258920);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(j, ob5Var, ob5Var2, ob5Var3, i) { // from class: go9

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ long f11579i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ob5 f11580j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ob5 f11581k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ob5 f11582l;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    ko9.m6368d(this.f11579i, this.f11580j, this.f11581k, this.f11582l, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m6369e(final Long l, final boolean z, final boolean z2, final String str, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, ob5 ob5Var, k93 k93Var, final int i) {
        final ob5 ob5Var2;
        nd3 nd3Var;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var2.m6067d0(311035319);
        int i2 = i | (k93Var2.m6070f(l) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6072g(z2) ? 256 : 128) | (k93Var2.m6070f(str) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192) | (k93Var2.m6074h(w73Var2) ? 131072 : 65536) | (k93Var2.m6074h(w73Var3) ? 1048576 : 524288) | 12582912;
        if (k93Var2.m6053T(i2 & 1, (4793491 & i2) != 4793490)) {
            nd3 nd3Var2 = nd3.f23684i;
            if (l == null) {
                nd3Var = nd3Var2;
            } else {
                nd3Var = z ? nd3.f23686k : nd3.f23685j;
            }
            final boolean zM3357y = f95.m3357y(k93Var2);
            EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var2.m6078j(qc4.f28609c);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                if (zM3357y) {
                    nd3Var2 = nd3Var;
                }
                objM6051Q = new jf5(nd3Var2);
                k93Var2.m6083l0(objM6051Q);
            }
            jf5 jf5Var = (jf5) objM6051Q;
            jf5Var.m5687H1(nd3Var);
            b89 b89VarM6448C = l14.m6448C(jf5Var, "Winter greeting", k93Var2, 48);
            lb5 lb5Var = lb5.f19503i;
            final nd3 nd3Var3 = nd3Var;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), f18387a, e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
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
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            yb4.m12574d(b89VarM6448C, uz0.f36301a.mo10593a(lb5Var), x11.m11780Q(zM3357y ? 0 : qc4.m8695a(enumC0218ft, 580), 0, cf2.f4164a, 2), null, kg3.f17845v, k93Var2, 24576);
            ob5 ob5VarM7530Q = ni0.m7530Q(j15.m5437E(ob8.m7960d(lb5Var, 1.0f)), 20.0f, 10.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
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
            gn0.m4167c(w73Var, null, k93Var2, (i2 >> 12) & 14, 2);
            ob5 ob5VarMo6714D = ob8.m7962f(lb5Var, 1.0f).mo6714D(new if4(1.0f, true));
            boolean zM6072g = k93Var2.m6072g(zM3357y) | k93Var2.m6066d(enumC0218ft.ordinal());
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6072g || objM6051Q2 == c0769up) {
                objM6051Q2 = new zh0(zM3357y, enumC0218ft, (byte) 10);
                k93Var2.m6083l0(objM6051Q2);
            }
            iz1.m5354a(b89VarM6448C, ob5VarMo6714D, (y73) objM6051Q2, null, null, e72.m2831y(1107713974, new o83() { // from class: io9
                @Override // p000.o83
                /* JADX INFO: renamed from: m */
                public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i3;
                    ob5 ob5VarM2743a;
                    String str2;
                    nd3 nd3Var4;
                    boolean z4;
                    ob5 ob5Var3;
                    C0143ds c0143ds = (C0143ds) obj;
                    nd3 nd3Var5 = (nd3) obj2;
                    k93 k93Var3 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    c0143ds.getClass();
                    nd3Var5.getClass();
                    if ((iIntValue & 6) == 0) {
                        i3 = ((iIntValue & 8) == 0 ? k93Var3.m6070f(c0143ds) : k93Var3.m6074h(c0143ds) ? 4 : 2) | iIntValue;
                    } else {
                        i3 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i3 |= k93Var3.m6066d(nd3Var5.ordinal()) ? 32 : 16;
                    }
                    if (k93Var3.m6053T(i3 & 1, (i3 & 147) != 146)) {
                        boolean z5 = nd3Var5 == nd3Var3;
                        String str3 = z5 ? str : null;
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                        if (z5) {
                            k93Var3.m6065c0(-638754498);
                            k93Var3.m6090p(false);
                            ob5VarM2743a = lb5Var2;
                        } else {
                            k93Var3.m6065c0(-638753747);
                            Object objM6051Q3 = k93Var3.m6051Q();
                            if (objM6051Q3 == ti1.f33974a) {
                                objM6051Q3 = new ei9((byte) 21);
                                k93Var3.m6083l0(objM6051Q3);
                            }
                            ob5VarM2743a = e38.m2743a(lb5Var2, (y73) objM6051Q3);
                            k93Var3.m6090p(false);
                        }
                        ob5 ob5VarMo6714D2 = ob5VarM7960d.mo6714D(ob5VarM2743a);
                        xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                        int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l3 = k93Var3.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarMo6714D2);
                        ni1.f23866d.getClass();
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(te4.f33812a0);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var3, xc1VarM11457a2);
                        tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l3);
                        tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode3));
                        tt4.m10369D(k93Var3);
                        tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P3);
                        ob5 ob5VarMo6714D3 = ob8.m7962f(lb5Var2, 1.0f).mo6714D(new if4(1.0f, true));
                        mx0 mx0Var = fv7.f10109n;
                        boolean z6 = zM3357y;
                        C0863x8.m11953b(ob5VarMo6714D3, mx0Var, e72.m2831y(-1669881982, new ny6(nd3Var5, z5, str3, z6, c0143ds, l), k93Var3), k93Var3, 3120, 4);
                        k93 k93Var4 = k93Var3;
                        nd3 nd3Var6 = nd3.f23685j;
                        if (str3 != null) {
                            k93Var4.m6065c0(-933006184);
                            str2 = str3;
                            nd3Var4 = nd3Var6;
                            z4 = false;
                            pw8.m8565b(str2, ni0.m7531R(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 8.0f, 1), ko9.f18388b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var4), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var4, 25008, 0, 260968);
                            k93Var4 = k93Var4;
                            k93Var4.m6090p(false);
                        } else {
                            str2 = str3;
                            nd3Var4 = nd3Var6;
                            z4 = false;
                            k93Var4.m6065c0(-932801770);
                            k93Var4.m6090p(false);
                            if (nd3Var5 != nd3Var4) {
                                k93Var4.m6065c0(-932285930);
                                k93Var4.m6090p(false);
                            }
                            k93Var4.m6090p(true);
                        }
                        k93Var4.m6065c0(-932714536);
                        boolean z7 = str2 != null ? true : z4;
                        boolean z8 = z2;
                        boolean z9 = (!z5 || z8) ? z4 : true;
                        w73 w73Var4 = str2 != null ? w73Var3 : w73Var2;
                        if (nd3Var5 == nd3Var4) {
                            k93Var4.m6065c0(-307171660);
                            ob5 ob5VarM6371g = ko9.m6371g(c0143ds, z6, 180, k93Var4, 4);
                            k93Var4.m6090p(z4);
                            ob5Var3 = ob5VarM6371g;
                        } else {
                            k93Var4.m6065c0(-307170220);
                            k93Var4.m6090p(z4);
                            ob5Var3 = lb5Var2;
                        }
                        ko9.m6365a(z7, z8, z9, w73Var4, ob5Var3, k93Var4, 0);
                        k93Var4.m6090p(z4);
                        k93Var4.m6090p(true);
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 196608, 12);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(l, z, z2, str, w73Var, w73Var2, w73Var3, ob5Var2, i) { // from class: jo9

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Long f16554i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f16555j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f16556k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ String f16557l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f16558m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f16559n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f16560o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ ob5 f16561p;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    ko9.m6369e(this.f16554i, this.f16555j, this.f16556k, this.f16557l, this.f16558m, this.f16559n, this.f16560o, this.f16561p, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6370f(u41 u41Var, C0951zm c0951zm, float f, float f2, float f3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * f2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * f3;
        float f4 = 0.12f * fIntBitsToFloat3;
        float f5 = fIntBitsToFloat2 - fIntBitsToFloat3;
        c0951zm.m13056h(fIntBitsToFloat, f5);
        float f6 = fIntBitsToFloat + f4;
        float f7 = fIntBitsToFloat2 - f4;
        c0951zm.m13053e(f6, f7, f6, f7, fIntBitsToFloat + fIntBitsToFloat3, fIntBitsToFloat2);
        float f8 = fIntBitsToFloat2 + f4;
        c0951zm.m13053e(f6, f8, f6, f8, fIntBitsToFloat, fIntBitsToFloat2 + fIntBitsToFloat3);
        float f9 = fIntBitsToFloat - f4;
        c0951zm.m13053e(f9, f8, f9, f8, fIntBitsToFloat - fIntBitsToFloat3, fIntBitsToFloat2);
        c0951zm.m13053e(f9, f7, f9, f7, fIntBitsToFloat, f5);
        c0951zm.m13052d();
    }

    /* JADX INFO: renamed from: g */
    public static final ob5 m6371g(InterfaceC0883xs interfaceC0883xs, boolean z, int i, k93 k93Var, int i2) {
        tp2 tp2Var;
        k93Var.m6065c0(24750535);
        boolean z2 = (i2 & 4) == 0;
        if (z) {
            k93Var.m6090p(false);
            return lb5.f19503i;
        }
        EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var.m6078j(qc4.f28609c);
        int iM8695a = qc4.m8695a(enumC0218ft, z2 ? 490 : 360);
        int iM8695a2 = qc4.m8695a(enumC0218ft, i);
        int iMo849H0 = ((e42) k93Var.m6078j(oj1.f25525h)).mo849H0(z2 ? 12.0f : 7.0f);
        ot1 ot1Var = cf2.f4164a;
        tp2 tp2VarM8099d = op2.m8099d(new k99(iM8695a, iM8695a2, ot1Var), 2);
        k99 k99Var = new k99(iM8695a, iM8695a2, ot1Var);
        boolean zM6066d = k93Var.m6066d(iMo849H0);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6066d || objM6051Q == ti1.f33974a) {
            objM6051Q = new xz2(iMo849H0, (byte) 13);
            k93Var.m6083l0(objM6051Q);
        }
        tp2 tp2VarM8103h = op2.m8103h(k99Var, (y73) objM6051Q);
        if (z2) {
            tp2Var = new tp2(new a89((zs2) null, (sb8) null, (r71) null, new ex7(0.94f, j79.f15875b, new k99(iM8695a, iM8695a2, ot1Var)), (LinkedHashMap) null, 119));
        } else {
            tp2Var = tp2.f34482b;
        }
        tp2 tp2VarM10355a = tp2VarM8099d.m10355a(tp2VarM8103h).m10355a(tp2Var);
        ks2 ks2Var = ks2.f18529b;
        ob5 ob5VarMo2451b = interfaceC0883xs.mo2451b(tp2VarM10355a);
        k93Var.m6090p(false);
        return ob5VarMo2451b;
    }
}
