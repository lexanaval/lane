package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class os3 implements Map, Serializable {

    /* JADX INFO: renamed from: i */
    public transient ps3 f26171i;

    /* JADX INFO: renamed from: j */
    public transient ps3 f26172j;

    /* JADX INFO: renamed from: k */
    public transient gs3 f26173k;

    /* JADX INFO: renamed from: a */
    public static os3 m8130a(Map map) {
        if ((map instanceof os3) && !(map instanceof SortedMap)) {
            return (os3) map;
        }
        Set setEntrySet = map.entrySet();
        C0950zl c0950zl = new C0950zl(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        c0950zl.mo2453l(setEntrySet);
        return c0950zl.m12993d(true);
    }

    /* JADX INFO: renamed from: c */
    public abstract hl7 mo3001c();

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
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    public abstract il7 mo3002d();

    /* JADX INFO: renamed from: e */
    public gs3 mo6329e() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ps3 ps3Var = this.f26171i;
        if (ps3Var != null) {
            return ps3Var;
        }
        hl7 hl7VarMo3001c = mo3001c();
        this.f26171i = hl7VarMo3001c;
        return hl7VarMo3001c;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return ((ps3) entrySet()).equals(((Map) obj).entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f */
    public gs3 values() {
        gs3 gs3Var = this.f26173k;
        if (gs3Var != null) {
            return gs3Var;
        }
        gs3 gs3VarMo6329e = mo6329e();
        this.f26173k = gs3VarMo6329e;
        return gs3VarMo6329e;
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
        ps3 ps3VarMo3001c = this.f26171i;
        if (ps3VarMo3001c == null) {
            ps3VarMo3001c = mo3001c();
            this.f26171i = ps3VarMo3001c;
        }
        Iterator it = ps3VarMo3001c.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ps3 ps3Var = this.f26172j;
        if (ps3Var != null) {
            return ps3Var;
        }
        il7 il7VarMo3002d = mo3002d();
        this.f26172j = il7VarMo3002d;
        return il7VarMo3002d;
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
        int size = size();
        j15.m5454j(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) << 3, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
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
