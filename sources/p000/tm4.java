package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tm4 {

    /* JADX INFO: renamed from: a */
    public static final long f34383a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f34384b = jo7.m5801h(4287203721L);

    /* JADX INFO: renamed from: a */
    public static final void m10339a(sm4 sm4Var, y73 y73Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        sm4Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1748774727);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(sm4Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            boolean z = false;
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean zM6070f = k93Var.m6070f(bz0VarM5341K);
            if ((i2 & 896) == 256) {
                z = true;
            }
            boolean z2 = zM6070f | z;
            Object objM6051Q = k93Var.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), f34383a, 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new m84((byte) 29), null, e72.m2831y(878552667, new kh4(sm4Var, bz0VarM5341K, (y73) objM6051Q, y73Var, (byte) 9), k93Var), k93Var, ((i2 >> 6) & 14) | 100663296, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((Object) sm4Var, (Object) y73Var, w73Var, i, (byte) 15);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m10340b(sm4 sm4Var) {
        sm4Var.getClass();
        int iOrdinal = sm4Var.ordinal();
        if (iOrdinal == 0) {
            return jd4.m5641b(mc4.f21693ga, new Object[0]);
        }
        if (iOrdinal == 1) {
            return jd4.m5641b(mc4.f21238C4, new Object[0]);
        }
        if (iOrdinal == 2) {
            return jd4.m5641b(mc4.f21368L, new Object[0]);
        }
        if (iOrdinal == 3) {
            return jd4.m5641b(mc4.f21933w0, new Object[0]);
        }
        fr2.m3615n();
        return null;
    }
}
