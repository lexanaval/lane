package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ap4 extends AbstractC0227g1 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: i */
    public Object[] f1437i;

    /* JADX INFO: renamed from: j */
    public final int f1438j;

    /* JADX INFO: renamed from: k */
    public int f1439k;

    /* JADX INFO: renamed from: l */
    public final ap4 f1440l;

    /* JADX INFO: renamed from: m */
    public final bp4 f1441m;

    public ap4(Object[] objArr, int i, int i2, ap4 ap4Var, bp4 bp4Var) {
        objArr.getClass();
        bp4Var.getClass();
        this.f1437i = objArr;
        this.f1438j = i;
        this.f1439k = i2;
        this.f1440l = ap4Var;
        this.f1441m = bp4Var;
        ((AbstractList) this).modCount = ((AbstractList) bp4Var).modCount;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: a */
    public final int mo526a() {
        m530i();
        return this.f1439k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m531j();
        m530i();
        int i2 = this.f1439k;
        if (i < 0 || i > i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        } else {
            m529h(this.f1438j + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        m531j();
        m530i();
        int i2 = this.f1439k;
        if (i < 0 || i > i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        m528g(this.f1438j + i, collection, size);
        return size > 0;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: c */
    public final Object mo527c(int i) {
        m531j();
        m530i();
        int i2 = this.f1439k;
        if (i >= 0 && i < i2) {
            return m532k(this.f1438j + i);
        }
        fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m531j();
        m530i();
        m533l(this.f1438j, this.f1439k);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m530i();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f1437i;
            int i = this.f1439k;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (z14.m12812k(objArr[this.f1438j + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m528g(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        bp4 bp4Var = this.f1441m;
        ap4 ap4Var = this.f1440l;
        if (ap4Var != null) {
            ap4Var.m528g(i, collection, i2);
        } else {
            bp4 bp4Var2 = bp4.f3090l;
            bp4Var.m1234g(i, collection, i2);
        }
        this.f1437i = bp4Var.f3091i;
        this.f1439k += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m530i();
        int i2 = this.f1439k;
        if (i >= 0 && i < i2) {
            return this.f1437i[this.f1438j + i];
        }
        fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m529h(int i, Object obj) {
        ((AbstractList) this).modCount++;
        bp4 bp4Var = this.f1441m;
        ap4 ap4Var = this.f1440l;
        if (ap4Var != null) {
            ap4Var.m529h(i, obj);
        } else {
            bp4 bp4Var2 = bp4.f3090l;
            bp4Var.m1235h(i, obj);
        }
        this.f1437i = bp4Var.f3091i;
        this.f1439k++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m530i();
        Object[] objArr = this.f1437i;
        int i = this.f1439k;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.f1438j + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m530i() {
        if (((AbstractList) this.f1441m).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m530i();
        for (int i = 0; i < this.f1439k; i++) {
            if (z14.m12812k(this.f1437i[this.f1438j + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m530i();
        return this.f1439k == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m531j() {
        if (this.f1441m.f3093k) {
            fr2.m3607c();
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m532k(int i) {
        Object objM1238k;
        ((AbstractList) this).modCount++;
        ap4 ap4Var = this.f1440l;
        if (ap4Var != null) {
            objM1238k = ap4Var.m532k(i);
        } else {
            bp4 bp4Var = bp4.f3090l;
            objM1238k = this.f1441m.m1238k(i);
        }
        this.f1439k--;
        return objM1238k;
    }

    /* JADX INFO: renamed from: l */
    public final void m533l(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        ap4 ap4Var = this.f1440l;
        if (ap4Var != null) {
            ap4Var.m533l(i, i2);
        } else {
            bp4 bp4Var = bp4.f3090l;
            this.f1441m.m1239l(i, i2);
        }
        this.f1439k -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m530i();
        for (int i = this.f1439k - 1; i >= 0; i--) {
            if (z14.m12812k(this.f1437i[this.f1438j + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m530i();
        int i2 = this.f1439k;
        if (i >= 0 && i <= i2) {
            return new ag3(this, i);
        }
        fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final int m534m(int i, int i2, Collection collection, boolean z) {
        int iM1240m;
        ap4 ap4Var = this.f1440l;
        if (ap4Var != null) {
            iM1240m = ap4Var.m534m(i, i2, collection, z);
        } else {
            bp4 bp4Var = bp4.f3090l;
            iM1240m = this.f1441m.m1240m(i, i2, collection, z);
        }
        if (iM1240m > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f1439k -= iM1240m;
        return iM1240m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m531j();
        m530i();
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
        m531j();
        m530i();
        return m534m(this.f1438j, this.f1439k, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m531j();
        m530i();
        return m534m(this.f1438j, this.f1439k, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m531j();
        m530i();
        int i2 = this.f1439k;
        if (i < 0 || i >= i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.f1437i;
        int i3 = this.f1438j;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        C0823w5.m11378n(i, i2, this.f1439k);
        return new ap4(this.f1437i, this.f1438j + i, i2 - i, this, this.f1441m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        m530i();
        int length = objArr.length;
        int i = this.f1439k;
        Object[] objArr2 = this.f1437i;
        int i2 = this.f1438j;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        r00.m9109r(0, i2, i + i2, objArr2, objArr);
        int i3 = this.f1439k;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m530i();
        return cp4.m2015V(this.f1437i, this.f1438j, this.f1439k, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m531j();
        m530i();
        m529h(this.f1438j + this.f1439k, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m530i();
        Object[] objArr = this.f1437i;
        int i = this.f1439k;
        int i2 = this.f1438j;
        return r00.m9121z(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m531j();
        m530i();
        int size = collection.size();
        m528g(this.f1438j + this.f1439k, collection, size);
        return size > 0;
    }
}
