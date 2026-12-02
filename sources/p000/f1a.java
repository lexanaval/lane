package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f1a extends g1a {

    /* JADX INFO: renamed from: m */
    public final transient int f8728m;

    /* JADX INFO: renamed from: n */
    public final transient int f8729n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ g1a f8730o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1a(g1a g1aVar, int i, int i2) {
        super((byte) 1);
        this.f8730o = g1aVar;
        this.f8728m = i;
        this.f8729n = i2;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: b */
    public final int mo3278b() {
        return this.f8730o.mo3279f() + this.f8728m + this.f8729n;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: f */
    public final int mo3279f() {
        return this.f8730o.mo3279f() + this.f8728m;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jt4.m5847C(i, this.f8729n);
        return this.f8730o.get(i + this.f8728m);
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: i */
    public final Object[] mo3280i() {
        return this.f8730o.mo3280i();
    }

    @Override // p000.g1a, java.util.List
    /* JADX INFO: renamed from: l */
    public final g1a subList(int i, int i2) {
        jt4.m5851G(i, i2, this.f8729n);
        int i3 = this.f8728m;
        return this.f8730o.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8729n;
    }
}
