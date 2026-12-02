package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h04 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final h04 f11984c = new h04(v04.f36362a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        g04 g04Var = (g04) obj;
        g04Var.getClass();
        int iMo2673s = yi1Var.mo2673s(this.f24796b, i);
        g04Var.mo3169b(g04Var.mo3170d() + 1);
        int[] iArr = g04Var.f10301a;
        int i2 = g04Var.f10302b;
        g04Var.f10302b = i2 + 1;
        iArr[i2] = iMo2673s;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        g04 g04Var = new g04();
        g04Var.f10301a = iArr;
        g04Var.f10302b = iArr.length;
        g04Var.mo3169b(10);
        return g04Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new int[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        zi1Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo169x(i2, iArr[i2], this.f24796b);
        }
    }
}
