package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class la2 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final la2 f19441c = new la2(ra2.f30197a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        ka2 ka2Var = (ka2) obj;
        ka2Var.getClass();
        double dMo2654A = yi1Var.mo2654A(this.f24796b, i);
        ka2Var.mo3169b(ka2Var.mo3170d() + 1);
        double[] dArr = ka2Var.f17527a;
        int i2 = ka2Var.f17528b;
        ka2Var.f17528b = i2 + 1;
        dArr[i2] = dMo2654A;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        ka2 ka2Var = new ka2();
        ka2Var.f17527a = dArr;
        ka2Var.f17528b = dArr.length;
        ka2Var.mo3169b(10);
        return ka2Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new double[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        zi1Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo163r(this.f24796b, i2, dArr[i2]);
        }
    }
}
