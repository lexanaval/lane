package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xa9 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final xa9 f40033c = new xa9(ya9.f41619a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        return ((va9) obj).f36816i.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        wa9 wa9Var = (wa9) obj;
        wa9Var.getClass();
        long jMo2676v = yi1Var.mo2662e(this.f24796b, i).mo2676v();
        wa9Var.mo3169b(wa9Var.mo3170d() + 1);
        long[] jArr = wa9Var.f38455a;
        int i2 = wa9Var.f38456b;
        wa9Var.f38456b = i2 + 1;
        jArr[i2] = jMo2676v;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        long[] jArr = ((va9) obj).f36816i;
        wa9 wa9Var = new wa9();
        wa9Var.f38455a = jArr;
        wa9Var.f38456b = jArr.length;
        wa9Var.mo3169b(10);
        return wa9Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new va9(new long[0]);
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        long[] jArr = ((va9) obj).f36816i;
        zi1Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo137E(this.f24796b, i2).mo135C(jArr[i2]);
        }
    }
}
