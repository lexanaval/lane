package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ne5 implements List, u64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23722i;

    /* JADX INFO: renamed from: j */
    public final Object f23723j;

    public /* synthetic */ ne5(Object obj, byte b) {
        this.f23722i = b;
        this.f23723j = obj;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                pe5 pe5Var = (pe5) obj2;
                if (i < 0 || i > (i2 = pe5Var.f27194b)) {
                    pe5Var.m8409q(i);
                    throw null;
                }
                int i3 = i2 + 1;
                Object[] objArr = pe5Var.f27193a;
                if (objArr.length < i3) {
                    pe5Var.m8406n(i3, objArr);
                }
                Object[] objArr2 = pe5Var.f27193a;
                int i4 = pe5Var.f27194b;
                if (i != i4) {
                    r00.m9109r(i + 1, i, i4, objArr2, objArr2);
                }
                objArr2[i] = obj;
                pe5Var.f27194b++;
                return;
            default:
                ((kf5) obj2).m6247a(i, obj);
                return;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                collection.getClass();
                pe5 pe5Var = (pe5) obj;
                if (i < 0 || i > pe5Var.f27194b) {
                    pe5Var.m8409q(i);
                    throw null;
                }
                int i2 = 0;
                if (collection.isEmpty()) {
                    return false;
                }
                int size = collection.size() + pe5Var.f27194b;
                Object[] objArr = pe5Var.f27193a;
                if (objArr.length < size) {
                    pe5Var.m8406n(size, objArr);
                }
                Object[] objArr2 = pe5Var.f27193a;
                if (i != pe5Var.f27194b) {
                    r00.m9109r(collection.size() + i, i, pe5Var.f27194b, objArr2, objArr2);
                }
                for (Object obj2 : collection) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    objArr2[i2 + i] = obj2;
                    i2 = i3;
                }
                pe5Var.f27194b = collection.size() + pe5Var.f27194b;
                return true;
            default:
                return ((kf5) obj).m6251e(i, collection);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                ((pe5) obj).m8396d();
                break;
            default:
                ((kf5) obj).m6253g();
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                return ((pe5) obj2).m8397e(obj);
            default:
                return ((kf5) obj2).m6254h(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                collection.getClass();
                pe5 pe5Var = (pe5) obj;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!pe5Var.m8397e(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                kf5 kf5Var = (kf5) obj;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!kf5Var.m6254h(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                bp5.m1241a(i, this);
                return ((pe5) obj).m8399g(i);
            default:
                lf5.m6802a(i, this);
                return ((kf5) obj).f17776i[i];
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                return ((pe5) obj2).m8400h(obj);
            default:
                return ((kf5) obj2).m6255i(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                return ((pe5) obj).m8401i();
            default:
                return ((kf5) obj).f17778k == 0;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f23722i) {
            case 0:
                return new me5(this, 0, (byte) 0);
            default:
                return new me5(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                pe5 pe5Var = (pe5) obj2;
                Object[] objArr = pe5Var.f27193a;
                int i = pe5Var.f27194b - 1;
                if (obj == null) {
                    while (-1 < i) {
                        if (objArr[i] != null) {
                            i--;
                        }
                    }
                    return -1;
                }
                while (-1 < i) {
                    if (!obj.equals(objArr[i])) {
                        i--;
                    }
                }
                return -1;
                return i;
            default:
                kf5 kf5Var = (kf5) obj2;
                Object[] objArr2 = kf5Var.f17776i;
                for (int i2 = kf5Var.f17778k - 1; i2 >= 0; i2--) {
                    if (z14.m12812k(obj, objArr2[i2])) {
                        return i2;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f23722i) {
            case 0:
                return new me5(this, 0, (byte) 0);
            default:
                return new me5(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                bp5.m1241a(i, this);
                return ((pe5) obj).m8404l(i);
            default:
                lf5.m6802a(i, this);
                return ((kf5) obj).m6257k(i);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                collection.getClass();
                pe5 pe5Var = (pe5) obj;
                int i = pe5Var.f27194b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    pe5Var.m8403k(it.next());
                }
                return i != pe5Var.f27194b;
            default:
                kf5 kf5Var = (kf5) obj;
                if (!collection.isEmpty()) {
                    int i2 = kf5Var.f17778k;
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        kf5Var.m6256j(it2.next());
                    }
                    if (i2 != kf5Var.f17778k) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                collection.getClass();
                pe5 pe5Var = (pe5) obj;
                int i = pe5Var.f27194b;
                Object[] objArr = pe5Var.f27193a;
                for (int i2 = i - 1; -1 < i2; i2--) {
                    if (!collection.contains(objArr[i2])) {
                        pe5Var.m8404l(i2);
                    }
                }
                return i != pe5Var.f27194b;
            default:
                kf5 kf5Var = (kf5) obj;
                int i3 = kf5Var.f17778k;
                for (int i4 = i3 - 1; -1 < i4; i4--) {
                    if (!collection.contains(kf5Var.f17776i[i4])) {
                        kf5Var.m6257k(i4);
                    }
                }
                return i3 != kf5Var.f17778k;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                bp5.m1241a(i, this);
                return ((pe5) obj2).m8407o(i, obj);
            default:
                lf5.m6802a(i, this);
                Object[] objArr = ((kf5) obj2).f17776i;
                Object obj3 = objArr[i];
                objArr[i] = obj;
                return obj3;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                return ((pe5) obj).f27194b;
            default:
                return ((kf5) obj).f17778k;
        }
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.f23722i) {
            case 0:
                bp5.m1242b(i, i2, this);
                return new oe5(this, i, i2, (byte) 0);
            default:
                lf5.m6803b(i, i2, this);
                return new oe5(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f23722i) {
            case 0:
                objArr.getClass();
                break;
        }
        return AbstractC0021ak.m328F(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f23722i) {
            case 0:
                break;
        }
        return AbstractC0021ak.m327E(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.f23722i) {
            case 0:
                return new me5(this, i, (byte) 0);
            default:
                return new me5(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                return ((pe5) obj2).m8403k(obj);
            default:
                return ((kf5) obj2).m6256j(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.f23722i;
        Object obj2 = this.f23723j;
        switch (b) {
            case 0:
                ((pe5) obj2).m8393a(obj);
                break;
            default:
                ((kf5) obj2).m6248b(obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.f23722i;
        Object obj = this.f23723j;
        switch (b) {
            case 0:
                collection.getClass();
                pe5 pe5Var = (pe5) obj;
                int i = pe5Var.f27194b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    pe5Var.m8393a(it.next());
                }
                return i != pe5Var.f27194b;
            default:
                kf5 kf5Var = (kf5) obj;
                return kf5Var.m6251e(kf5Var.f17778k, collection);
        }
    }
}
