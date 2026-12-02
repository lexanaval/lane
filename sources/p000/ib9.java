package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ib9 extends o37 {

    /* JADX INFO: renamed from: c */
    public static final ib9 f14200c = new ib9(jb9.f15992a);

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        return ((gb9) obj).f10833i.length;
    }

    @Override // p000.vb1, p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        hb9 hb9Var = (hb9) obj;
        hb9Var.getClass();
        short sMo2655B = yi1Var.mo2662e(this.f24796b, i).mo2655B();
        hb9Var.mo3169b(hb9Var.mo3170d() + 1);
        short[] sArr = hb9Var.f12504a;
        int i2 = hb9Var.f12505b;
        hb9Var.f12505b = i2 + 1;
        sArr[i2] = sMo2655B;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        short[] sArr = ((gb9) obj).f10833i;
        hb9 hb9Var = new hb9();
        hb9Var.f12504a = sArr;
        hb9Var.f12505b = sArr.length;
        hb9Var.mo3169b(10);
        return hb9Var;
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: o */
    public final Object mo3668o() {
        return new gb9(new short[0]);
    }

    @Override // p000.o37
    /* JADX INFO: renamed from: p */
    public final void mo3669p(zi1 zi1Var, Object obj, int i) {
        short[] sArr = ((gb9) obj).f10833i;
        zi1Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo137E(this.f24796b, i2).mo154i(sArr[i2]);
        }
    }
}
