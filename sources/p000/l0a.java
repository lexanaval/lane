package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l0a extends o0a {

    /* JADX INFO: renamed from: m */
    public final transient o0a f18896m;

    public l0a(o0a o0aVar) {
        super((byte) 0);
        this.f18896m = o0aVar;
    }

    @Override // p000.o0a, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f18896m.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        o0a o0aVar = this.f18896m;
        bz4.m1409w(i, o0aVar.size());
        return o0aVar.get((o0aVar.size() - 1) - i);
    }

    @Override // p000.o0a, java.util.List
    public final int indexOf(Object obj) {
        o0a o0aVar = this.f18896m;
        int iLastIndexOf = o0aVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (o0aVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p000.o0a
    /* JADX INFO: renamed from: k */
    public final o0a mo6442k() {
        return this.f18896m;
    }

    @Override // p000.o0a, java.util.List
    /* JADX INFO: renamed from: l */
    public final o0a subList(int i, int i2) {
        o0a o0aVar = this.f18896m;
        bz4.m1410x(i, i2, o0aVar.size());
        return o0aVar.subList(o0aVar.size() - i2, o0aVar.size() - i).mo6442k();
    }

    @Override // p000.o0a, java.util.List
    public final int lastIndexOf(Object obj) {
        o0a o0aVar = this.f18896m;
        int iIndexOf = o0aVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (o0aVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18896m.size();
    }
}
