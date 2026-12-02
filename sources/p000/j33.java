package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j33 {

    /* JADX INFO: renamed from: a */
    public final float[] f15639a = new float[20];

    /* JADX INFO: renamed from: b */
    public final float[] f15640b;

    public j33() {
        float[] fArr = new float[20];
        for (int i = 0; i < 20; i++) {
            fArr[i] = Float.NaN;
        }
        this.f15640b = fArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m5500a(float f, float f2, v80 v80Var, y80 y80Var, long j) {
        v80Var.getClass();
        float[] fArr = this.f15639a;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = (float) v80Var.f36737b;
        fArr[3] = y80Var.f41503f;
        r00.m9119x(0, 12, v80Var.f36738c, fArr);
        float fM10871C = v15.m10871C(0.48f, 0.85f, (bc1.m1007e(j) * 0.0722f) + (bc1.m1009g(j) * 0.7152f) + (bc1.m1010h(j) * 0.2126f));
        float f3 = y80Var.f41498a / 0.77f;
        if (f3 > 1.3f) {
            f3 = 1.3f;
        }
        float fM10159b = tc5.m10159b(fM10871C, 0.68f, 1.0f, f3);
        double d = v80Var.f36743h;
        fArr[16] = fM10159b * ((float) ((3.0d - (d * 2.0d)) * d * d));
        fArr[17] = y80Var.f41500c / 0.53f;
        fArr[18] = (y80Var.f41501d * 0.6034483f) + 0.65f;
        fArr[19] = y80Var.f41502e / 0.25f;
    }
}
