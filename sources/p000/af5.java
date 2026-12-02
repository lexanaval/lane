package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class af5 implements x64, Set, s64 {

    /* JADX INFO: renamed from: i */
    public final ye5 f700i;

    /* JADX INFO: renamed from: j */
    public final ye5 f701j;

    public af5(ye5 ye5Var) {
        this.f700i = ye5Var;
        this.f701j = ye5Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f701j.m12610a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        ye5 ye5Var = this.f701j;
        int i = ye5Var.f41746d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ye5Var.m12620k(it.next());
        }
        return i != ye5Var.f41746d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f701j.m12611b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f700i.m12612c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f700i.m12612c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || af5.class != obj.getClass()) {
            return false;
        }
        return this.f700i.equals(((af5) obj).f700i);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f700i.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f700i.m12616g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new v93(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f701j.m12621l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        ye5 ye5Var = this.f701j;
        int i = ye5Var.f41746d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ye5Var.m12618i(it.next());
        }
        return i != ye5Var.f41746d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:5:0x0014->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[EDGE_INSN: B:24:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x0053], SYNTHETIC] */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        ye5 ye5Var = this.f701j;
        Object[] objArr = ye5Var.f41744b;
        int i = ye5Var.f41746d;
        long[] jArr = ye5Var.f41743a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!xb1.m12051b0(collection, objArr[i5])) {
                                ye5Var.m12622m(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != ye5Var.f41746d;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f700i.f41746d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return AbstractC0021ak.m328F(this, objArr);
    }

    public final String toString() {
        return this.f700i.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }
}
