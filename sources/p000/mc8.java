package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mc8 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: i */
    public final Comparable f22011i;

    /* JADX INFO: renamed from: j */
    public Object f22012j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lc8 f22013k;

    public mc8(lc8 lc8Var, Comparable comparable, Object obj) {
        this.f22013k = lc8Var;
        this.f22011i = comparable;
        this.f22012j = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f22011i.compareTo(((mc8) obj).f22011i);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f22011i;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f22012j;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f22011i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f22012j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f22011i;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f22012j;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f22013k.m6729c();
        Object obj2 = this.f22012j;
        this.f22012j = obj;
        return obj2;
    }

    public final String toString() {
        return this.f22011i + "=" + this.f22012j;
    }
}
