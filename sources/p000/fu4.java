package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fu4 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final fu4 f10027c = new fu4(ru4.f31152a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        eu4 eu4Var = (eu4) obj;
        eu4Var.getClass();
        long jMo2657D = yi1Var.mo2657D(this.f24796b, i);
        eu4Var.mo3169b(eu4Var.mo3170d() + 1);
        long[] jArr = eu4Var.f8411a;
        int i2 = eu4Var.f8412b;
        eu4Var.f8412b = i2 + 1;
        jArr[i2] = jMo2657D;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        eu4 eu4Var = new eu4();
        eu4Var.f8411a = jArr;
        eu4Var.f8412b = jArr.length;
        eu4Var.mo3169b(10);
        return eu4Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new long[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        zi1Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo155j(this.f24796b, i2, jArr[i2]);
        }
    }
}
