package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m00 implements Collection {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ n00 f20624i;

    public m00(n00 n00Var) {
        this.f20624i = n00Var;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f20624i.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f20624i.m3373a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f20624i.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new j00(this.f20624i, (byte) 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        n00 n00Var = this.f20624i;
        int iM3373a = n00Var.m3373a(obj);
        if (iM3373a < 0) {
            return false;
        }
        n00Var.m3378g(iM3373a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        n00 n00Var = this.f20624i;
        int i = n00Var.f9090k;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(n00Var.m3380i(i2))) {
                n00Var.m3378g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        n00 n00Var = this.f20624i;
        int i = n00Var.f9090k;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(n00Var.m3380i(i2))) {
                n00Var.m3378g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f20624i.f9090k;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        n00 n00Var = this.f20624i;
        int i = n00Var.f9090k;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = n00Var.m3380i(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        n00 n00Var = this.f20624i;
        int i = n00Var.f9090k;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = n00Var.m3380i(i2);
        }
        return objArr;
    }
}
