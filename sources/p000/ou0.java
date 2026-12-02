package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ou0 {

    /* JADX INFO: renamed from: a */
    public double f26253a;

    /* JADX INFO: renamed from: b */
    public double f26254b;

    /* JADX INFO: renamed from: c */
    public boolean f26255c;

    /* JADX INFO: renamed from: d */
    public boolean f26256d;

    /* JADX INFO: renamed from: e */
    public double f26257e;

    /* JADX INFO: renamed from: f */
    public double f26258f;

    /* JADX INFO: renamed from: g */
    public double f26259g;

    /* JADX INFO: renamed from: h */
    public double f26260h;

    /* JADX INFO: renamed from: i */
    public double f26261i;

    /* JADX INFO: renamed from: j */
    public double f26262j;

    /* JADX INFO: renamed from: k */
    public double f26263k;

    /* JADX INFO: renamed from: l */
    public double f26264l;

    /* JADX INFO: renamed from: m */
    public double f26265m;

    /* JADX INFO: renamed from: n */
    public double f26266n;

    /* JADX INFO: renamed from: o */
    public boolean f26267o;

    /* JADX INFO: renamed from: p */
    public double f26268p;

    /* JADX INFO: renamed from: q */
    public double f26269q;

    /* JADX INFO: renamed from: r */
    public double f26270r;

    /* JADX INFO: renamed from: s */
    public boolean f26271s;

    /* JADX INFO: renamed from: t */
    public double f26272t;

    /* JADX INFO: renamed from: c */
    public static double m8145c(double d, double d2) {
        if (d > 0.0d) {
            return nv4.m7750i(d2, d * (-12.0d), (35.0d - d) * 12.0d);
        }
        if (d < 0.0d) {
            return nv4.m7750i(d2, (35.0d + d) * (-12.0d), d * (-12.0d));
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: a */
    public final void m8146a(double d) {
        double d2 = d;
        if (Math.abs(d2) > Double.MAX_VALUE || d2 <= 0.0d) {
            return;
        }
        double d3 = this.f26253a;
        double d4 = this.f26254b;
        if (this.f26255c) {
            double dExp = 1.0d - Math.exp((-d2) / 0.02d);
            double d5 = this.f26253a;
            double dM7750i = this.f26257e;
            double d6 = ((dM7750i - d5) * dExp) + d5;
            if (Math.abs(d6 - dM7750i) > 1.0E-4d) {
                dM7750i = nv4.m7750i(d6, -35.0d, 35.0d);
            }
            this.f26253a = dM7750i;
            double d7 = this.f26254b;
            double dM7750i2 = this.f26258f;
            double d8 = ((dM7750i2 - d7) * dExp) + d7;
            if (Math.abs(d8 - dM7750i2) > 1.0E-4d) {
                dM7750i2 = nv4.m7750i(d8, -35.0d, 35.0d);
            }
            this.f26254b = dM7750i2;
            double d9 = this.f26253a;
            if (d3 != d9 || d4 != dM7750i2) {
                this.f26267o = true;
            }
            this.f26265m = (this.f26257e - d9) / 0.02d;
            this.f26266n = (this.f26258f - dM7750i2) / 0.02d;
            return;
        }
        if (!this.f26271s) {
            if (this.f26256d) {
                double d10 = this.f26272t;
                if (d2 > 0.05d) {
                    d2 = 0.05d;
                }
                double d11 = (d10 + d2) % 7.0d;
                this.f26272t = d11;
                this.f26254b = Math.sin((d11 * 6.283185307179586d) / 7.0d) * 9.0d;
                return;
            }
            return;
        }
        double d12 = this.f26270r + d2;
        this.f26270r = d12;
        if (1.0E-9d + d12 >= 0.9d) {
            this.f26253a = 0.0d;
            this.f26254b = 0.0d;
            this.f26271s = false;
        } else {
            double dExp2 = Math.exp(d12 * (-12.0d));
            this.f26253a = m8150f(this.f26263k, this.f26268p, dExp2);
            this.f26254b = m8150f(this.f26264l, this.f26269q, dExp2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8147b() {
        this.f26255c = true;
        this.f26271s = false;
        this.f26272t = 0.0d;
        double d = this.f26253a;
        this.f26257e = d;
        double d2 = this.f26254b;
        this.f26258f = d2;
        this.f26259g = d;
        this.f26260h = d2;
        this.f26261i = 0.0d;
        this.f26262j = 0.0d;
        this.f26265m = 0.0d;
        this.f26266n = 0.0d;
        this.f26267o = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m8148d(double d, double d2, double d3, double d4) {
        if (!this.f26255c || Math.abs(d) > Double.MAX_VALUE || Math.abs(d2) > Double.MAX_VALUE || Math.abs(d3) > Double.MAX_VALUE || Math.abs(d4) > Double.MAX_VALUE || d3 <= 0.0d || d4 <= 0.0d) {
            return;
        }
        double d5 = this.f26261i + d;
        this.f26261i = d5;
        this.f26262j += d2;
        this.f26258f = nv4.m7750i(((d5 / d3) * 2.0d * 35.0d) + this.f26260h, -35.0d, 35.0d);
        this.f26257e = nv4.m7750i(((this.f26262j / d4) * 2.0d * 35.0d) + this.f26259g, -35.0d, 35.0d);
    }

    /* JADX INFO: renamed from: e */
    public final void m8149e(double d, double d2) {
        this.f26253a = Math.abs(d) <= Double.MAX_VALUE ? nv4.m7750i(d, -35.0d, 35.0d) : 0.0d;
        double dM7750i = Math.abs(d2) <= Double.MAX_VALUE ? nv4.m7750i(d2, -35.0d, 35.0d) : 0.0d;
        this.f26254b = dM7750i;
        double d3 = this.f26253a;
        this.f26257e = d3;
        this.f26258f = dM7750i;
        this.f26259g = d3;
        this.f26260h = dM7750i;
        this.f26261i = 0.0d;
        this.f26262j = 0.0d;
        this.f26255c = false;
        this.f26271s = false;
        this.f26265m = 0.0d;
        this.f26266n = 0.0d;
        this.f26267o = false;
        this.f26268p = 0.0d;
        this.f26269q = 0.0d;
        this.f26270r = 0.0d;
        this.f26272t = 0.0d;
    }

    /* JADX INFO: renamed from: f */
    public final double m8150f(double d, double d2, double d3) {
        double d4;
        double d5;
        double d6 = ((((12.0d * d) + d2) * this.f26270r) + d) * d3;
        if (d >= 0.0d) {
            d4 = 0.0d;
            d5 = 35.0d;
        } else {
            d4 = -35.0d;
            d5 = 0.0d;
        }
        return nv4.m7750i(d6, d4, d5);
    }
}
