package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nv0 implements pm5 {

    /* JADX INFO: renamed from: a */
    public final qt2 f24429a;

    public nv0(qt2 qt2Var) {
        this.f24429a = qt2Var;
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: a */
    public final sj1 mo43a() {
        return this.f24429a.mo3282a();
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: b */
    public final vy5 mo44b() {
        return this.f24429a.mo3283b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nv0) {
            return this.f24429a.equals(((nv0) obj).f24429a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24429a.hashCode();
    }

    public final String toString() {
        return "BasicFormatStructure(" + this.f24429a + ')';
    }
}
