package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lx5 {

    /* JADX INFO: renamed from: i */
    public C0617qm f20525i;

    /* JADX INFO: renamed from: j */
    public boolean f20526j;

    /* JADX INFO: renamed from: k */
    public fc1 f20527k;

    /* JADX INFO: renamed from: l */
    public float f20528l = 1.0f;

    /* JADX INFO: renamed from: m */
    public ce4 f20529m = ce4.f4130i;

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m7000h(lx5 lx5Var, md2 md2Var, long j, fc1 fc1Var, int i) {
        if ((i & 4) != 0) {
            fc1Var = null;
        }
        lx5Var.m7001g(md2Var, j, 1.0f, fc1Var);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo710d(float f) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo711e(fc1 fc1Var) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m7001g(md2 md2Var, long j, float f, fc1 fc1Var) {
        if (this.f20528l != f) {
            if (!mo710d(f)) {
                C0617qm c0617qmM13028g = this.f20525i;
                if (f == 1.0f) {
                    if (c0617qmM13028g != null) {
                        c0617qmM13028g.m8757h(f);
                    }
                    this.f20526j = false;
                } else {
                    if (c0617qmM13028g == null) {
                        c0617qmM13028g = zl5.m13028g();
                        this.f20525i = c0617qmM13028g;
                    }
                    c0617qmM13028g.m8757h(f);
                    this.f20526j = true;
                }
            }
            this.f20528l = f;
        }
        if (!z14.m12812k(this.f20527k, fc1Var)) {
            if (!mo711e(fc1Var)) {
                C0617qm c0617qmM13028g2 = this.f20525i;
                if (fc1Var == null) {
                    if (c0617qmM13028g2 != null) {
                        c0617qmM13028g2.m8760k(null);
                    }
                    this.f20526j = false;
                } else {
                    if (c0617qmM13028g2 == null) {
                        c0617qmM13028g2 = zl5.m13028g();
                        this.f20525i = c0617qmM13028g2;
                    }
                    c0617qmM13028g2.m8760k(fc1Var);
                    this.f20526j = true;
                }
            }
            this.f20527k = fc1Var;
        }
        ce4 layoutDirection = md2Var.getLayoutDirection();
        if (this.f20529m != layoutDirection) {
            mo712f(layoutDirection);
            this.f20529m = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((ct7) md2Var.mo194y0().f25076j).m2124q(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    if (this.f20526j) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                        uj7 uj7VarM9657d = s85.m9657d(0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L));
                        x61 x61VarM7923v = md2Var.mo194y0().m7923v();
                        C0617qm c0617qmM13028g3 = this.f20525i;
                        if (c0617qmM13028g3 == null) {
                            c0617qmM13028g3 = zl5.m13028g();
                            this.f20525i = c0617qmM13028g3;
                        }
                        try {
                            x61VarM7923v.mo9350s(uj7VarM9657d, c0617qmM13028g3);
                            mo714j(md2Var);
                            x61VarM7923v.mo9349q();
                        } catch (Throwable th) {
                            x61VarM7923v.mo9349q();
                            throw th;
                        }
                    } else {
                        mo714j(md2Var);
                    }
                }
            } catch (Throwable th2) {
                ((ct7) md2Var.mo194y0().f25076j).m2124q(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((ct7) md2Var.mo194y0().f25076j).m2124q(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    /* JADX INFO: renamed from: i */
    public long mo713i() {
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo714j(md2 md2Var);

    /* JADX INFO: renamed from: f */
    public void mo712f(ce4 ce4Var) {
    }
}
