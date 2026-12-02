package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r98 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final r98 f30187c = new r98(s98.f31822a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        q98 q98Var = (q98) obj;
        q98Var.getClass();
        short sMo2670p = yi1Var.mo2670p(this.f24796b, i);
        q98Var.mo3169b(q98Var.mo3170d() + 1);
        short[] sArr = q98Var.f28544a;
        int i2 = q98Var.f28545b;
        q98Var.f28545b = i2 + 1;
        sArr[i2] = sMo2670p;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        q98 q98Var = new q98();
        q98Var.f28544a = sArr;
        q98Var.f28545b = sArr.length;
        q98Var.mo3169b(10);
        return q98Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new short[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        zi1Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo168w(this.f24796b, i2, sArr[i2]);
        }
    }
}
