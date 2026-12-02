package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k00 implements Set {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ n00 f17096i;

    public k00(n00 n00Var) {
        this.f17096i = n00Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f17096i.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f17096i.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f17096i.m7388j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        n00 n00Var = this.f17096i;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return n00Var.f9090k == set.size() && n00Var.m7388j(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        n00 n00Var = this.f17096i;
        int iHashCode = 0;
        for (int i = n00Var.f9090k - 1; i >= 0; i--) {
            Object objM3377f = n00Var.m3377f(i);
            iHashCode += objM3377f == null ? 0 : objM3377f.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f17096i.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new j00(this.f17096i, (byte) 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        n00 n00Var = this.f17096i;
        int iM3375d = n00Var.m3375d(obj);
        if (iM3375d < 0) {
            return false;
        }
        n00Var.m3378g(iM3375d);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f17096i.m7389k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        n00 n00Var = this.f17096i;
        int i = n00Var.f9090k;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(n00Var.m3377f(i2))) {
                n00Var.m3378g(i2);
            }
        }
        return i != n00Var.f9090k;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f17096i.f9090k;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        n00 n00Var = this.f17096i;
        int i = n00Var.f9090k;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = n00Var.m3377f(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        n00 n00Var = this.f17096i;
        int i = n00Var.f9090k;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = n00Var.m3377f(i2);
        }
        return objArr;
    }
}
