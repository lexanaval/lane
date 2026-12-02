package p000;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r05 implements Map, s64 {

    /* JADX INFO: renamed from: i */
    public final xe5 f29679i;

    /* JADX INFO: renamed from: j */
    public zp2 f29680j;

    /* JADX INFO: renamed from: k */
    public zp2 f29681k;

    /* JADX INFO: renamed from: l */
    public xm8 f29682l;

    public r05(xe5 xe5Var) {
        this.f29679i = xe5Var;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f29679i.m12112c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f29679i.m12113d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        zp2 zp2Var = this.f29680j;
        if (zp2Var != null) {
            return zp2Var;
        }
        zp2 zp2Var2 = new zp2(this.f29679i, (byte) 0);
        this.f29680j = zp2Var2;
        return zp2Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r05.class != obj.getClass()) {
            return false;
        }
        return this.f29679i.equals(((r05) obj).f29679i);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f29679i.m12116g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f29679i.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f29679i.m12118i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        zp2 zp2Var = this.f29681k;
        if (zp2Var != null) {
            return zp2Var;
        }
        zp2 zp2Var2 = new zp2(this.f29679i, (byte) 1);
        this.f29681k = zp2Var2;
        return zp2Var2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f29679i.f40204e;
    }

    public final String toString() {
        return this.f29679i.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        xm8 xm8Var = this.f29682l;
        if (xm8Var != null) {
            return xm8Var;
        }
        xm8 xm8Var2 = new xm8(this.f29679i);
        this.f29682l = xm8Var2;
        return xm8Var2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
