package p000;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = w54.class)
public final class u54 extends b54 implements Map<String, b54>, s64 {
    public static final t54 Companion = new t54();

    /* JADX INFO: renamed from: i */
    public final Map f35127i;

    public u54(Map map) {
        map.getClass();
        this.f35127i = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 compute(String str, BiFunction<? super String, ? super b54, ? extends b54> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 computeIfAbsent(String str, Function<? super String, ? extends b54> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 computeIfPresent(String str, BiFunction<? super String, ? super b54, ? extends b54> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f35127i.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof b54)) {
            return false;
        }
        return this.f35127i.containsValue((b54) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, b54>> entrySet() {
        return this.f35127i.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return z14.m12812k(this.f35127i, obj);
    }

    @Override // java.util.Map
    public final b54 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (b54) this.f35127i.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f35127i.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f35127i.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f35127i.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 merge(String str, b54 b54Var, BiFunction<? super b54, ? super b54, ? extends b54> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 put(String str, b54 b54Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends b54> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 putIfAbsent(String str, b54 b54Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final b54 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ b54 replace(String str, b54 b54Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super b54, ? extends b54> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f35127i.size();
    }

    public final String toString() {
        return xb1.m12066q0(this.f35127i.entrySet(), ",", "{", "}", new q24((byte) 7), 24);
    }

    @Override // java.util.Map
    public final Collection<b54> values() {
        return this.f35127i.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, b54 b54Var, b54 b54Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
