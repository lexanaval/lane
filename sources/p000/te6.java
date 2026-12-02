package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class te6 {

    /* JADX INFO: renamed from: a */
    public static final ot1 f33860a = new ot1(0.59f, 0.02f, 0.07f, 1.0f);

    /* JADX INFO: renamed from: b */
    public static final ot1 f33861b = new ot1(0.56f, 0.01f, 0.45f, 1.0f);

    /* JADX INFO: renamed from: c */
    public static final ot1 f33862c = new ot1(0.14f, 0.06f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: d */
    public static final ot1 f33863d = new ot1(0.29f, 0.03f, 1.0f, 0.38f);

    /* JADX INFO: renamed from: e */
    public static final ot1 f33864e = new ot1(0.43f, 0.08f, 0.83f, 0.31f);

    /* JADX INFO: renamed from: a */
    public static final void m10263a(qe6 qe6Var, boolean z, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        qe6Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-1866020871);
        int i2 = (k93Var.m6070f(qe6Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new re6(qe6Var);
                k93Var.m6083l0(objM6051Q);
            }
            re6 re6Var = (re6) objM6051Q;
            ob5 ob5VarM7971o = ob8.m7971o(ob5Var, 44.0f, 26.0f);
            boolean zM6070f = ((i2 & 112) == 32) | k93Var.m6070f(re6Var) | ((i2 & 896) == 256);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0753u9(z, (Object) re6Var, (Object) w73Var, (byte) 9);
                k93Var.m6083l0(objM6051Q2);
            }
            z14.m12803a(ob5VarM7971o, (y73) objM6051Q2, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new x30((Object) qe6Var, z, w73Var, (Object) ob5Var, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10264b(md2 md2Var, boolean z, float f, float f2, se6 se6Var, float f3, float f4) {
        md2.m7150h0(md2Var, bc1.f2451e, f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * (z ? f3 : 1.0f - f3))) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), se6Var.f32181a * f4, null, 112);
    }

    /* JADX INFO: renamed from: c */
    public static final float m10265c(long j, int i, float f) {
        float fM10266d = m10266d(j - (((long) i) * 80), 750L);
        return ((f * 0.7f) + 0.2f) * fM10266d * fM10266d;
    }

    /* JADX INFO: renamed from: d */
    public static final float m10266d(long j, long j2) {
        double d = j;
        if (j2 < 1) {
            j2 = 1;
        }
        return nv4.m7751j((float) (d / j2), 0.0f, 1.0f);
    }
}
