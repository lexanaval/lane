package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h24 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: i */
    public final int[] f12068i;

    /* JADX INFO: renamed from: j */
    public final int f12069j;

    /* JADX INFO: renamed from: k */
    public final int f12070k;

    public h24(int i, int i2, int[] iArr) {
        this.f12068i = iArr;
        this.f12069j = i;
        this.f12070k = i2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f12069j;
        while (i < this.f12070k) {
            if (this.f12068i[i] == iIntValue) {
                if (i != -1) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h24)) {
            return super.equals(obj);
        }
        h24 h24Var = (h24) obj;
        int size = size();
        if (h24Var.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.f12068i[this.f12069j + i] != h24Var.f12068i[h24Var.f12069j + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        du4.m2556p(i, size());
        return Integer.valueOf(this.f12068i[this.f12069j + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.f12069j; i2 < this.f12070k; i2++) {
            i = (i * 31) + this.f12068i[i2];
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i = this.f12069j;
            int i2 = i;
            while (i2 < this.f12070k) {
                if (this.f12068i[i2] != iIntValue) {
                    i2++;
                } else if (i2 >= 0) {
                    return i2 - i;
                }
            }
            i2 = -1;
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i2 = this.f12070k;
            do {
                i2--;
                i = this.f12069j;
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
            } while (this.f12068i[i2] != iIntValue);
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Integer num = (Integer) obj;
        du4.m2556p(i, size());
        int i2 = this.f12069j + i;
        int[] iArr = this.f12068i;
        int i3 = iArr[i2];
        num.getClass();
        iArr[i2] = num.intValue();
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12070k - this.f12069j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        du4.m2559s(i, i2, size());
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        int i3 = this.f12069j;
        return new h24(i + i3, i3 + i2, this.f12068i);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f12068i;
        int i = this.f12069j;
        sb.append(iArr[i]);
        while (true) {
            i++;
            if (i >= this.f12070k) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i]);
        }
    }
}
