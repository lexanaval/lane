package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class il7 extends ps3 {

    /* JADX INFO: renamed from: l */
    public final transient os3 f14747l;

    /* JADX INFO: renamed from: m */
    public final transient jl7 f14748m;

    public il7(os3 os3Var, jl7 jl7Var) {
        this.f14747l = os3Var;
        this.f14748m = jl7Var;
    }

    @Override // p000.ps3, p000.gs3
    /* JADX INFO: renamed from: a */
    public final ms3 mo2870a() {
        return this.f14748m;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: b */
    public final int mo2871b(int i, Object[] objArr) {
        return this.f14748m.mo2871b(i, objArr);
    }

    @Override // p000.gs3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f14747l.get(obj) != null;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public final kc9 iterator() {
        return this.f14748m.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f14747l.size();
    }
}
