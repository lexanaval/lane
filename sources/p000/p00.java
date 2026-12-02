package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p00 implements Collection, Set, t64, x64 {

    /* JADX INFO: renamed from: i */
    public int[] f26544i;

    /* JADX INFO: renamed from: j */
    public Object[] f26545j;

    /* JADX INFO: renamed from: k */
    public int f26546k;

    public p00(int i) {
        this.f26544i = j15.f15520o;
        this.f26545j = j15.f15522q;
        if (i > 0) {
            this.f26544i = new int[i];
            this.f26545j = new Object[i];
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m8244a(int i) {
        int i2 = this.f26546k;
        Object[] objArr = this.f26545j;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.f26544i;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                r00.m9107q(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.f26545j;
                r00.m9109r(i, i4, i2, objArr2, objArr2);
            }
            this.f26545j[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.f26544i = iArr2;
            this.f26545j = new Object[i5];
            if (i > 0) {
                r00.m9117v(0, i, 6, iArr, iArr2);
                r00.m9118w(0, i, 6, objArr, this.f26545j);
            }
            if (i < i3) {
                int i6 = i + 1;
                r00.m9107q(i, i6, i2, iArr, this.f26544i);
                r00.m9109r(i, i6, i2, objArr, this.f26545j);
            }
        }
        if (i2 != this.f26546k) {
            throw new ConcurrentModificationException();
        }
        this.f26546k = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iM6268C;
        int i2 = this.f26546k;
        if (obj == null) {
            iM6268C = kg3.m6268C(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iM6268C = kg3.m6268C(this, obj, iHashCode);
        }
        if (iM6268C >= 0) {
            return false;
        }
        int i3 = ~iM6268C;
        int[] iArr = this.f26544i;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.f26545j;
            int[] iArr2 = new int[i4];
            this.f26544i = iArr2;
            this.f26545j = new Object[i4];
            if (i2 != this.f26546k) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                r00.m9117v(0, iArr.length, 6, iArr, iArr2);
                r00.m9118w(0, objArr.length, 6, objArr, this.f26545j);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.f26544i;
            int i5 = i3 + 1;
            r00.m9107q(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.f26545j;
            r00.m9109r(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.f26546k;
        if (i2 == i6) {
            int[] iArr4 = this.f26544i;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.f26545j[i3] = obj;
                this.f26546k = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.f26546k;
        int i = this.f26546k;
        int[] iArr = this.f26544i;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f26545j;
            int[] iArr2 = new int[size];
            this.f26544i = iArr2;
            this.f26545j = new Object[size];
            if (i > 0) {
                r00.m9117v(0, i, 6, iArr, iArr2);
                r00.m9118w(0, this.f26546k, 6, objArr, this.f26545j);
            }
        }
        if (this.f26546k != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.f26546k;
        if (i != 0) {
            this.f26544i = j15.f15520o;
            this.f26545j = j15.f15522q;
            i = 0;
            this.f26546k = 0;
        }
        if (i != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? kg3.m6268C(this, null, 0) : kg3.m6268C(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f26546k != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.f26546k;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.f26545j[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f26544i;
        int i = this.f26546k;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f26546k <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new j00(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM6268C = obj == null ? kg3.m6268C(this, null, 0) : kg3.m6268C(this, obj, obj.hashCode());
        if (iM6268C < 0) {
            return false;
        }
        m8244a(iM6268C);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.f26546k - 1; -1 < i; i--) {
            if (!xb1.m12051b0(collection, this.f26545j[i])) {
                m8244a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f26546k;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i = this.f26546k;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        r00.m9109r(0, 0, this.f26546k, this.f26545j, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f26546k * 14);
        sb.append('{');
        int i = this.f26546k;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f26545j[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return r00.m9121z(this.f26545j, 0, this.f26546k);
    }
}
