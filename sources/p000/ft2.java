package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ft2 implements Map.Entry, s64 {

    /* JADX INFO: renamed from: i */
    public final ln4 f9971i;

    /* JADX INFO: renamed from: j */
    public final pn4 f9972j;

    /* JADX INFO: renamed from: k */
    public ft2 f9973k;

    /* JADX INFO: renamed from: l */
    public ft2 f9974l;

    /* JADX INFO: renamed from: m */
    public boolean f9975m;

    public ft2(ln4 ln4Var, pn4 pn4Var) {
        this.f9971i = ln4Var;
        this.f9972j = pn4Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ft2) {
            ft2 ft2Var = (ft2) obj;
            return this.f9971i.equals(ft2Var.f9971i) && this.f9972j == ft2Var.f9972j;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9971i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f9972j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f9972j.hashCode() + (this.f9971i.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.f9971i + ", value=" + this.f9972j + ')';
    }
}
