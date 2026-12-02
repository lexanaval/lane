package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class na9 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final na9 f23489c = new na9(oa9.f25124a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        return ((la9) obj).f19474i.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        ma9 ma9Var = (ma9) obj;
        ma9Var.getClass();
        byte bMo2680z = yi1Var.mo2662e(this.f24796b, i).mo2680z();
        ma9Var.mo3169b(ma9Var.mo3170d() + 1);
        byte[] bArr = ma9Var.f21130a;
        int i2 = ma9Var.f21131b;
        ma9Var.f21131b = i2 + 1;
        bArr[i2] = bMo2680z;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        byte[] bArr = ((la9) obj).f19474i;
        ma9 ma9Var = new ma9();
        ma9Var.f21130a = bArr;
        ma9Var.f21131b = bArr.length;
        ma9Var.mo3169b(10);
        return ma9Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new la9(new byte[0]);
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        byte[] bArr = ((la9) obj).f19474i;
        zi1Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo137E(this.f24796b, i2).mo156k(bArr[i2]);
        }
    }
}
