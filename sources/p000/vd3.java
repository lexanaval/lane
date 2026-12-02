package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vd3 {

    /* JADX INFO: renamed from: a */
    public final ja2 f36876a;

    /* JADX INFO: renamed from: b */
    public final float f36877b;

    /* JADX INFO: renamed from: c */
    public final g32 f36878c;

    /* JADX INFO: renamed from: d */
    public final float f36879d;

    /* JADX INFO: renamed from: e */
    public final float f36880e;

    /* JADX INFO: renamed from: f */
    public final float f36881f;

    /* JADX INFO: renamed from: g */
    public boolean f36882g;

    /* JADX INFO: renamed from: h */
    public boolean f36883h;

    /* JADX INFO: renamed from: i */
    public float f36884i;

    /* JADX INFO: renamed from: j */
    public float f36885j;

    /* JADX INFO: renamed from: k */
    public float f36886k;

    /* JADX INFO: renamed from: l */
    public float f36887l;

    /* JADX INFO: renamed from: m */
    public float f36888m;

    /* JADX INFO: renamed from: n */
    public float f36889n;

    /* JADX INFO: renamed from: o */
    public double f36890o;

    /* JADX INFO: renamed from: p */
    public float f36891p;

    public vd3(ja2 ja2Var, float f, float f2, g32 g32Var, float f3) {
        g32Var.getClass();
        this.f36876a = ja2Var;
        this.f36877b = f2;
        this.f36878c = g32Var;
        this.f36879d = f3;
        if (f <= 0.0f || Math.abs(f2) > Float.MAX_VALUE || f2 < 0.0f || 0.0f > f3 || f3 > 2.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        float f4 = g32Var.f10432h;
        float f5 = f4 > 0.0f ? f / f4 : 1.0f;
        this.f36880e = f5;
        this.f36881f = f5 * 28.0f;
        this.f36891p = 1000.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m11000a() {
        this.f36883h = false;
        this.f36888m = 0.0f;
        this.f36889n = 0.0f;
        this.f36882g = true;
    }
}
