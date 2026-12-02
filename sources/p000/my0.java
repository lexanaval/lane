package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class my0 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final my0 f22984c = new my0(ny0.f24549a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        ly0 ly0Var = (ly0) obj;
        ly0Var.getClass();
        boolean zMo2679y = yi1Var.mo2679y(this.f24796b, i);
        ly0Var.mo3169b(ly0Var.mo3170d() + 1);
        boolean[] zArr = ly0Var.f20539a;
        int i2 = ly0Var.f20540b;
        ly0Var.f20540b = i2 + 1;
        zArr[i2] = zMo2679y;
    }
}
