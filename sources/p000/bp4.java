package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bp4 extends AbstractC0227g1 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: l */
    public static final bp4 f3090l;

    /* JADX INFO: renamed from: i */
    public Object[] f3091i;

    /* JADX INFO: renamed from: j */
    public int f3092j;

    /* JADX INFO: renamed from: k */
    public boolean f3093k;

    static {
        bp4 bp4Var = new bp4(0);
        bp4Var.f3093k = true;
        f3090l = bp4Var;
    }

    public bp4(int i) {
        if (i >= 0) {
            this.f3091i = new Object[i];
        } else {
            fr2.m3618q("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: a */
    public final int mo526a() {
        return this.f3092j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m1236i();
        int i2 = this.f3092j;
        if (i < 0 || i > i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        m1237j(i, 1);
        this.f3091i[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        m1236i();
        int i2 = this.f3092j;
        if (i < 0 || i > i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        m1234g(i, collection, size);
        return size > 0;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: c */
    public final Object mo527c(int i) {
        m1236i();
        int i2 = this.f3092j;
        if (i >= 0 && i < i2) {
            return m1238k(i);
        }
        fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m1236i();
        m1239l(0, this.f3092j);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f3091i;
            int i = this.f3092j;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (z14.m12812k(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m1234g(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        m1237j(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.f3091i[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.f3092j;
        if (i >= 0 && i < i2) {
            return this.f3091i[i];
        }
        fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m1235h(int i, Object obj) {
        ((AbstractList) this).modCount++;
        m1237j(i, 1);
        this.f3091i[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f3091i;
        int i = this.f3092j;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m1236i() {
        if (this.f3093k) {
            fr2.m3607c();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.f3092j; i++) {
            if (z14.m12812k(this.f3091i[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f3092j == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m1237j(int i, int i2) {
        int i3 = this.f3092j + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArrCopyOf = this.f3091i;
        if (i3 > objArrCopyOf.length) {
            int length = objArrCopyOf.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            this.f3091i = objArrCopyOf;
        }
        r00.m9109r(i + i2, i, this.f3092j, objArrCopyOf, objArrCopyOf);
        this.f3092j += i2;
    }

    /* JADX INFO: renamed from: k */
    public final Object m1238k(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f3091i;
        Object obj = objArr[i];
        r00.m9109r(i, i + 1, this.f3092j, objArr, objArr);
        Object[] objArr2 = this.f3091i;
        int i2 = this.f3092j - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.f3092j--;
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public final void m1239l(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f3091i;
        r00.m9109r(i, i + i2, this.f3092j, objArr, objArr);
        Object[] objArr2 = this.f3091i;
        int i3 = this.f3092j;
        cp4.m2010Q(objArr2, i3 - i2, i3);
        this.f3092j -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.f3092j - 1; i >= 0; i--) {
            if (z14.m12812k(this.f3091i[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.f3092j;
        if (i >= 0 && i <= i2) {
            return new ag3(this, i);
        }
        fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final int m1240m(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.f3091i;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.f3091i;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        r00.m9109r(i + i4, i2 + i, this.f3092j, objArr, objArr);
        Object[] objArr3 = this.f3091i;
        int i7 = this.f3092j;
        cp4.m2010Q(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f3092j -= i6;
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m1236i();
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        mo527c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        m1236i();
        return m1240m(0, this.f3092j, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m1236i();
        return m1240m(0, this.f3092j, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m1236i();
        int i2 = this.f3092j;
        if (i < 0 || i >= i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.f3091i;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        C0823w5.m11378n(i, i2, this.f3092j);
        return new ap4(this.f3091i, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.f3092j;
        Object[] objArr2 = this.f3091i;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        r00.m9109r(0, 0, i, objArr2, objArr);
        int i2 = this.f3092j;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return cp4.m2015V(this.f3091i, 0, this.f3092j, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m1236i();
        int i = this.f3092j;
        ((AbstractList) this).modCount++;
        m1237j(i, 1);
        this.f3091i[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return r00.m9121z(this.f3091i, 0, this.f3092j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m1236i();
        int size = collection.size();
        m1234g(this.f3092j, collection, size);
        return size > 0;
    }
}
