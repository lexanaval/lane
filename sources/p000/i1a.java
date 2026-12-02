package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1a extends i0a implements Set {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f13622m = 0;

    /* JADX INFO: renamed from: l */
    public transient g1a f13623l;

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof i1a) && (this instanceof s1a) && (((i1a) obj) instanceof s1a) && ((s1a) this).f31444o != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return size() == set.size() && containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return qu4.m8944A(this);
    }

    /* JADX INFO: renamed from: k */
    public g1a mo4858k() {
        g1a g1aVar = this.f13623l;
        if (g1aVar != null) {
            return g1aVar;
        }
        g1a g1aVarMo4859l = mo4859l();
        this.f13623l = g1aVarMo4859l;
        return g1aVarMo4859l;
    }

    /* JADX INFO: renamed from: l */
    public g1a mo4859l() {
        Object[] array = toArray(i0a.f13592k);
        x0a x0aVar = g1a.f10361l;
        return g1a.m3906m(array.length, array);
    }
}
