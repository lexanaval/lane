package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1a extends i0a implements List, RandomAccess {

    /* JADX INFO: renamed from: l */
    public static final x0a f10361l = new x0a(r1a.f29790o, 0);

    /* JADX INFO: renamed from: m */
    public static r1a m3906m(int i, Object[] objArr) {
        return i == 0 ? r1a.f29790o : new r1a(i, objArr);
    }

    /* JADX INFO: renamed from: n */
    public static r1a m3907n(Object[] objArr) {
        if (objArr.length == 0) {
            return r1a.f29790o;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        for (int i = 0; i < length; i++) {
            if (objArr2[i] == null) {
                fr2.m3614m(ov6.m8185m(i, "at index "));
                return null;
            }
        }
        return m3906m(length, objArr2);
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: a */
    public int mo3908a(Object[] objArr) {
        int size = size();
        for (int i = 0; i < size; i++) {
            objArr[i] = get(i);
        }
        return size;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (qr4.m8897M(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                x0a x0aVarListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (x0aVarListIterator.hasNext()) {
                    if (!it.hasNext() || !qr4.m8897M(x0aVarListIterator.next(), it.next())) {
                    }
                }
                if (!it.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: h */
    public final kc9 mo3909h() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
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
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: k */
    public g1a mo2732k() {
        return size() <= 1 ? this : new e1a(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l */
    public g1a subList(int i, int i2) {
        jt4.m5851G(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? r1a.f29790o : new f1a(this, i, i3);
    }

    public int lastIndexOf(Object obj) {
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

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: o */
    public final x0a listIterator(int i) {
        int size = size();
        if (i >= 0 && i <= size) {
            return isEmpty() ? f10361l : new x0a(this, i);
        }
        fr2.m3616o(jt4.m5852H(i, "index", size));
        return null;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }
}
