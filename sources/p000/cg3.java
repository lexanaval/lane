package p000;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cg3 implements List, s64 {

    /* JADX INFO: renamed from: i */
    public final pe5 f4231i = new pe5(16);

    /* JADX INFO: renamed from: j */
    public final ge5 f4232j = new ge5(16);

    /* JADX INFO: renamed from: k */
    public int f4233k = -1;

    /* JADX INFO: renamed from: a */
    public final long m1723a() {
        long jM7554j = ni0.m7554j(Float.POSITIVE_INFINITY, false, false);
        int i = this.f4233k + 1;
        int i2 = this.f4231i.f27194b - 1;
        if (i <= i2) {
            while (true) {
                long jM4052d = this.f4232j.m4052d(i);
                if (zl5.m13035n(jM4052d, jM7554j) < 0) {
                    jM7554j = jM4052d;
                }
                if ((zl5.m13042u(jM7554j) < 0.0f && zl5.m13003C(jM7554j)) || i == i2) {
                    break;
                }
                i++;
            }
        }
        return jM7554j;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: c */
    public final void m1724c(int i, int i2) {
        if (i >= i2) {
            return;
        }
        this.f4231i.m8405m(i, i2);
        this.f4232j.m4053e(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f4233k = -1;
        this.f4231i.m8396d();
        this.f4232j.f10967b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof nb5) && indexOf((nb5) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((nb5) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object objM8399g = this.f4231i.m8399g(i);
        objM8399g.getClass();
        return (nb5) objM8399g;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof nb5)) {
            return -1;
        }
        nb5 nb5Var = (nb5) obj;
        pe5 pe5Var = this.f4231i;
        int i = pe5Var.f27194b - 1;
        if (i < 0) {
            return -1;
        }
        int i2 = 0;
        while (!z14.m12812k(pe5Var.m8399g(i2), nb5Var)) {
            if (i2 == i) {
                return -1;
            }
            i2++;
        }
        return i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f4231i.m8401i();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ag3(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof nb5) {
            nb5 nb5Var = (nb5) obj;
            pe5 pe5Var = this.f4231i;
            for (int i = pe5Var.f27194b - 1; -1 < i; i--) {
                if (z14.m12812k(pe5Var.m8399g(i), nb5Var)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ag3(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f4231i.f27194b;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new bg3(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC0021ak.m328F(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ag3(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
