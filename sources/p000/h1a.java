package p000;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h1a implements Map, Serializable {

    /* JADX INFO: renamed from: j */
    public static final Map.Entry[] f12058j = new Map.Entry[0];

    /* JADX INFO: renamed from: i */
    public transient i1a f12059i;

    @Override // java.util.Map
    /* JADX INFO: renamed from: a */
    public final i1a entrySet() {
        i1a k1aVar = this.f12059i;
        if (k1aVar == null) {
            l1a l1aVar = (l1a) this;
            k1aVar = l1aVar.isEmpty() ? s1a.f31442t : new k1a(l1aVar);
            this.f12059i = k1aVar;
        }
        return k1aVar;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return ((l1a) this).f18952l.contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return ((l1a) this).entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return qu4.m8944A(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((l1a) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        l1a l1aVar = (l1a) this;
        int size = l1aVar.size();
        if (size < 0) {
            fr2.m3618q(ov6.m8185m(size, "size cannot be negative but was: "));
            return null;
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) << 3, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : l1aVar.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
