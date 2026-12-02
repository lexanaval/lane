package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fy6 {

    /* JADX INFO: renamed from: a */
    public static final List f10234a = zl5.m13005E("60 Hz", "150 Hz", "400 Hz", "1 kHz", "2.4 kHz", "15 kHz");

    /* JADX INFO: renamed from: b */
    public static final float[] f10235b = {0.09f, 0.04f, -0.06f, -0.12f, -0.07f, 0.02f};

    /* JADX INFO: renamed from: c */
    public static final float[] f10236c = {-0.1f, -0.07f, 0.02f, 0.12f, 0.08f, -0.01f};

    /* JADX INFO: renamed from: a */
    public static final void m3838a(int i, String str, jg8 jg8Var, ob5 ob5Var, float f, k93 k93Var, int i2) {
        k93Var.m6067d0(1155769042);
        int i3 = i2 | (k93Var.m6066d(i) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(jg8Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024) | (k93Var.m6064c(f) ? 16384 : 8192);
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            zw8 zw8VarM4226E = gp4.m4226E(0, 0, 1, k93Var);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            int i4 = 57344 & i3;
            boolean zM6070f = ((i3 & 112) == 32) | (i4 == 16384) | k93Var.m6070f(q03VarM1997D) | k93Var.m6070f(zw8VarM4226E);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = zw8.m13150b(zw8VarM4226E, new C0699st(str), new lx8(0L, qu4.m8963s(11.0f * f, 4294967296L), null, null, q03VarM1997D, 0L, null, null, 0, 0, qu4.m8963s(15.0f * f, 4294967296L), null, 16646109), 0, false, 1, 0L, null, null, null, 2028);
                k93Var.m6083l0(objM6051Q);
            }
            Object obj2 = (sw8) objM6051Q;
            boolean zM6074h = ((i3 & 896) == 256) | ((i3 & 14) == 4) | (i4 == 16384) | k93Var.m6074h(obj2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object sd6Var = new sd6(jg8Var, i, f, obj2, (byte) 1);
                k93Var.m6083l0(sd6Var);
                objM6051Q2 = sd6Var;
            }
            z14.m12803a(ob5Var, (y73) objM6051Q2, k93Var, (i3 >> 9) & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ey6(i, str, jg8Var, ob5Var, f, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m3839b(jg8 jg8Var, ob5 ob5Var, float f, k93 k93Var, int i) {
        k93Var.m6067d0(27888326);
        int i2 = (k93Var.m6070f(jg8Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var.m6064c(f) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new ib3(f, jg8Var, (byte) 6);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, (i2 >> 3) & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf((byte) 5, f, i, ob5Var, (Object) jg8Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m3840c(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        k93 k93Var2;
        k93Var.m6067d0(-397856703);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16) | 384;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6065c0(-88196604);
            C0255gt c0255gtM2006M = cp4.m2006M((i2 >> 3) & 14, k93Var, z);
            k93Var.m6090p(false);
            List listM13005E = zl5.m13005E(ec4.m2880a((dl8) kk8.f18144J.getValue(), new Object[0], k93Var), ec4.m2880a((dl8) xj8.f40495y.getValue(), new Object[0], k93Var), ec4.m2880a((dl8) xj8.f40493x.getValue(), new Object[0], k93Var));
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 20);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            C0863x8.m11953b(e38.m2743a(ob5Var, (y73) objM6051Q), fv7.f10109n, e72.m2831y(2140379563, new C0821w3(c0255gtM2006M, listM13005E, (byte) 25), k93Var), k93Var2, 3120, 4);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(ob5Var, z, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m3841d(int i, float f) {
        float fM2005L = cp4.m2005L(f, 0.12f, 0.26f);
        float fM2005L2 = cp4.m2005L(f, 0.4f, 0.54f);
        float f2 = (1.0f - fM2005L2) * fM2005L;
        float fM2005L3 = (1.0f - cp4.m2005L(f, 0.72f, 0.88f)) * fM2005L2;
        if (i != 1) {
            return i != 2 ? (1.0f - f2) - fM2005L3 : fM2005L3;
        }
        return f2;
    }
}
