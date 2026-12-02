package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w37 implements Collection, s64 {

    /* JADX INFO: renamed from: i */
    public Object[] f38083i;

    /* JADX INFO: renamed from: j */
    public int f38084j;

    /* JADX INFO: renamed from: a */
    public final void m11332a(cc1 cc1Var) {
        Object[] objArrCopyOf = this.f38083i;
        if (objArrCopyOf == null) {
            objArrCopyOf = new Object[8];
        } else {
            int i = this.f38084j;
            if (i == objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i << 1);
            }
        }
        this.f38083i = objArrCopyOf;
        int i2 = this.f38084j;
        this.f38084j = i2 + 1;
        objArrCopyOf[i2] = cc1Var;
        lq4.m6955p(i2, objArrCopyOf);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f38083i = null;
        this.f38084j = 0;
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        Object[] objArr = this.f38083i;
        if (objArr != null) {
            return r00.m9097l(objArr, obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            Object[] objArr = this.f38083i;
            if (!(objArr != null ? r00.m9097l(objArr, obj) : false)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f38084j == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0002a1(this, (byte) 2);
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
        return this.f38084j;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return AbstractC0021ak.m328F(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }
}
