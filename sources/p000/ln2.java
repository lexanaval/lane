package p000;

import android.text.InputFilter;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ln2 extends ld0 {

    /* JADX INFO: renamed from: T */
    public final kn2 f20091T;

    public ln2(C0297hy c0297hy) {
        this.f20091T = new kn2(c0297hy);
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: K */
    public final void mo6345K(boolean z) {
        if (vm2.m11069d()) {
            this.f20091T.mo6345K(z);
        }
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: M */
    public final void mo6346M(boolean z) {
        boolean zM11069d = vm2.m11069d();
        kn2 kn2Var = this.f20091T;
        if (zM11069d) {
            kn2Var.mo6346M(z);
        } else {
            kn2Var.f18314V = z;
        }
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: z */
    public final InputFilter[] mo6348z(InputFilter[] inputFilterArr) {
        return !vm2.m11069d() ? inputFilterArr : this.f20091T.mo6348z(inputFilterArr);
    }
}
