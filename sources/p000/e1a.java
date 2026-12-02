package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e1a extends g1a {

    /* JADX INFO: renamed from: m */
    public final transient g1a f7042m;

    public e1a(g1a g1aVar) {
        super((byte) 1);
        this.f7042m = g1aVar;
    }

    @Override // p000.g1a, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f7042m.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        g1a g1aVar = this.f7042m;
        jt4.m5847C(i, g1aVar.size());
        return g1aVar.get((g1aVar.size() - 1) - i);
    }

    @Override // p000.g1a, java.util.List
    public final int indexOf(Object obj) {
        g1a g1aVar = this.f7042m;
        int iLastIndexOf = g1aVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (g1aVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p000.g1a
    /* JADX INFO: renamed from: k */
    public final g1a mo2732k() {
        return this.f7042m;
    }

    @Override // p000.g1a, java.util.List
    /* JADX INFO: renamed from: l */
    public final g1a subList(int i, int i2) {
        g1a g1aVar = this.f7042m;
        jt4.m5851G(i, i2, g1aVar.size());
        return g1aVar.subList(g1aVar.size() - i2, g1aVar.size() - i).mo2732k();
    }

    @Override // p000.g1a, java.util.List
    public final int lastIndexOf(Object obj) {
        g1a g1aVar = this.f7042m;
        int iIndexOf = g1aVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (g1aVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7042m.size();
    }
}
