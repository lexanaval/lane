package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l05 implements Map.Entry, s64 {

    /* JADX INFO: renamed from: i */
    public final Object f18886i;

    /* JADX INFO: renamed from: j */
    public final Object f18887j;

    public l05(Object obj, Object obj2) {
        this.f18886i = obj;
        this.f18887j = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l05)) {
            return false;
        }
        l05 l05Var = (l05) obj;
        return z14.m12812k(this.f18886i, l05Var.f18886i) && z14.m12812k(this.f18887j, l05Var.f18887j);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f18886i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f18887j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f18886i;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f18887j;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f18886i + ", value=" + this.f18887j + ')';
    }
}
