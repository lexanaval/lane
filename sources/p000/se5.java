package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class se5 implements x64, Set, s64 {

    /* JADX INFO: renamed from: i */
    public final qe5 f32179i;

    /* JADX INFO: renamed from: j */
    public final qe5 f32180j;

    public se5(qe5 qe5Var) {
        this.f32179i = qe5Var;
        this.f32180j = qe5Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f32180j.m8702a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        qe5 qe5Var = this.f32180j;
        int i = qe5Var.f28690g;
        for (Object obj : collection) {
            int iM8705d = qe5Var.m8705d(obj);
            qe5Var.f28685b[iM8705d] = obj;
            long[] jArr = qe5Var.f28686c;
            int i2 = qe5Var.f28687d;
            jArr[iM8705d] = (((long) i2) & 2147483647L) | 4611686016279904256L;
            if (i2 != Integer.MAX_VALUE) {
                jArr[i2] = (jArr[i2] & (-4611686016279904257L)) | ((((long) iM8705d) & 2147483647L) << 31);
            }
            qe5Var.f28687d = iM8705d;
            if (qe5Var.f28688e == Integer.MAX_VALUE) {
                qe5Var.f28688e = iM8705d;
            }
        }
        return i != qe5Var.f28690g;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f32180j.m8703b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f32179i.m8704c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f32179i.m8704c(it.next())) {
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
        if (obj == null || se5.class != obj.getClass()) {
            return false;
        }
        return this.f32179i.equals(((se5) obj).f32179i);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f32179i.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f32179i.f28690g == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new v93(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f32180j.m8708g(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iNumberOfTrailingZeros;
        collection.getClass();
        qe5 qe5Var = this.f32180j;
        int i = qe5Var.f28690g;
        Iterator it = collection.iterator();
        while (true) {
            int i2 = 1;
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i4 = iHashCode ^ (iHashCode << 16);
            int i5 = i4 & 127;
            int i6 = qe5Var.f28689f;
            int i7 = (i4 >>> 7) & i6;
            while (true) {
                long[] jArr = qe5Var.f28684a;
                int i8 = i7 >> 3;
                int i9 = (i7 & 7) << 3;
                long j = (jArr[i8] >>> i9) | ((jArr[i8 + i2] << (64 - i9)) & ((-i9) >> 63));
                long j2 = (((long) i5) * 72340172838076673L) ^ j;
                long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L);
                while (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i6;
                    int i10 = i2;
                    if (z14.m12812k(qe5Var.f28685b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j3 &= j3 - 1;
                    i2 = i10;
                }
                int i11 = i2;
                if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i3 += 8;
                i7 = (i7 + i3) & i6;
                i2 = i11;
            }
            if (iNumberOfTrailingZeros >= 0) {
                qe5Var.m8709h(iNumberOfTrailingZeros);
            }
        }
        return i != qe5Var.f28690g;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        return this.f32180j.m8710i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f32179i.f28690g;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return AbstractC0021ak.m328F(this, objArr);
    }

    public final String toString() {
        return this.f32179i.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }
}
