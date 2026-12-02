package p000;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pm8 implements List, u64 {

    /* JADX INFO: renamed from: i */
    public final de8 f27522i;

    /* JADX INFO: renamed from: j */
    public final int f27523j;

    /* JADX INFO: renamed from: k */
    public int f27524k;

    /* JADX INFO: renamed from: l */
    public int f27525l;

    public pm8(de8 de8Var, int i, int i2) {
        this.f27522i = de8Var;
        this.f27523j = i;
        this.f27524k = C0863x8.m11938M(de8Var);
        this.f27525l = i2 - i;
    }

    /* JADX INFO: renamed from: a */
    public final void m8452a() {
        if (C0863x8.m11938M(this.f27522i) != this.f27524k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        m8452a();
        int i = this.f27523j + this.f27525l;
        de8 de8Var = this.f27522i;
        de8Var.add(i, obj);
        this.f27525l++;
        this.f27524k = C0863x8.m11938M(de8Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        m8452a();
        int i2 = i + this.f27523j;
        de8 de8Var = this.f27522i;
        boolean zAddAll = de8Var.addAll(i2, collection);
        if (zAddAll) {
            this.f27525l = collection.size() + this.f27525l;
            this.f27524k = C0863x8.m11938M(de8Var);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f27525l > 0) {
            m8452a();
            int i = this.f27525l;
            int i2 = this.f27523j;
            de8 de8Var = this.f27522i;
            de8Var.m2376g(i2, i + i2);
            this.f27525l = 0;
            this.f27524k = C0863x8.m11938M(de8Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m8452a();
        C0863x8.m11950Z(i, this.f27525l);
        return this.f27522i.get(this.f27523j + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m8452a();
        int i = this.f27525l;
        int i2 = this.f27523j;
        Iterator it = nv4.m7740D(i2, i + i2).iterator();
        while (((r04) it).f29677k) {
            int iNextInt = ((l04) it).nextInt();
            if (z14.m12812k(obj, this.f27522i.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f27525l == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m8452a();
        int i = this.f27525l;
        int i2 = this.f27523j;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (z14.m12812k(obj, this.f27522i.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        m8452a();
        ak7 ak7Var = new ak7();
        ak7Var.f987i = i - 1;
        return new cr7(ak7Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        m8452a();
        int i2 = this.f27523j + i;
        de8 de8Var = this.f27522i;
        Object objRemove = de8Var.remove(i2);
        this.f27525l--;
        this.f27524k = C0863x8.m11938M(de8Var);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        m8452a();
        de8 de8Var = this.f27522i;
        int i2 = this.f27523j;
        int i3 = this.f27525l + i2;
        int size = de8Var.size();
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = de8Var.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            z16 z16VarMo5424h = abstractC0336j1.mo5424h();
            z16VarMo5424h.subList(i2, i3).retainAll(collection);
            AbstractC0336j1 abstractC0336j1M12836f = z16VarMo5424h.m12836f();
            if (z14.m12812k(abstractC0336j1M12836f, abstractC0336j1)) {
                break;
            }
            pg8 pg8Var3 = de8Var.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, de8Var, nd8VarM9761h), i, abstractC0336j1M12836f, true);
            }
            sd8.m9765l(nd8VarM9761h, de8Var);
        } while (!zM11967n);
        int size2 = size - de8Var.size();
        if (size2 <= 0) {
            return false;
        }
        this.f27524k = C0863x8.m11938M(this.f27522i);
        this.f27525l -= size2;
        return true;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        C0863x8.m11950Z(i, this.f27525l);
        m8452a();
        int i2 = i + this.f27523j;
        de8 de8Var = this.f27522i;
        Object obj2 = de8Var.set(i2, obj);
        this.f27524k = C0863x8.m11938M(de8Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f27525l;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.f27525l) {
            yu6.m12719a("fromIndex or toIndex are out of bounds");
        }
        m8452a();
        int i3 = this.f27523j;
        return new pm8(this.f27522i, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC0021ak.m328F(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        m8452a();
        int i2 = this.f27523j + i;
        de8 de8Var = this.f27522i;
        de8Var.add(i2, obj);
        this.f27525l++;
        this.f27524k = C0863x8.m11938M(de8Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f27525l, collection);
    }
}
