package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nz6 {

    /* JADX INFO: renamed from: a */
    public static final rp8 f24606a = new rp8(new ct6(7));

    /* JADX INFO: renamed from: b */
    public static final rp8 f24607b = new rp8(new ct6(8));

    /* JADX INFO: renamed from: a */
    public static final void m7784a(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        k93 k93Var2;
        k93Var.m6067d0(1746732369);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16) | 384;
        byte b = 0;
        byte b2 = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6065c0(-722400524);
            C0255gt c0255gtM2006M = cp4.m2006M((i2 >> 3) & 14, k93Var, z);
            k93Var.m6090p(false);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6(b2);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            C0863x8.m11953b(e38.m2743a(ob5Var, (y73) objM6051Q), null, e72.m2831y(-1964588741, new mz6(c0255gtM2006M, b), k93Var), k93Var2, 3072, 6);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(ob5Var, z, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final long m7785b(int i, float f) {
        long j;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i * 0.28f) + 0.22f)) << 32) | (((long) Float.floatToRawIntBits(i == 1 ? 0.82f : 0.76f)) & 4294967295L);
        if (i != 0) {
            j = i != 1 ? 4564128005525507932L : 4550437062833455759L;
        } else {
            j = 4477658893538987868L;
        }
        float f2 = 1.0f - f;
        return nq5.m7695g(nq5.m7695g(nq5.m7696h(f2 * f2, jFloatToRawIntBits), nq5.m7696h(f2 * 2.0f * f, j)), nq5.m7696h(f * f, 4539628425432667259L));
    }

    /* JADX INFO: renamed from: c */
    public static final float m7786c(float f) {
        return (1.0f - ((float) Math.cos((cp4.m2005L(f, 0.08f, 0.92f) * 2.0f) * 3.1415927f))) * 0.5f;
    }
}
