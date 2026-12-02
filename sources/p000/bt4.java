package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bt4 implements Collection, s64 {

    /* JADX INFO: renamed from: k */
    public static final bt4 f3227k = new bt4(wn2.f38991i);

    /* JADX INFO: renamed from: i */
    public final List f3228i;

    /* JADX INFO: renamed from: j */
    public final int f3229j;

    public bt4(List list) {
        this.f3228i = list;
        this.f3229j = list.size();
    }

    /* JADX INFO: renamed from: a */
    public final at4 m1318a() {
        return (at4) this.f3228i.get(0);
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof at4)) {
            return false;
        }
        return this.f3228i.contains((at4) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f3228i.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bt4) {
            return this.f3228i.equals(((bt4) obj).f3228i);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f3228i.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f3228i.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f3228i.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f3229j;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f3228i + ")";
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC0021ak.m328F(this, objArr);
    }
}
