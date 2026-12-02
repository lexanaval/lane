package p000;

/* JADX INFO: renamed from: hl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0284hl {

    /* JADX INFO: renamed from: a */
    public static final float[] f12958a;

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float[] fArr = new float[101];
        f12958a = fArr;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f7 = i / 100.0f;
            float f8 = 1.0f;
            while (true) {
                f = ((f8 - f5) / 2.0f) + f5;
                f2 = 1.0f - f;
                f3 = f * 3.0f * f2;
                f4 = f * f * f;
                float fM8198z = ov6.m8198z(f, 0.35000002f, 0.175f * f2, f3) + f4;
                if (Math.abs(fM8198z - f7) < 1.0E-5d) {
                    break;
                } else if (fM8198z > f7) {
                    f8 = f;
                } else {
                    f5 = f;
                }
            }
            fArr[i] = (((f2 * 0.5f) + f) * f3) + f4;
            float f9 = 1.0f;
            while (true) {
                float f10 = ((f9 - f6) / 2.0f) + f6;
                float f11 = 1.0f - f10;
                float fM8198z2 = (f10 * f10 * f10) + ov6.m8198z(f11, 0.5f, f10, f10 * 3.0f * f11);
                if (Math.abs(fM8198z2 - f7) >= 1.0E-5d) {
                    if (fM8198z2 > f7) {
                        f9 = f10;
                    } else {
                        f6 = f10;
                    }
                }
            }
        }
        fArr[100] = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C0247gl m4592a(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        float fM7751j = nv4.m7751j(f, 0.0f, 1.0f);
        int i = (int) (100.0f * fM7751j);
        if (i < 100) {
            float f4 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = f12958a;
            float f5 = fArr[i];
            float f6 = (fArr[i2] - f5) / ((i2 / 100.0f) - f4);
            float fM8174b = ov6.m8174b(fM7751j, f4, f6, f5);
            f2 = f6;
            f3 = fM8174b;
        }
        return new C0247gl(f3, f2);
    }
}
