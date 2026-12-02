package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ya7 extends AbstractList implements RandomAccess, h14 {

    /* JADX INFO: renamed from: l */
    public static final ya7 f41614l = new ya7(new Object[0], 0, false);

    /* JADX INFO: renamed from: i */
    public boolean f41615i;

    /* JADX INFO: renamed from: j */
    public Object[] f41616j;

    /* JADX INFO: renamed from: k */
    public int f41617k;

    public ya7(Object[] objArr, int i, boolean z) {
        this.f41615i = z;
        this.f41616j = objArr;
        this.f41617k = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m12562a(int i) {
        if (i < 0 || i >= this.f41617k) {
            b85.m934c(this.f41617k, tc5.m10175r(i, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m12563b();
        if (i < 0 || i > (i2 = this.f41617k)) {
            b85.m934c(this.f41617k, tc5.m10175r(i, "Index:", ", Size:"));
            return;
        }
        Object[] objArr = this.f41616j;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f41616j, i, objArr2, i + 1, this.f41617k - i);
            this.f41616j = objArr2;
        }
        this.f41616j[i] = obj;
        this.f41617k++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m12563b();
        return super.addAll(collection);
    }

    /* JADX INFO: renamed from: b */
    public final void m12563b() {
        if (this.f41615i) {
            return;
        }
        fr2.m3607c();
    }

    /* JADX INFO: renamed from: c */
    public final ya7 m12564c(int i) {
        if (i >= this.f41617k) {
            return new ya7(Arrays.copyOf(this.f41616j, i), this.f41617k, true);
        }
        px7.m8572i();
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m12563b();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m12562a(i);
        return this.f41616j[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m12563b();
        m12562a(i);
        Object[] objArr = this.f41616j;
        Object obj = objArr[i];
        int i2 = this.f41617k;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f41617k--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        m12563b();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        m12563b();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m12563b();
        m12562a(i);
        Object[] objArr = this.f41616j;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41617k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m12563b();
        return super.addAll(i, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m12563b();
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12563b();
        int i = this.f41617k;
        Object[] objArrCopyOf = this.f41616j;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, ((i * 3) / 2) + 1);
            this.f41616j = objArrCopyOf;
        }
        int i2 = this.f41617k;
        this.f41617k = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
