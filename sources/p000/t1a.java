package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t1a extends m1a {

    /* JADX INFO: renamed from: q */
    public static final t1a f33259q;

    /* JADX INFO: renamed from: p */
    public final transient g1a f33260p;

    static {
        x0a x0aVar = g1a.f10361l;
        f33259q = new t1a(r1a.f29790o, p1a.f26653j);
    }

    public t1a(g1a g1aVar, Comparator comparator) {
        super(comparator);
        this.f33260p = g1aVar;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: a */
    public final int mo3908a(Object[] objArr) {
        return this.f33260p.mo3908a(objArr);
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: b */
    public final int mo3278b() {
        return this.f33260p.mo3278b();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iM10017q = m10017q(obj, true);
        g1a g1aVar = this.f33260p;
        if (iM10017q == g1aVar.size()) {
            return null;
        }
        return g1aVar.get(iM10017q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f33260p, obj, this.f20688n) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof o1a) {
            collection = ((o1a) collection).m7794e();
        }
        Comparator comparator = this.f20688n;
        if (!bv4.m1332F(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        x0a x0aVarListIterator = this.f33260p.listIterator(0);
        Iterator it = collection.iterator();
        if (x0aVarListIterator.hasNext()) {
            Object next = it.next();
            Object next2 = x0aVarListIterator.next();
            while (true) {
                try {
                    int iCompare = comparator.compare(next2, next);
                    if (iCompare >= 0) {
                        if (iCompare != 0) {
                            break;
                        }
                        if (!it.hasNext()) {
                            return true;
                        }
                        next = it.next();
                    } else {
                        if (!x0aVarListIterator.hasNext()) {
                            break;
                        }
                        next2 = x0aVarListIterator.next();
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f33260p.mo2732k().listIterator(0);
    }

    @Override // p000.i1a, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            g1a g1aVar = this.f33260p;
            if (g1aVar.size() == set.size()) {
                if (isEmpty()) {
                    return true;
                }
                Comparator comparator = this.f20688n;
                if (!bv4.m1332F(comparator, set)) {
                    return containsAll(set);
                }
                Iterator it = set.iterator();
                try {
                    x0a x0aVarListIterator = g1aVar.listIterator(0);
                    while (x0aVarListIterator.hasNext()) {
                        Object next = x0aVarListIterator.next();
                        Object next2 = it.next();
                        if (next2 == null || comparator.compare(next, next2) != 0) {
                        }
                    }
                    return true;
                } catch (ClassCastException | NoSuchElementException unused) {
                }
            }
        }
        return false;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: f */
    public final int mo3279f() {
        return this.f33260p.mo3279f();
    }

    @Override // p000.m1a, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.f33260p.get(0);
        }
        bf2.m1136e();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iM10016p = m10016p(obj, true) - 1;
        if (iM10016p == -1) {
            return null;
        }
        return this.f33260p.get(iM10016p);
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: h */
    public final kc9 mo3909h() {
        return this.f33260p.listIterator(0);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iM10017q = m10017q(obj, false);
        g1a g1aVar = this.f33260p;
        if (iM10017q == g1aVar.size()) {
            return null;
        }
        return g1aVar.get(iM10017q);
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: i */
    public final Object[] mo3280i() {
        return this.f33260p.mo3280i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f33260p.listIterator(0);
    }

    @Override // p000.i1a
    /* JADX INFO: renamed from: k */
    public final g1a mo4858k() {
        return this.f33260p;
    }

    @Override // p000.m1a, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            bf2.m1136e();
            return null;
        }
        g1a g1aVar = this.f33260p;
        return g1aVar.get(g1aVar.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iM10016p = m10016p(obj, false) - 1;
        if (iM10016p == -1) {
            return null;
        }
        return this.f33260p.get(iM10016p);
    }

    /* JADX INFO: renamed from: p */
    public final int m10016p(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f33260p, obj, this.f20688n);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: q */
    public final int m10017q(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f33260p, obj, this.f20688n);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: r */
    public final t1a m10018r(int i, int i2) {
        g1a g1aVar = this.f33260p;
        if (i == 0) {
            if (i2 == g1aVar.size()) {
                return this;
            }
            i = 0;
        }
        Comparator comparator = this.f20688n;
        return i < i2 ? new t1a(g1aVar.subList(i, i2), comparator) : m1a.m7069o(comparator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f33260p.size();
    }
}
