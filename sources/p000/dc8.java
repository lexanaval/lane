package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dc8 {

    /* JADX INFO: renamed from: a */
    public final byte f5851a;

    /* JADX INFO: renamed from: b */
    public w73 f5852b;

    /* JADX INFO: renamed from: c */
    public final fb1 f5853c;

    /* JADX INFO: renamed from: d */
    public final gy5 f5854d;

    /* JADX INFO: renamed from: e */
    public y73 f5855e;

    /* JADX INFO: renamed from: f */
    public final boolean f5856f = true;

    /* JADX INFO: renamed from: g */
    public final float[] f5857g;

    /* JADX INFO: renamed from: h */
    public final hy5 f5858h;

    /* JADX INFO: renamed from: i */
    public final hy5 f5859i;

    /* JADX INFO: renamed from: j */
    public boolean f5860j;

    /* JADX INFO: renamed from: k */
    public final hy5 f5861k;

    /* JADX INFO: renamed from: l */
    public final hy5 f5862l;

    /* JADX INFO: renamed from: m */
    public final bv5 f5863m;

    /* JADX INFO: renamed from: n */
    public final ky5 f5864n;

    /* JADX INFO: renamed from: o */
    public final mw7 f5865o;

    /* JADX INFO: renamed from: p */
    public final gy5 f5866p;

    /* JADX INFO: renamed from: q */
    public final gy5 f5867q;

    /* JADX INFO: renamed from: r */
    public final cc8 f5868r;

    /* JADX INFO: renamed from: s */
    public final tf5 f5869s;

    /* JADX WARN: Multi-variable type inference failed */
    public dc8(float f, int i, w73 w73Var, fb1 fb1Var) {
        float[] fArr;
        this.f5851a = i;
        this.f5852b = w73Var;
        this.f5853c = fb1Var;
        this.f5854d = new gy5(f);
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.f5857g = fArr;
        this.f5858h = new hy5(0);
        this.f5859i = new hy5(0);
        this.f5861k = new hy5(0);
        this.f5862l = new hy5(0);
        this.f5863m = bv5.f3295j;
        this.f5864n = i15.m4847q(Boolean.FALSE);
        this.f5865o = new mw7(this, (byte) 7);
        fb1 fb1Var2 = this.f5853c;
        float f2 = fb1Var2.f9141a;
        float f3 = fb1Var2.f9142b - f2;
        this.f5866p = new gy5(i15.m4843m(0.0f, 0.0f, nv4.m7751j(f3 == 0.0f ? 0.0f : (f - f2) / f3, 0.0f, 1.0f)));
        this.f5867q = new gy5(0.0f);
        this.f5868r = new cc8(this);
        this.f5869s = new tf5();
    }

    /* JADX INFO: renamed from: a */
    public final void m2332a(float f) {
        float fMax;
        float fMin;
        if (this.f5863m == bv5.f3294i) {
            float fM4727h = this.f5859i.m4727h();
            hy5 hy5Var = this.f5862l;
            fMax = Math.max(fM4727h - (hy5Var.m4727h() / 2.0f), 0.0f);
            fMin = Math.min(hy5Var.m4727h() / 2.0f, fMax);
        } else {
            float fM4727h2 = this.f5858h.m4727h();
            hy5 hy5Var2 = this.f5861k;
            fMax = Math.max(fM4727h2 - (hy5Var2.m4727h() / 2.0f), 0.0f);
            fMin = Math.min(hy5Var2.m4727h() / 2.0f, fMax);
        }
        gy5 gy5Var = this.f5866p;
        float fM4324h = gy5Var.m4324h() + f;
        gy5 gy5Var2 = this.f5867q;
        gy5Var.m4325i(gy5Var2.m4324h() + fM4324h);
        gy5Var2.m4325i(0.0f);
        float fM1109d = bc8.m1109d(gy5Var.m4324h(), this.f5857g, fMin, fMax);
        fb1 fb1Var = this.f5853c;
        float f2 = fMax - fMin;
        float fM4843m = i15.m4843m(fb1Var.f9141a, fb1Var.f9142b, nv4.m7751j(f2 == 0.0f ? 0.0f : (fM1109d - fMin) / f2, 0.0f, 1.0f));
        if (fM4843m == this.f5854d.m4324h()) {
            return;
        }
        y73 y73Var = this.f5855e;
        if (y73Var != null) {
            y73Var.mo37c(Float.valueOf(fM4843m));
        } else {
            m2333b(fM4843m);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2333b(float f) {
        if (this.f5856f) {
            fb1 fb1Var = this.f5853c;
            float f2 = fb1Var.f9141a;
            float f3 = fb1Var.f9142b;
            f = bc8.m1109d(nv4.m7751j(f, f2, f3), this.f5857g, f2, f3);
        }
        this.f5854d.m4325i(f);
    }
}
