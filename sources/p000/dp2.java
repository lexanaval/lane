package p000;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dp2 {

    /* JADX INFO: renamed from: a */
    public final int f6475a;

    /* JADX INFO: renamed from: b */
    public final lf1 f6476b;

    /* JADX INFO: renamed from: c */
    public double f6477c;

    /* JADX INFO: renamed from: d */
    public float f6478d;

    /* JADX INFO: renamed from: e */
    public float f6479e;

    /* JADX INFO: renamed from: f */
    public float f6480f;

    /* JADX INFO: renamed from: g */
    public float f6481g;

    /* JADX INFO: renamed from: h */
    public boolean f6482h;

    /* JADX INFO: renamed from: i */
    public boolean f6483i;

    /* JADX INFO: renamed from: j */
    public b0a f6484j;

    /* JADX INFO: renamed from: k */
    public boolean f6485k;

    /* JADX INFO: renamed from: l */
    public long f6486l;

    public dp2(int i, lf1 lf1Var) {
        this.f6475a = i;
        this.f6476b = lf1Var;
        double dM7751j = nv4.m7751j(0.0f, 0.0f, m2436b());
        this.f6477c = dM7751j;
        float f = (float) dM7751j;
        this.f6478d = f;
        this.f6479e = f;
        this.f6480f = f;
        this.f6484j = new b0a((LinkedHashSet) null, i);
    }

    /* JADX INFO: renamed from: a */
    public final float m2435a() {
        return this.f6483i ? 150.0f : 240.0f;
    }

    /* JADX INFO: renamed from: b */
    public final float m2436b() {
        lf1 lf1Var = this.f6476b;
        if (lf1Var != null) {
            return lf1Var.f19666d;
        }
        return this.f6475a == 0 ? 29300.0f : 51900.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m2437c() {
        if (!this.f6485k || this.f6483i) {
            return this.f6479e;
        }
        float fM7751j = nv4.m7751j(this.f6481g / m2435a(), 0.0f, 1.0f);
        float fM2435a = (((0.5f * fM7751j * fM7751j * fM7751j * fM7751j) + (fM7751j - ((fM7751j * fM7751j) * fM7751j))) * m2435a()) + this.f6479e;
        float fM2436b = m2436b();
        return fM2435a > fM2436b ? fM2436b : fM2435a;
    }

    /* JADX INFO: renamed from: d */
    public final void m2438d(float f) {
        this.f6486l++;
        float fM816y = this.f6484j.m816y(nv4.m7751j(f, 0.0f, m2436b()));
        this.f6478d = fM816y;
        this.f6477c = fM816y;
        this.f6479e = fM816y;
        this.f6480f = fM816y;
        this.f6481g = 0.0f;
        this.f6482h = false;
    }
}
