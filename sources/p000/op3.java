package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class op3 implements InterfaceC0445lz, ni9 {

    /* JADX INFO: renamed from: i */
    public int f26039i;

    /* JADX INFO: renamed from: j */
    public int f26040j;

    /* JADX INFO: renamed from: k */
    public Object f26041k;

    public op3(int i, int i2, ze2 ze2Var) {
        this.f26039i = i;
        this.f26040j = i2;
        this.f26041k = new s58(new cx2(i, i2, ze2Var));
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((s58) this.f26041k).mo1729h(j, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: i */
    public final Object mo6716i() {
        return ((InterfaceC0445lz) this.f26041k).mo6716i();
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: j */
    public final void mo6717j(int i, Object obj) {
        ((InterfaceC0445lz) this.f26041k).mo6717j(i + (this.f26040j == 0 ? this.f26039i : 0), obj);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: k */
    public final void mo6718k(Object obj) {
        this.f26040j++;
        ((InterfaceC0445lz) this.f26041k).mo6718k(obj);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: l */
    public final void mo6719l() {
        ((InterfaceC0445lz) this.f26041k).mo6719l();
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: m */
    public final void mo6720m(int i, int i2, int i3) {
        int i4 = this.f26040j == 0 ? this.f26039i : 0;
        ((InterfaceC0445lz) this.f26041k).mo6720m(i + i4, i2 + i4, i3);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: n */
    public final void mo6721n(int i, int i2) {
        ((InterfaceC0445lz) this.f26041k).mo6721n(i + (this.f26040j == 0 ? this.f26039i : 0), i2);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: o */
    public final void mo6722o() {
        if (this.f26040j <= 0) {
            xi1.m12177a("OffsetApplier up called with no corresponding down");
        }
        this.f26040j--;
        ((InterfaceC0445lz) this.f26041k).mo6722o();
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: p */
    public final void mo6723p(int i, Object obj) {
        ((InterfaceC0445lz) this.f26041k).mo6723p(i + (this.f26040j == 0 ? this.f26039i : 0), obj);
    }

    @Override // p000.ni9
    /* JADX INFO: renamed from: r */
    public final int mo7583r() {
        return this.f26040j;
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: s */
    public final void mo7028s(m83 m83Var, Object obj) {
        ((InterfaceC0445lz) this.f26041k).mo7028s(m83Var, obj);
    }

    @Override // p000.ni9
    /* JADX INFO: renamed from: t */
    public final int mo7584t() {
        return this.f26039i;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((s58) this.f26041k).mo1730u(j, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    public op3() {
        this.f26041k = new op3[256];
        this.f26039i = 0;
        this.f26040j = 0;
    }

    public op3(int i, int i2, w73 w73Var) {
        this.f26039i = i;
        this.f26040j = i2;
        this.f26041k = w73Var;
    }
}
