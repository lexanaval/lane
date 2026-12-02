package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ji7 {

    /* JADX INFO: renamed from: a */
    public static final nc1 f16280a;

    static {
        int i = bc1.f2456j;
        long j = bc1.f2451e;
        long j2 = bc1.f2448b;
        long jM5801h = jo7.m5801h(4279045389L);
        long jM5801h2 = jo7.m5801h(4279045389L);
        long jM5801h3 = jo7.m5801h(4294941595L);
        we2 we2Var = pc1.f27099a;
        f16280a = new nc1(j, j2, ec1.f7490v, ec1.f7476h, ec1.f7471c, j, ec1.f7479k, ec1.f7494z, ec1.f7480l, ec1.f7465K, ec1.f7484p, ec1.f7466L, ec1.f7485q, jM5801h, ec1.f7473e, jM5801h2, j, ec1.f7464J, ec1.f7483o, j, ec1.f7472d, ec1.f7470b, jM5801h3, ec1.f7474f, ec1.f7469a, ec1.f7475g, ec1.f7488t, ec1.f7489u, ec1.f7493y, ec1.f7457C, ec1.f7463I, ec1.f7458D, ec1.f7459E, ec1.f7460F, ec1.f7461G, ec1.f7462H, ec1.f7491w, ec1.f7492x, ec1.f7477i, ec1.f7478j, ec1.f7455A, ec1.f7456B, ec1.f7481m, ec1.f7482n, ec1.f7467M, ec1.f7468N, ec1.f7486r, ec1.f7487s);
    }

    /* JADX INFO: renamed from: a */
    public static final void m5714a(String str, boolean z, boolean z2, y73 y73Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(694164026);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6072g(z2) ? 256 : 128) | (k93Var2.m6074h(y73Var) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11844M = C0860x5.m11844M(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 48.0f, 0.0f, 2), z, z2, new tr7(1), y73Var);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11844M);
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
            C0860x5.m11849b(z, null, z2, null, k93Var2, ((i2 >> 3) & 14) | 48 | ((i2 << 3) & 7168));
            pw8.m8565b(str, ni0.m7533T(lb5Var, 12.0f, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 48, 0, 262140);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gm0(str, z, z2, y73Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5715b(ni7 ni7Var, oi7 oi7Var, w73 w73Var, float f, k93 k93Var, int i) {
        int i2;
        float f2;
        k93 k93Var2;
        w73 w73Var2;
        oi7 oi7Var2;
        ni7 ni7Var2;
        ni7Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-118367868);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(ni7Var) : k93Var.m6074h(ni7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(oi7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6064c(f) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            f2 = f;
            gi7 gi7Var = new gi7(f2, ni7Var, oi7Var, w73Var, (byte) 0);
            ni7Var2 = ni7Var;
            oi7Var2 = oi7Var;
            w73Var2 = w73Var;
            k93Var2 = k93Var;
            h15.m4356b(f16280a, null, null, e72.m2831y(981814104, gi7Var, k93Var), k93Var2, 3078, 6);
        } else {
            f2 = f;
            k93Var2 = k93Var;
            w73Var2 = w73Var;
            oi7Var2 = oi7Var;
            ni7Var2 = ni7Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ey6(ni7Var2, oi7Var2, w73Var2, f2, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5716c(String str, k93 k93Var, int i) {
        k93Var.m6067d0(939592660);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            long jM8959o = qu4.m8959o(18);
            p13 p13Var = p13.f26603o;
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new oa7((byte) 11);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(str, e38.m2744b(lb5.f19503i, false, (y73) objM6051Q), 0L, jM8959o, null, p13Var, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 1597440, 0, 262060);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0239gd(str, i, (byte) 18);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5717d(ni7 ni7Var, oi7 oi7Var, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(2051845770);
        int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(ni7Var) : k93Var.m6074h(ni7Var) ? 4 : 2) | (k93Var.m6070f(oi7Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z = !ni7Var.f23886b;
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            C0964zz c0964zz = new C0964zz(16.0f, true, new fr2((byte) 3));
            boolean zM6072g = ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(ni7Var))) | k93Var.m6072g(z) | ((i2 & 112) == 32);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6072g || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0753u9((Object) ni7Var, z, (Object) oi7Var, (byte) 13);
                k93Var.m6083l0(objM6051Q);
            }
            zl5.m13026e(ob5VarM7962f, null, null, c0964zz, null, null, false, null, (y73) objM6051Q, k93Var, 24576, 494);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa((byte) 5, i, ni7Var, oi7Var, ob5Var);
        }
    }
}
