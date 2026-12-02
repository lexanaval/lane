package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gn2 implements fn2 {

    /* JADX INFO: renamed from: i */
    public final int f11509i;

    /* JADX INFO: renamed from: j */
    public int f11510j = -1;

    /* JADX INFO: renamed from: k */
    public int f11511k = -1;

    public gn2(int i) {
        this.f11509i = i;
    }

    @Override // p000.fn2
    /* JADX INFO: renamed from: e */
    public final boolean mo2252e(CharSequence charSequence, int i, int i2, y99 y99Var) {
        int i3 = this.f11509i;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.f11510j = i;
        this.f11511k = i2;
        return false;
    }

    @Override // p000.fn2
    /* JADX INFO: renamed from: c */
    public final Object mo2250c() {
        return this;
    }
}
