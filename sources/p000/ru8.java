package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ru8 {

    /* JADX INFO: renamed from: g */
    public static final d65 f31162g = qp4.m8864w(new a78(23), new me8(3));

    /* JADX INFO: renamed from: a */
    public final gy5 f31163a;

    /* JADX INFO: renamed from: b */
    public final gy5 f31164b = new gy5(0.0f);

    /* JADX INFO: renamed from: c */
    public final hy5 f31165c = new hy5(0);

    /* JADX INFO: renamed from: d */
    public uj7 f31166d = uj7.f35798e;

    /* JADX INFO: renamed from: e */
    public long f31167e = dx8.f6868b;

    /* JADX INFO: renamed from: f */
    public final ky5 f31168f;

    public ru8(bv5 bv5Var, float f) {
        this.f31163a = new gy5(f);
        this.f31168f = new ky5(bv5Var, fv7.f10100e0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX INFO: renamed from: a */
    public final void m9420a(bv5 bv5Var, uj7 uj7Var, int i, int i2) {
        float f;
        float f2;
        float f3 = i2 - i;
        this.f31164b.m4325i(f3);
        float f4 = uj7Var.f35799a;
        float f5 = uj7Var.f35800b;
        uj7 uj7Var2 = this.f31166d;
        float f6 = uj7Var2.f35799a;
        gy5 gy5Var = this.f31163a;
        if (f4 != f6 || f5 != uj7Var2.f35800b) {
            if (bv5Var == bv5.f3294i) {
                f = uj7Var.f35802d;
                f4 = f5;
            } else {
                f = uj7Var.f35801c;
            }
            float fM4324h = gy5Var.m4324h();
            float f7 = i;
            float f8 = fM4324h + f7;
            if (f > f8) {
                f2 = f - f8;
            } else if (f4 < fM4324h) {
                float f9 = f - f4;
                if (f9 > f7) {
                    f2 = f - f8;
                } else if (f9 <= f7) {
                    f2 = f4 - fM4324h;
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            gy5Var.m4325i(gy5Var.m4324h() + f2);
            this.f31166d = uj7Var;
        }
        gy5Var.m4325i(nv4.m7751j(gy5Var.m4324h(), 0.0f, f3));
        this.f31165c.m4728i(i);
    }
}
