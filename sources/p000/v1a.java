package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v1a extends i1a {

    /* JADX INFO: renamed from: n */
    public final transient Object f36433n;

    public v1a(Object obj) {
        super((byte) 1);
        this.f36433n = obj;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: a */
    public final int mo3908a(Object[] objArr) {
        objArr[0] = this.f36433n;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f36433n.equals(obj);
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: h */
    public final kc9 mo3909h() {
        return new n1a(this.f36433n);
    }

    @Override // p000.i1a, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f36433n.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new n1a(this.f36433n);
    }

    @Override // p000.i1a
    /* JADX INFO: renamed from: k */
    public final g1a mo4858k() {
        Object[] objArr = {this.f36433n};
        for (int i = 0; i < 1; i++) {
            x0a x0aVar = g1a.f10361l;
            if (objArr[i] == null) {
                fr2.m3614m(ov6.m8185m(i, "at index "));
                return null;
            }
        }
        return g1a.m3906m(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return ml1.m7224l("[", this.f36433n.toString(), "]");
    }
}
