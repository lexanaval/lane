package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ms3 extends gs3 implements List, RandomAccess {

    /* JADX INFO: renamed from: j */
    public static final js3 f22705j = new js3(fl7.f9570m, 0);

    /* JADX INFO: renamed from: j */
    public static fl7 m7320j(int i, Object[] objArr) {
        return i == 0 ? fl7.f9570m : new fl7(i, objArr);
    }

    /* JADX INFO: renamed from: k */
    public static ms3 m7321k(Collection collection) {
        if (!(collection instanceof gs3)) {
            Object[] array = collection.toArray();
            fy4.m3731Q(array);
            return m7320j(array.length, array);
        }
        ms3 ms3VarMo2870a = ((gs3) collection).mo2870a();
        if (!ms3VarMo2870a.mo2872h()) {
            return ms3VarMo2870a;
        }
        Object[] array2 = ms3VarMo2870a.toArray(gs3.f11749i);
        return m7320j(array2.length, array2);
    }

    /* JADX INFO: renamed from: l */
    public static fl7 m7322l(Object[] objArr) {
        if (objArr.length == 0) {
            return fl7.f9570m;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        fy4.m3731Q(objArr2);
        return m7320j(objArr2.length, objArr2);
    }

    /* JADX INFO: renamed from: n */
    public static fl7 m7323n(Object obj) {
        Object[] objArr = {obj};
        fy4.m3731Q(objArr);
        return m7320j(1, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: b */
    public int mo2871b(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // p000.gs3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = list.iterator();
                        for (Object obj2 : this) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (obj2 != next && (obj2 == null || !obj2.equals(next))) {
                                    return false;
                                }
                            }
                        }
                        return !it.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        Object obj3 = get(i);
                        Object obj4 = list.get(i);
                        if (obj3 != obj4 && (obj3 == null || !obj3.equals(obj4))) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: i */
    public final kc9 mo2873i() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final js3 listIterator(int i) {
        du4.m2558r(i, size());
        return isEmpty() ? f22705j : new js3(this, i);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ms3 subList(int i, int i2) {
        du4.m2559s(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? fl7.f9570m : new ks3(this, i, i3);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: a */
    public final ms3 mo2870a() {
        return this;
    }
}
