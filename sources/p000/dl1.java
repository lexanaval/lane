package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dl1 extends el1 {

    /* JADX INFO: renamed from: e */
    public final ir7 f6312e;

    /* JADX INFO: renamed from: f */
    public final ir7 f6313f;

    /* JADX INFO: renamed from: g */
    public final float[] f6314g;

    public dl1(ir7 ir7Var, ir7 ir7Var2) {
        float[] fArrM7844O;
        super(ir7Var2, ir7Var, ir7Var2, null);
        this.f6312e = ir7Var;
        this.f6313f = ir7Var2;
        float[] fArr = (float[]) ct7.f5081m.f5083j;
        zl9 zl9Var = ir7Var.f15064d;
        float[] fArr2 = ir7Var.f15069i;
        zl9 zl9Var2 = ir7Var2.f15064d;
        float[] fArr3 = ir7Var2.f15070j;
        if (o99.m7879y(zl9Var, zl9Var2)) {
            fArrM7844O = o99.m7844O(fArr3, fArr2);
        } else {
            float[] fArrM13048a = zl9Var.m13048a();
            float[] fArrM13048a2 = zl9Var2.m13048a();
            zl9 zl9Var3 = zl5.f43557r;
            fArrM7844O = o99.m7844O(o99.m7879y(zl9Var2, zl9Var3) ? fArr3 : o99.m7836G(o99.m7844O(o99.m7878x(fArr, fArrM13048a2, new float[]{0.964212f, 1.0f, 0.825188f}), ir7Var2.f15069i)), o99.m7879y(zl9Var, zl9Var3) ? fArr2 : o99.m7844O(o99.m7878x(fArr, fArrM13048a, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.f6314g = fArrM7844O;
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: a */
    public final long mo1810a(long j) {
        float fM1010h = bc1.m1010h(j);
        float fM1009g = bc1.m1009g(j);
        float fM1007e = bc1.m1007e(j);
        float fM1006d = bc1.m1006d(j);
        er7 er7Var = this.f6312e.f15076p;
        float fMo954b = (float) er7Var.mo954b(fM1010h);
        float fMo954b2 = (float) er7Var.mo954b(fM1009g);
        float fMo954b3 = (float) er7Var.mo954b(fM1007e);
        float[] fArr = this.f6314g;
        float f = (fArr[6] * fMo954b3) + (fArr[3] * fMo954b2) + (fArr[0] * fMo954b);
        float f2 = (fArr[7] * fMo954b3) + (fArr[4] * fMo954b2) + (fArr[1] * fMo954b);
        float f3 = (fArr[8] * fMo954b3) + (fArr[5] * fMo954b2) + (fArr[2] * fMo954b);
        ir7 ir7Var = this.f6313f;
        er7 er7Var2 = ir7Var.f15073m;
        return jo7.m5798e((float) er7Var2.mo954b(f), (float) er7Var2.mo954b(f2), (float) er7Var2.mo954b(f3), fM1006d, ir7Var);
    }
}
