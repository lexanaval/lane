package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fg4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f9353a;

    /* JADX INFO: renamed from: b */
    public final hy5 f9354b;

    /* JADX INFO: renamed from: c */
    public final hy5 f9355c;

    /* JADX INFO: renamed from: d */
    public boolean f9356d;

    /* JADX INFO: renamed from: e */
    public Object f9357e;

    /* JADX INFO: renamed from: f */
    public final ph4 f9358f;

    public fg4(int i, int i2, byte b) {
        this.f9353a = b;
        switch (b) {
            case 1:
                this.f9354b = new hy5(i);
                this.f9355c = new hy5(i2);
                this.f9358f = new ph4(i, 30, 100);
                break;
            default:
                this.f9354b = new hy5(i);
                this.f9355c = new hy5(i2);
                this.f9358f = new ph4(i, 90, 200);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3503a(int i, int i2) {
        byte b = this.f9353a;
        hy5 hy5Var = this.f9355c;
        ph4 ph4Var = this.f9358f;
        hy5 hy5Var2 = this.f9354b;
        switch (b) {
            case 0:
                if (i < 0.0f) {
                    vy3.m11157a("Index should be non-negative");
                }
                hy5Var2.m4728i(i);
                ph4Var.m8430a(i);
                hy5Var.m4728i(i2);
                break;
            default:
                if (i < 0.0f) {
                    vy3.m11157a("Index should be non-negative (" + i + ")");
                }
                hy5Var2.m4728i(i);
                ph4Var.m8430a(i);
                hy5Var.m4728i(i2);
                break;
        }
    }
}
