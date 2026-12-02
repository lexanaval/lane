package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tw8 {

    /* JADX INFO: renamed from: a */
    public final sw8 f34799a;

    /* JADX INFO: renamed from: b */
    public be4 f34800b = null;

    /* JADX INFO: renamed from: c */
    public be4 f34801c;

    public tw8(sw8 sw8Var, be4 be4Var) {
        this.f34799a = sw8Var;
        this.f34801c = be4Var;
    }

    /* JADX INFO: renamed from: a */
    public final long m10423a(long j) {
        uj7 uj7VarMo635N;
        be4 be4Var = this.f34800b;
        uj7 uj7Var = uj7.f35798e;
        if (be4Var != null) {
            if (be4Var.mo639g()) {
                be4 be4Var2 = this.f34801c;
                uj7VarMo635N = be4Var2 != null ? be4Var2.mo635N(be4Var, true) : null;
            } else {
                uj7VarMo635N = uj7Var;
            }
            if (uj7VarMo635N != null) {
                uj7Var = uj7VarMo635N;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = uj7Var.f35799a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = uj7Var.f35801c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = uj7Var.f35800b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = uj7Var.f35802d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public final int m10424b(long j, boolean z) {
        if (z) {
            j = m10423a(j);
        }
        return this.f34799a.f32983b.m3459g(m10426d(j));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10425c(long j) {
        long jM10426d = m10426d(m10423a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jM10426d));
        sw8 sw8Var = this.f34799a;
        int iM3457e = sw8Var.f32983b.m3457e(fIntBitsToFloat);
        int i = (int) (jM10426d >> 32);
        return Float.intBitsToFloat(i) >= sw8Var.m9954g(iM3457e) && Float.intBitsToFloat(i) <= sw8Var.m9955h(iM3457e);
    }

    /* JADX INFO: renamed from: d */
    public final long m10426d(long j) {
        be4 be4Var;
        be4 be4Var2 = this.f34800b;
        if (be4Var2 != null) {
            if (!be4Var2.mo639g()) {
                be4Var2 = null;
            }
            if (be4Var2 != null && (be4Var = this.f34801c) != null) {
                be4 be4Var3 = be4Var.mo639g() ? be4Var : null;
                if (be4Var3 != null) {
                    return be4Var2.mo632J(be4Var3, j);
                }
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: e */
    public final long m10427e(long j) {
        be4 be4Var;
        be4 be4Var2 = this.f34800b;
        if (be4Var2 != null) {
            if (!be4Var2.mo639g()) {
                be4Var2 = null;
            }
            if (be4Var2 != null && (be4Var = this.f34801c) != null) {
                be4 be4Var3 = be4Var.mo639g() ? be4Var : null;
                if (be4Var3 != null) {
                    return be4Var3.mo632J(be4Var2, j);
                }
            }
        }
        return j;
    }
}
