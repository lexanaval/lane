package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vw2 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final vw2 f37701c = new vw2(zw2.f44007a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        uw2 uw2Var = (uw2) obj;
        uw2Var.getClass();
        float fMo2665i = yi1Var.mo2665i(this.f24796b, i);
        uw2Var.mo3169b(uw2Var.mo3170d() + 1);
        float[] fArr = uw2Var.f36208a;
        int i2 = uw2Var.f36209b;
        uw2Var.f36209b = i2 + 1;
        fArr[i2] = fMo2665i;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        uw2 uw2Var = new uw2();
        uw2Var.f36208a = fArr;
        uw2Var.f36209b = fArr.length;
        uw2Var.mo3169b(10);
        return uw2Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new float[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        zi1Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo139G(this.f24796b, i2, fArr[i2]);
        }
    }
}
