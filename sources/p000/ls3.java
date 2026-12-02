package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ls3 extends AbstractC0117d1 {

    /* JADX INFO: renamed from: i */
    public final AbstractC0336j1 f20324i;

    /* JADX INFO: renamed from: j */
    public final int f20325j;

    /* JADX INFO: renamed from: k */
    public final int f20326k;

    public ls3(AbstractC0336j1 abstractC0336j1, int i, int i2) {
        this.f20324i = abstractC0336j1;
        this.f20325j = i;
        gp4.m4241j(i, i2, abstractC0336j1.mo34a());
        this.f20326k = i2 - i;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f20326k;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gp4.m4239h(i, this.f20326k);
        return this.f20324i.get(this.f20325j + i);
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final List subList(int i, int i2) {
        gp4.m4241j(i, i2, this.f20326k);
        int i3 = this.f20325j;
        return new ls3(this.f20324i, i + i3, i3 + i2);
    }
}
