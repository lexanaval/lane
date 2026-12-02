package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n0a extends o0a {

    /* JADX INFO: renamed from: m */
    public final transient int f23096m;

    /* JADX INFO: renamed from: n */
    public final transient int f23097n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ o0a f23098o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0a(o0a o0aVar, int i, int i2) {
        super((byte) 0);
        this.f23098o = o0aVar;
        this.f23096m = i;
        this.f23097n = i2;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: c */
    public final Object[] mo4816c() {
        return this.f23098o.mo4816c();
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: f */
    public final int mo3279f() {
        return this.f23098o.mo3279f() + this.f23096m;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: g */
    public final int mo4817g() {
        return this.f23098o.mo3279f() + this.f23096m + this.f23097n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bz4.m1409w(i, this.f23097n);
        return this.f23098o.get(i + this.f23096m);
    }

    @Override // p000.o0a, java.util.List
    /* JADX INFO: renamed from: l */
    public final o0a subList(int i, int i2) {
        bz4.m1410x(i, i2, this.f23097n);
        int i3 = this.f23096m;
        return this.f23098o.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23097n;
    }
}
