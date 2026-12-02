package p000;

/* JADX INFO: renamed from: m2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0449m2 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: n */
    public static C0449m2 f20690n;

    /* JADX INFO: renamed from: o */
    public static final co7 f20691o = co7.f4707j;

    /* JADX INFO: renamed from: p */
    public static final co7 f20692p = co7.f4706i;

    /* JADX INFO: renamed from: l */
    public sw8 f20693l;

    /* JADX INFO: renamed from: m */
    public h38 f20694m;

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: Z0 */
    public final int[] mo5972Z0(int i) {
        int iM3457e;
        if (m5969S0().length() > 0 && i > 0) {
            try {
                h38 h38Var = this.f20694m;
                if (h38Var == null) {
                    z14.m12800N("node");
                    throw null;
                }
                uj7 uj7VarM4369g = h38Var.m4369g();
                int iRound = Math.round(uj7VarM4369g.f35802d - uj7VarM4369g.f35800b);
                int length = m5969S0().length();
                if (length <= i) {
                    i = length;
                }
                sw8 sw8Var = this.f20693l;
                if (sw8Var == null) {
                    z14.m12800N("layoutResult");
                    throw null;
                }
                int iM3456d = sw8Var.f32983b.m3456d(i);
                sw8 sw8Var2 = this.f20693l;
                if (sw8Var2 == null) {
                    z14.m12800N("layoutResult");
                    throw null;
                }
                float fM3458f = sw8Var2.f32983b.m3458f(iM3456d) - iRound;
                if (fM3458f > 0.0f) {
                    sw8 sw8Var3 = this.f20693l;
                    if (sw8Var3 == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    iM3457e = sw8Var3.f32983b.m3457e(fM3458f);
                } else {
                    iM3457e = 0;
                }
                if (i == m5969S0().length() && iM3457e < iM3456d) {
                    iM3457e++;
                }
                return m5974j0(m7072a1(iM3457e, f20691o), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: a */
    public final int[] mo5973a(int i) {
        int iM3457e;
        if (m5969S0().length() > 0 && i < m5969S0().length()) {
            try {
                h38 h38Var = this.f20694m;
                if (h38Var == null) {
                    z14.m12800N("node");
                    throw null;
                }
                uj7 uj7VarM4369g = h38Var.m4369g();
                int iRound = Math.round(uj7VarM4369g.f35802d - uj7VarM4369g.f35800b);
                if (i <= 0) {
                    i = 0;
                }
                sw8 sw8Var = this.f20693l;
                if (sw8Var == null) {
                    z14.m12800N("layoutResult");
                    throw null;
                }
                int iM3456d = sw8Var.f32983b.m3456d(i);
                sw8 sw8Var2 = this.f20693l;
                if (sw8Var2 == null) {
                    z14.m12800N("layoutResult");
                    throw null;
                }
                float fM3458f = sw8Var2.f32983b.m3458f(iM3456d) + iRound;
                sw8 sw8Var3 = this.f20693l;
                if (sw8Var3 == null) {
                    z14.m12800N("layoutResult");
                    throw null;
                }
                fd5 fd5Var = sw8Var3.f32983b;
                float fM3458f2 = fd5Var.m3458f(fd5Var.f9236f - 1);
                sw8 sw8Var4 = this.f20693l;
                if (fM3458f < fM3458f2) {
                    if (sw8Var4 == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    iM3457e = sw8Var4.f32983b.m3457e(fM3458f);
                } else {
                    if (sw8Var4 == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    iM3457e = sw8Var4.f32983b.f9236f;
                }
                return m5974j0(i, m7072a1(iM3457e - 1, f20692p) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    public final int m7072a1(int i, co7 co7Var) {
        sw8 sw8Var = this.f20693l;
        if (sw8Var == null) {
            z14.m12800N("layoutResult");
            throw null;
        }
        int iM9956i = sw8Var.m9956i(i);
        sw8 sw8Var2 = this.f20693l;
        if (sw8Var2 == null) {
            z14.m12800N("layoutResult");
            throw null;
        }
        co7 co7VarM9957j = sw8Var2.m9957j(iM9956i);
        sw8 sw8Var3 = this.f20693l;
        if (co7Var != co7VarM9957j) {
            if (sw8Var3 != null) {
                return sw8Var3.m9956i(i);
            }
            z14.m12800N("layoutResult");
            throw null;
        }
        if (sw8Var3 != null) {
            return sw8Var3.f32983b.m3455c(i, false) - 1;
        }
        z14.m12800N("layoutResult");
        throw null;
    }
}
