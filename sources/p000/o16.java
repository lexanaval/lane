package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class o16 implements Map, s64 {

    /* JADX INFO: renamed from: k */
    public static final o16 f24674k = new o16(s89.f31799e, 0);

    /* JADX INFO: renamed from: i */
    public final s89 f24675i;

    /* JADX INFO: renamed from: j */
    public final int f24676j;

    public o16(s89 s89Var, int i) {
        this.f24675i = s89Var;
        this.f24676j = i;
    }

    /* JADX INFO: renamed from: a */
    public q16 mo7400a() {
        return new q16(this);
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ q16 mo7401c() {
        return mo7400a();
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f24675i.m9684d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set setEntrySet = entrySet();
        if (setEntrySet.isEmpty()) {
            return false;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (z14.m12812k(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final o16 m7793d(Object obj, yo4 yo4Var) {
        xa1 xa1VarM9700u = this.f24675i.m9700u(obj != null ? obj.hashCode() : 0, 0, obj, yo4Var);
        return xa1VarM9700u == null ? this : new o16((s89) xa1VarM9700u.f40004k, this.f24676j + (xa1VarM9700u.f40003j ? 1 : 0));
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new v16(this, (byte) 0);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.f24676j != map.size()) {
            return false;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : setEntrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (!z14.m12812k(value, obj2) || (obj2 == null && !containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f24675i.m9687g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f24676j == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new v16(this, (byte) 1);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f24676j;
    }

    public final String toString() {
        return xb1.m12066q0(entrySet(), ", ", "{", "}", new m41(this, (byte) 3), 24);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new a15(this, (byte) 1);
    }
}
