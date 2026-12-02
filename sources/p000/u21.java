package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u21 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final u21 f34992c = new u21(b41.f2048a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        o21 o21Var = (o21) obj;
        o21Var.getClass();
        byte bMo2667m = yi1Var.mo2667m(this.f24796b, i);
        o21Var.mo3169b(o21Var.mo3170d() + 1);
        byte[] bArr = o21Var.f24723a;
        int i2 = o21Var.f24724b;
        o21Var.f24724b = i2 + 1;
        bArr[i2] = bMo2667m;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        o21 o21Var = new o21();
        o21Var.f24723a = bArr;
        o21Var.f24724b = bArr.length;
        o21Var.mo3169b(10);
        return o21Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new byte[0];
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        zi1Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo164s(this.f24796b, i2, bArr[i2]);
        }
    }
}
