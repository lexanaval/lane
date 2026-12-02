package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sa9 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final sa9 f32043c = new sa9(ta9.f33624a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        return ((qa9) obj).f28565i.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        ra9 ra9Var = (ra9) obj;
        ra9Var.getClass();
        int iMo2669o = yi1Var.mo2662e(this.f24796b, i).mo2669o();
        ra9Var.mo3169b(ra9Var.mo3170d() + 1);
        int[] iArr = ra9Var.f30232a;
        int i2 = ra9Var.f30233b;
        ra9Var.f30233b = i2 + 1;
        iArr[i2] = iMo2669o;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        int[] iArr = ((qa9) obj).f28565i;
        ra9 ra9Var = new ra9();
        ra9Var.f30232a = iArr;
        ra9Var.f30233b = iArr.length;
        ra9Var.mo3169b(10);
        return ra9Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new qa9(new int[0]);
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        int[] iArr = ((qa9) obj).f28565i;
        zi1Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo137E(this.f24796b, i2).mo133A(iArr[i2]);
        }
    }
}
