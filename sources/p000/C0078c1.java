package p000;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: c1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0078c1 extends AbstractC0117d1 implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public final AbstractC0117d1 f3518i;

    /* JADX INFO: renamed from: j */
    public final int f3519j;

    /* JADX INFO: renamed from: k */
    public final int f3520k;

    public C0078c1(AbstractC0117d1 abstractC0117d1, int i, int i2) {
        this.f3518i = abstractC0117d1;
        this.f3519j = i;
        C0823w5.m11378n(i, i2, abstractC0117d1.mo34a());
        this.f3520k = i2 - i;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f3520k;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f3520k;
        if (i < 0 || i >= i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.f3518i.get(this.f3519j + i);
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final List subList(int i, int i2) {
        C0823w5.m11378n(i, i2, this.f3520k);
        int i3 = this.f3519j;
        return new C0078c1(this.f3518i, i + i3, i3 + i2);
    }
}
