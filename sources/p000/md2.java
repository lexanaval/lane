package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface md2 extends e42 {
    /* JADX INFO: renamed from: F0 */
    static void m7139F0(md2 md2Var, long j, long j2, long j3, float f, int i, int i2) {
        md2Var.mo180O(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i);
    }

    /* JADX INFO: renamed from: K */
    static void m7140K(md2 md2Var, C0765ul c0765ul, long j, float f, fc1 fc1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 32) != 0) {
            i = 3;
        }
        md2Var.mo193u0(c0765ul, j2, f2, fc1Var, i);
    }

    /* JADX INFO: renamed from: L0 */
    static void m7141L0(ve4 ve4Var, dd3 dd3Var, y73 y73Var) {
        long jMo7155h = ve4Var.f36969i.mo7155h();
        ve4Var.mo7156x((((long) ((int) Float.intBitsToFloat((int) (jMo7155h >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jMo7155h & 4294967295L)))) & 4294967295L), y73Var, dd3Var);
    }

    /* JADX INFO: renamed from: N0 */
    static void m7142N0(md2 md2Var, long j, long j2, long j3, long j4, nd2 nd2Var, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        md2Var.mo189l0(j, j5, (i & 4) != 0 ? m7149f0(md2Var.mo7155h(), j5) : j3, j4, (i & 16) != 0 ? uu2.f36135a : nd2Var, 1.0f, 3);
    }

    /* JADX INFO: renamed from: Q */
    static void m7143Q(md2 md2Var, long j, float f, float f2, long j2, long j3, float f3, nd2 nd2Var, int i) {
        md2Var.mo177E(j, f, f2, j2, j3, (i & 64) != 0 ? 1.0f : f3, nd2Var);
    }

    /* JADX INFO: renamed from: Q0 */
    static void m7144Q0(md2 md2Var, o01 o01Var, long j, long j2, float f, nd2 nd2Var, fc1 fc1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        md2Var.mo183Y0(o01Var, j3, (i2 & 4) != 0 ? m7149f0(md2Var.mo7155h(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? uu2.f36135a : nd2Var, (i2 & 32) != 0 ? null : fc1Var, (i2 & 64) != 0 ? 3 : i);
    }

    /* JADX INFO: renamed from: V */
    static void m7145V(md2 md2Var, o01 o01Var, long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j;
        md2Var.mo181O0(o01Var, j4, (i2 & 4) != 0 ? m7149f0(md2Var.mo7155h(), j4) : j2, j3, (i2 & 16) != 0 ? 1.0f : f, (i2 & 32) != 0 ? uu2.f36135a : nd2Var, (i2 & 64) != 0 ? null : fc1Var, (i2 & 128) != 0 ? 3 : i);
    }

    /* JADX INFO: renamed from: Y */
    static void m7146Y(md2 md2Var, long j, long j2, long j3, float f, vl8 vl8Var, fc1 fc1Var, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        md2Var.mo178G0(j, j4, (i & 4) != 0 ? m7149f0(md2Var.mo7155h(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? uu2.f36135a : vl8Var, (i & 32) != 0 ? null : fc1Var, (i & 64) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: Z0 */
    static void m7147Z0(md2 md2Var, C0951zm c0951zm, long j, float f, nd2 nd2Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            nd2Var = uu2.f36135a;
        }
        md2Var.mo190o(c0951zm, j, f2, nd2Var, 3);
    }

    /* JADX INFO: renamed from: a1 */
    static void m7148a1(md2 md2Var, o01 o01Var, long j, long j2, float f, float f2, int i) {
        md2Var.mo192q0(o01Var, j, j2, f, (i & 64) != 0 ? 1.0f : f2);
    }

    /* JADX INFO: renamed from: f0 */
    static long m7149f0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: h0 */
    static void m7150h0(md2 md2Var, long j, float f, long j2, float f2, nd2 nd2Var, int i) {
        if ((i & 2) != 0) {
            f = ib8.m4954c(md2Var.mo7155h()) / 2.0f;
        }
        float f3 = f;
        if ((i & 4) != 0) {
            j2 = md2Var.mo7154K0();
        }
        long j3 = j2;
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        md2Var.mo191p(j, f3, j3, f2, (i & 16) != 0 ? uu2.f36135a : nd2Var);
    }

    /* JADX INFO: renamed from: m */
    static void m7151m(md2 md2Var, d78 d78Var, float f, long j, vl8 vl8Var, int i) {
        if ((i & 4) != 0) {
            j = md2Var.mo7154K0();
        }
        long j2 = j;
        nd2 nd2Var = vl8Var;
        if ((i & 16) != 0) {
            nd2Var = uu2.f36135a;
        }
        md2Var.mo182X0(d78Var, f, j2, nd2Var);
    }

    /* JADX INFO: renamed from: n0 */
    static void m7152n0(md2 md2Var, C0765ul c0765ul, long j, long j2, long j3, long j4, float f, fc1 fc1Var, int i, int i2) {
        long width;
        long j5 = (i2 & 2) != 0 ? 0L : j;
        if ((i2 & 4) != 0) {
            width = (((long) c0765ul.f35826a.getWidth()) << 32) | (((long) c0765ul.f35826a.getHeight()) & 4294967295L);
        } else {
            width = j2;
        }
        md2Var.mo187g0(c0765ul, j5, width, (i2 & 8) == 0 ? j3 : 0L, (i2 & 16) != 0 ? width : j4, (i2 & 32) != 0 ? 1.0f : f, (i2 & 128) != 0 ? null : fc1Var, (i2 & 512) != 0 ? 1 : i);
    }

    /* JADX INFO: renamed from: t */
    static void m7153t(md2 md2Var, C0951zm c0951zm, o01 o01Var, float f, nd2 nd2Var, fc1 fc1Var, int i, int i2) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 8) != 0) {
            nd2Var = uu2.f36135a;
        }
        nd2 nd2Var2 = nd2Var;
        if ((i2 & 16) != 0) {
            fc1Var = null;
        }
        fc1 fc1Var2 = fc1Var;
        if ((i2 & 32) != 0) {
            i = 3;
        }
        md2Var.mo176A(c0951zm, o01Var, f2, nd2Var2, fc1Var2, i);
    }

    /* JADX INFO: renamed from: A */
    void mo176A(C0951zm c0951zm, o01 o01Var, float f, nd2 nd2Var, fc1 fc1Var, int i);

    /* JADX INFO: renamed from: E */
    void mo177E(long j, float f, float f2, long j2, long j3, float f3, nd2 nd2Var);

    /* JADX INFO: renamed from: G0 */
    void mo178G0(long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i);

    /* JADX INFO: renamed from: H */
    void mo179H(long j, long j2, long j3);

    /* JADX INFO: renamed from: K0 */
    default long mo7154K0() {
        return tt4.m10396v(mo194y0().m7889E());
    }

    /* JADX INFO: renamed from: O */
    void mo180O(long j, long j2, long j3, float f, int i);

    /* JADX INFO: renamed from: O0 */
    void mo181O0(o01 o01Var, long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i);

    /* JADX INFO: renamed from: X0 */
    void mo182X0(d78 d78Var, float f, long j, nd2 nd2Var);

    /* JADX INFO: renamed from: Y0 */
    void mo183Y0(o01 o01Var, long j, long j2, float f, nd2 nd2Var, fc1 fc1Var, int i);

    /* JADX INFO: renamed from: g0 */
    void mo187g0(C0765ul c0765ul, long j, long j2, long j3, long j4, float f, fc1 fc1Var, int i);

    ce4 getLayoutDirection();

    /* JADX INFO: renamed from: h */
    default long mo7155h() {
        return mo194y0().m7889E();
    }

    /* JADX INFO: renamed from: l0 */
    void mo189l0(long j, long j2, long j3, long j4, nd2 nd2Var, float f, int i);

    /* JADX INFO: renamed from: o */
    void mo190o(C0951zm c0951zm, long j, float f, nd2 nd2Var, int i);

    /* JADX INFO: renamed from: p */
    void mo191p(long j, float f, long j2, float f2, nd2 nd2Var);

    /* JADX INFO: renamed from: q0 */
    void mo192q0(o01 o01Var, long j, long j2, float f, float f2);

    /* JADX INFO: renamed from: u0 */
    void mo193u0(C0765ul c0765ul, long j, float f, fc1 fc1Var, int i);

    /* JADX INFO: renamed from: x */
    default void mo7156x(long j, y73 y73Var, dd3 dd3Var) {
        dd3Var.m2339f(this, getLayoutDirection(), j, new ld2(this, y73Var, (byte) 0));
    }

    /* JADX INFO: renamed from: y0 */
    oa1 mo194y0();
}
