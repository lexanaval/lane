package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zx0 implements k78 {

    /* JADX INFO: renamed from: a */
    public final byte f44041a;

    /* JADX INFO: renamed from: b */
    public final float f44042b;

    /* JADX INFO: renamed from: c */
    public final float f44043c;

    /* JADX WARN: Multi-variable type inference failed */
    public zx0(float f, float f2, int i) {
        this.f44041a = i;
        this.f44042b = f;
        this.f44043c = f2;
    }

    @Override // p000.k78
    /* JADX INFO: renamed from: a */
    public final cr4 mo6028a(long j, ce4 ce4Var, e42 e42Var) {
        ce4Var.getClass();
        e42Var.getClass();
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i) / 2.0f;
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / 2.0f;
        float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
        float f = this.f44042b;
        float f2 = (1.0f - f) * fMin;
        float fMin2 = (Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f) * f;
        int i3 = 0;
        while (true) {
            float f3 = (float) ((((double) (i3 << 1)) * 3.141592653589793d) / 120.0d);
            float fSin = (((float) Math.sin((this.f44041a * f3) + this.f44043c)) * fMin2) + f2;
            double d = f3;
            float fCos = (((float) Math.cos(d)) * fSin) + fIntBitsToFloat;
            float fSin2 = (((float) Math.sin(d)) * fSin) + fIntBitsToFloat2;
            if (i3 == 0) {
                c0951zmM1818a.m13056h(fCos, fSin2);
            } else {
                c0951zmM1818a.m13055g(fCos, fSin2);
            }
            if (i3 == 120) {
                c0951zmM1818a.m13052d();
                return new hv5(c0951zmM1818a);
            }
            i3++;
        }
    }
}
