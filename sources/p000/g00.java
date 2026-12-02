package p000;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g00 extends AbstractC0227g1 {

    /* JADX INFO: renamed from: l */
    public static final Object[] f10286l = new Object[0];

    /* JADX INFO: renamed from: i */
    public int f10287i;

    /* JADX INFO: renamed from: j */
    public Object[] f10288j;

    /* JADX INFO: renamed from: k */
    public int f10289k;

    public g00(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = f10286l;
        } else {
            if (i <= 0) {
                fr2.m3618q(ov6.m8185m(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.f10288j = objArr;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: a */
    public final int mo526a() {
        return this.f10289k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.f10289k;
        if (i < 0 || i > i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        m3884n();
        m3877g(this.f10289k + 1);
        int iM3883m = m3883m(this.f10287i + i);
        int i3 = this.f10289k;
        if (i < ((i3 + 1) >> 1)) {
            if (iM3883m == 0) {
                Object[] objArr = this.f10288j;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iM3883m - 1;
            }
            int length2 = this.f10287i;
            if (length2 == 0) {
                Object[] objArr2 = this.f10288j;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.f10287i;
            Object[] objArr3 = this.f10288j;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                r00.m9109r(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                r00.m9109r(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.f10288j;
                objArr4[objArr4.length - 1] = objArr4[0];
                r00.m9109r(0, 1, length + 1, objArr4, objArr4);
            }
            this.f10288j[length] = obj;
            this.f10287i = i4;
        } else {
            int iM3883m2 = m3883m(i3 + this.f10287i);
            Object[] objArr5 = this.f10288j;
            if (iM3883m < iM3883m2) {
                r00.m9109r(iM3883m + 1, iM3883m, iM3883m2, objArr5, objArr5);
            } else {
                r00.m9109r(1, 0, iM3883m2, objArr5, objArr5);
                Object[] objArr6 = this.f10288j;
                objArr6[0] = objArr6[objArr6.length - 1];
                r00.m9109r(iM3883m + 1, iM3883m, objArr6.length - 1, objArr6, objArr6);
            }
            this.f10288j[iM3883m] = obj;
        }
        this.f10289k++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.f10289k;
        if (i < 0 || i > i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.f10289k) {
            return addAll(collection);
        }
        m3884n();
        m3877g(collection.size() + this.f10289k);
        int iM3883m = m3883m(this.f10289k + this.f10287i);
        int iM3883m2 = m3883m(this.f10287i + i);
        int size = collection.size();
        if (i >= ((this.f10289k + 1) >> 1)) {
            int i3 = iM3883m2 + size;
            Object[] objArr = this.f10288j;
            if (iM3883m2 < iM3883m) {
                int i4 = size + iM3883m;
                if (i4 <= objArr.length) {
                    r00.m9109r(i3, iM3883m2, iM3883m, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    r00.m9109r(i3 - objArr.length, iM3883m2, iM3883m, objArr, objArr);
                } else {
                    int length = iM3883m - (i4 - objArr.length);
                    r00.m9109r(0, length, iM3883m, objArr, objArr);
                    Object[] objArr2 = this.f10288j;
                    r00.m9109r(i3, iM3883m2, length, objArr2, objArr2);
                }
            } else {
                r00.m9109r(size, 0, iM3883m, objArr, objArr);
                Object[] objArr3 = this.f10288j;
                if (i3 >= objArr3.length) {
                    r00.m9109r(i3 - objArr3.length, iM3883m2, objArr3.length, objArr3, objArr3);
                } else {
                    r00.m9109r(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.f10288j;
                    r00.m9109r(i3, iM3883m2, objArr4.length - size, objArr4, objArr4);
                }
            }
            m3876f(iM3883m2, collection);
            return true;
        }
        int i5 = this.f10287i;
        int length2 = i5 - size;
        Object[] objArr5 = this.f10288j;
        if (iM3883m2 < i5) {
            r00.m9109r(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.f10288j;
            if (size >= iM3883m2) {
                r00.m9109r(objArr6.length - size, 0, iM3883m2, objArr6, objArr6);
            } else {
                r00.m9109r(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.f10288j;
                r00.m9109r(0, size, iM3883m2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            r00.m9109r(length2, i5, iM3883m2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iM3883m2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                r00.m9109r(length2, i5, iM3883m2, objArr5, objArr5);
            } else {
                r00.m9109r(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.f10288j;
                r00.m9109r(0, this.f10287i + length3, iM3883m2, objArr8, objArr8);
            }
        }
        this.f10287i = length2;
        m3876f(m3881k(iM3883m2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m3884n();
        m3877g(this.f10289k + 1);
        int length = this.f10287i;
        if (length == 0) {
            Object[] objArr = this.f10288j;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.f10287i = i;
        this.f10288j[i] = obj;
        this.f10289k++;
    }

    public final void addLast(Object obj) {
        m3884n();
        m3877g(mo526a() + 1);
        this.f10288j[m3883m(mo526a() + this.f10287i)] = obj;
        this.f10289k = mo526a() + 1;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: c */
    public final Object mo527c(int i) {
        int i2 = this.f10289k;
        if (i < 0 || i >= i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == mo526a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        m3884n();
        int iM3883m = m3883m(this.f10287i + i);
        Object[] objArr = this.f10288j;
        Object obj = objArr[iM3883m];
        int i3 = this.f10289k >> 1;
        int i4 = this.f10287i;
        if (i < i3) {
            if (iM3883m >= i4) {
                r00.m9109r(i4 + 1, i4, iM3883m, objArr, objArr);
            } else {
                r00.m9109r(1, 0, iM3883m, objArr, objArr);
                Object[] objArr2 = this.f10288j;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.f10287i;
                r00.m9109r(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f10288j;
            int i6 = this.f10287i;
            objArr3[i6] = null;
            this.f10287i = m3879i(i6);
        } else {
            int iM3883m2 = m3883m((mo526a() - 1) + i4);
            Object[] objArr4 = this.f10288j;
            int i7 = iM3883m + 1;
            if (iM3883m <= iM3883m2) {
                r00.m9109r(iM3883m, i7, iM3883m2 + 1, objArr4, objArr4);
            } else {
                r00.m9109r(iM3883m, i7, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f10288j;
                objArr5[objArr5.length - 1] = objArr5[0];
                r00.m9109r(0, 1, iM3883m2 + 1, objArr5, objArr5);
            }
            this.f10288j[iM3883m2] = null;
        }
        this.f10289k--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m3884n();
            m3882l(this.f10287i, m3883m(mo526a() + this.f10287i));
        }
        this.f10287i = 0;
        this.f10289k = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: f */
    public final void m3876f(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f10288j.length;
        while (i < length && it.hasNext()) {
            this.f10288j[i] = it.next();
            i++;
        }
        int i2 = this.f10287i;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f10288j[i3] = it.next();
        }
        this.f10289k = collection.size() + this.f10289k;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.f10288j[this.f10287i];
        }
        px7.m8571h("ArrayDeque is empty.");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m3877g(int i) {
        if (i < 0) {
            fr2.m3619r("Deque is too big.");
            return;
        }
        Object[] objArr = this.f10288j;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f10286l) {
            if (i < 10) {
                i = 10;
            }
            this.f10288j = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        r00.m9109r(0, this.f10287i, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f10288j;
        int length2 = objArr3.length;
        int i3 = this.f10287i;
        r00.m9109r(length2 - i3, 0, i3, objArr3, objArr2);
        this.f10287i = 0;
        this.f10288j = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iMo526a = mo526a();
        if (i >= 0 && i < iMo526a) {
            return this.f10288j[m3883m(this.f10287i + i)];
        }
        fr2.m3616o(tc5.m10167j(i, iMo526a, "index: ", ", size: "));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final Object m3878h() {
        if (isEmpty()) {
            return null;
        }
        return this.f10288j[this.f10287i];
    }

    /* JADX INFO: renamed from: i */
    public final int m3879i(int i) {
        Object[] objArr = this.f10288j;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iM3883m = m3883m(mo526a() + this.f10287i);
        int length = this.f10287i;
        if (length < iM3883m) {
            while (length < iM3883m) {
                if (z14.m12812k(obj, this.f10288j[length])) {
                    i = this.f10287i;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f10287i) < iM3883m) {
            return -1;
        }
        int length2 = this.f10288j.length;
        while (length < length2) {
            if (z14.m12812k(obj, this.f10288j[length])) {
                i = this.f10287i;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iM3883m; i2++) {
            if (z14.m12812k(obj, this.f10288j[i2])) {
                length = i2 + this.f10288j.length;
                i = this.f10287i;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo526a() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final Object m3880j() {
        if (isEmpty()) {
            return null;
        }
        return this.f10288j[m3883m((size() - 1) + this.f10287i)];
    }

    /* JADX INFO: renamed from: k */
    public final int m3881k(int i) {
        return i < 0 ? i + this.f10288j.length : i;
    }

    /* JADX INFO: renamed from: l */
    public final void m3882l(int i, int i2) {
        Object[] objArr = this.f10288j;
        if (i < i2) {
            r00.m9052D(i, i2, null, objArr);
        } else {
            r00.m9052D(i, objArr.length, null, objArr);
            r00.m9052D(0, i2, null, this.f10288j);
        }
    }

    public final Object last() {
        if (isEmpty()) {
            px7.m8571h("ArrayDeque is empty.");
            return null;
        }
        return this.f10288j[m3883m((size() - 1) + this.f10287i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iM3883m = m3883m(this.f10289k + this.f10287i);
        int i2 = this.f10287i;
        if (i2 < iM3883m) {
            length = iM3883m - 1;
            if (i2 <= length) {
                while (!z14.m12812k(obj, this.f10288j[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.f10287i;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.f10287i >= iM3883m) {
            do {
                iM3883m--;
                objArr = this.f10288j;
                if (-1 >= iM3883m) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.f10287i;
                    if (i3 <= length) {
                        while (!z14.m12812k(obj, this.f10288j[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.f10287i;
                    }
                }
                return length - i;
            } while (!z14.m12812k(obj, objArr[iM3883m]));
            length = iM3883m + this.f10288j.length;
            i = this.f10287i;
            return length - i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final int m3883m(int i) {
        Object[] objArr = this.f10288j;
        return i >= objArr.length ? i - objArr.length : i;
    }

    /* JADX INFO: renamed from: n */
    public final void m3884n() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: o */
    public final Object m3885o() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo527c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM3883m;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f10288j.length != 0) {
            int iM3883m2 = m3883m(mo526a() + this.f10287i);
            int i = this.f10287i;
            if (i < iM3883m2) {
                iM3883m = i;
                while (true) {
                    objArr = this.f10288j;
                    if (i >= iM3883m2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f10288j[iM3883m] = obj;
                        iM3883m++;
                    }
                    i++;
                }
                r00.m9052D(iM3883m, iM3883m2, null, objArr);
            } else {
                int length = this.f10288j.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f10288j;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f10288j[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iM3883m = m3883m(i2);
                for (int i3 = 0; i3 < iM3883m2; i3++) {
                    Object[] objArr3 = this.f10288j;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f10288j[iM3883m] = obj3;
                        iM3883m = m3879i(iM3883m);
                    }
                }
                z = z2;
            }
            if (z) {
                m3884n();
                this.f10289k = m3881k(iM3883m - this.f10287i);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            px7.m8571h("ArrayDeque is empty.");
            return null;
        }
        m3884n();
        Object[] objArr = this.f10288j;
        int i = this.f10287i;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f10287i = m3879i(i);
        this.f10289k = mo526a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            px7.m8571h("ArrayDeque is empty.");
            return null;
        }
        m3884n();
        int iM3883m = m3883m((size() - 1) + this.f10287i);
        Object[] objArr = this.f10288j;
        Object obj = objArr[iM3883m];
        objArr[iM3883m] = null;
        this.f10289k = mo526a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        C0823w5.m11378n(i, i2, this.f10289k);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.f10289k) {
            clear();
            return;
        }
        if (i3 == 1) {
            mo527c(i);
            return;
        }
        m3884n();
        int i4 = this.f10289k - i2;
        int i5 = this.f10287i;
        if (i < i4) {
            int iM3883m = m3883m((i - 1) + i5);
            int iM3883m2 = m3883m(this.f10287i + (i2 - 1));
            while (i > 0) {
                int i6 = iM3883m + 1;
                int iMin = Math.min(i, Math.min(i6, iM3883m2 + 1));
                Object[] objArr = this.f10288j;
                int i7 = iM3883m2 - iMin;
                int i8 = iM3883m - iMin;
                r00.m9109r(i7 + 1, i8 + 1, i6, objArr, objArr);
                iM3883m = m3881k(i8);
                iM3883m2 = m3881k(i7);
                i -= iMin;
            }
            int iM3883m3 = m3883m(this.f10287i + i3);
            m3882l(this.f10287i, iM3883m3);
            this.f10287i = iM3883m3;
        } else {
            int iM3883m4 = m3883m(i5 + i2);
            int iM3883m5 = m3883m(this.f10287i + i);
            int i9 = this.f10289k;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f10288j;
                i2 = Math.min(i9, Math.min(objArr2.length - iM3883m4, objArr2.length - iM3883m5));
                Object[] objArr3 = this.f10288j;
                int i10 = iM3883m4 + i2;
                r00.m9109r(iM3883m5, iM3883m4, i10, objArr3, objArr3);
                iM3883m4 = m3883m(i10);
                iM3883m5 = m3883m(iM3883m5 + i2);
            }
            int iM3883m6 = m3883m(this.f10289k + this.f10287i);
            m3882l(m3881k(iM3883m6 - i3), iM3883m6);
        }
        this.f10289k -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM3883m;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f10288j.length != 0) {
            int iM3883m2 = m3883m(mo526a() + this.f10287i);
            int i = this.f10287i;
            if (i < iM3883m2) {
                iM3883m = i;
                while (true) {
                    objArr = this.f10288j;
                    if (i >= iM3883m2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.f10288j[iM3883m] = obj;
                        iM3883m++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                r00.m9052D(iM3883m, iM3883m2, null, objArr);
            } else {
                int length = this.f10288j.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f10288j;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.f10288j[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM3883m = m3883m(i2);
                for (int i3 = 0; i3 < iM3883m2; i3++) {
                    Object[] objArr3 = this.f10288j;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.f10288j[iM3883m] = obj3;
                        iM3883m = m3879i(iM3883m);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m3884n();
                this.f10289k = m3881k(iM3883m - this.f10287i);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iMo526a = mo526a();
        if (i < 0 || i >= iMo526a) {
            fr2.m3616o(tc5.m10167j(i, iMo526a, "index: ", ", size: "));
            return null;
        }
        int iM3883m = m3883m(this.f10287i + i);
        Object[] objArr = this.f10288j;
        Object obj2 = objArr[iM3883m];
        objArr[iM3883m] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.f10289k;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iM3883m = m3883m(this.f10289k + this.f10287i);
        int i2 = this.f10287i;
        if (i2 < iM3883m) {
            r00.m9118w(i2, iM3883m, 2, this.f10288j, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f10288j;
            r00.m9109r(0, this.f10287i, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f10288j;
            r00.m9109r(objArr3.length - this.f10287i, 0, iM3883m, objArr3, objArr);
        }
        int i3 = this.f10289k;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public g00() {
        this.f10288j = f10286l;
    }

    public g00(z05 z05Var) {
        Object[] objArrM328F = AbstractC0021ak.m328F(z05Var, new Object[0]);
        this.f10288j = objArrM328F;
        this.f10289k = objArrM328F.length;
        if (objArrM328F.length == 0) {
            this.f10288j = f10286l;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo526a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        m3884n();
        m3877g(collection.size() + mo526a());
        m3876f(m3883m(mo526a() + this.f10287i), collection);
        return true;
    }
}
