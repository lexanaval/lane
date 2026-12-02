package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q81 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final q81 f28494c = new q81(w81.f38348a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        k81 k81Var = (k81) obj;
        k81Var.getClass();
        char cMo2666k = yi1Var.mo2666k(this.f24796b, i);
        k81Var.mo3169b(k81Var.mo3170d() + 1);
        char[] cArr = k81Var.f17407a;
        int i2 = k81Var.f17408b;
        k81Var.f17408b = i2 + 1;
        cArr[i2] = cMo2666k;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        k81 k81Var = new k81();
        k81Var.f17407a = cArr;
        k81Var.f17408b = cArr.length;
        k81Var.mo3169b(10);
        return k81Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new char[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        zi1Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo171z(this.f24796b, i2, cArr[i2]);
        }
    }
}
