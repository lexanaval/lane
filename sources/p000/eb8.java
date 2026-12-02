package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eb8 extends ps3 {

    /* JADX INFO: renamed from: l */
    public final transient Object f7439l;

    public eb8(Object obj) {
        this.f7439l = obj;
    }

    @Override // p000.ps3, p000.gs3
    /* JADX INFO: renamed from: a */
    public final ms3 mo2870a() {
        return ms3.m7323n(this.f7439l);
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: b */
    public final int mo2871b(int i, Object[] objArr) {
        objArr[i] = this.f7439l;
        return i + 1;
    }

    @Override // p000.gs3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f7439l.equals(obj);
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return false;
    }

    @Override // p000.ps3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f7439l.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final kc9 iterator() {
        return new g34(this.f7439l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f7439l.toString() + ']';
    }
}
