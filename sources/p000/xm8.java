package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xm8 implements Collection, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40623i = 0;

    /* JADX INFO: renamed from: j */
    public final Object f40624j;

    public xm8() {
        int i = zu5.f43951a;
        this.f40624j = new qe5(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f40623i) {
            case 0:
                return ((qe5) this.f40624j).m8702a(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f40623i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.f40623i) {
            case 0:
                ((qe5) this.f40624j).m8703b();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f40623i;
        Object obj2 = this.f40624j;
        switch (b) {
            case 0:
                return ((qe5) obj2).m8704c(obj);
            default:
                return ((xe5) obj2).m12113d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.f40623i;
        Object obj = this.f40624j;
        switch (b) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((qe5) obj).m8704c(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                collection.getClass();
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it2 = collection2.iterator();
                    while (it2.hasNext()) {
                        if (!((xe5) obj).m12113d(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        byte b = this.f40623i;
        Object obj = this.f40624j;
        switch (b) {
            case 0:
                return ((qe5) obj).f28690g == 0;
            default:
                return ((xe5) obj).m12118i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f40623i) {
            case 0:
                return new v93(new se5((qe5) this.f40624j));
            default:
                return fy4.m3764m0(new yp2(this, null, (byte) 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f40623i) {
            case 0:
                return ((qe5) this.f40624j).m8708g(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f40623i) {
            case 0:
                return ((qe5) this.f40624j).m8708g(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.f40623i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f40623i) {
            case 0:
                return ((qe5) this.f40624j).m8710i(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        byte b = this.f40623i;
        Object obj = this.f40624j;
        switch (b) {
            case 0:
                return ((qe5) obj).f28690g;
            default:
                return ((xe5) obj).f40204e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f40623i) {
            case 0:
                break;
            default:
                objArr.getClass();
                break;
        }
        return AbstractC0021ak.m328F(this, objArr);
    }

    public xm8(xe5 xe5Var) {
        this.f40624j = xe5Var;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.f40623i) {
            case 0:
                break;
        }
        return AbstractC0021ak.m327E(this);
    }
}
