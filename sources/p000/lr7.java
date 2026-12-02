package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lr7 extends AbstractC0117d1 implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public final Object[] f20275i;

    /* JADX INFO: renamed from: j */
    public final int f20276j;

    /* JADX INFO: renamed from: k */
    public int f20277k;

    /* JADX INFO: renamed from: l */
    public int f20278l;

    public lr7(int i, Object[] objArr) {
        this.f20275i = objArr;
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.f20276j = objArr.length;
            this.f20278l = i;
        } else {
            fr2.m3610i(objArr.length, tc5.m10175r(i, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f20278l;
    }

    /* JADX INFO: renamed from: c */
    public final void m6987c(int i) {
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.f20278l) {
            fr2.m3610i(this.f20278l, tc5.m10175r(i, "n shouldn't be greater than the buffer size: n = ", ", size = "));
            return;
        }
        if (i > 0) {
            int i2 = this.f20277k;
            int i3 = this.f20276j;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.f20275i;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.f20277k = i4;
            this.f20278l -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f20278l;
        if (i < 0 || i >= i2) {
            fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.f20275i[(this.f20277k + i) % this.f20276j];
    }

    @Override // p000.AbstractC0117d1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new kr7(this);
    }

    @Override // p000.AbstractC0854x, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.f20278l;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.f20278l;
        int i3 = this.f20277k;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.f20275i;
            if (i5 >= i2 || i3 >= this.f20276j) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // p000.AbstractC0854x, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo34a()]);
    }
}
