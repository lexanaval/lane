package p000;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kf5 implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public Object[] f17776i;

    /* JADX INFO: renamed from: j */
    public ne5 f17777j;

    /* JADX INFO: renamed from: k */
    public int f17778k;

    public kf5(int i, Object[] objArr) {
        this.f17776i = objArr;
        this.f17778k = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m6247a(int i, Object obj) {
        int i2 = this.f17778k + 1;
        if (this.f17776i.length < i2) {
            m6259m(i2);
        }
        Object[] objArr = this.f17776i;
        int i3 = this.f17778k;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.f17778k++;
    }

    /* JADX INFO: renamed from: b */
    public final void m6248b(Object obj) {
        int i = this.f17778k + 1;
        if (this.f17776i.length < i) {
            m6259m(i);
        }
        Object[] objArr = this.f17776i;
        int i2 = this.f17778k;
        objArr[i2] = obj;
        this.f17778k = i2 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m6249c(int i, kf5 kf5Var) {
        int i2 = kf5Var.f17778k;
        if (i2 == 0) {
            return;
        }
        int i3 = this.f17778k + i2;
        if (this.f17776i.length < i3) {
            m6259m(i3);
        }
        Object[] objArr = this.f17776i;
        int i4 = this.f17778k;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(kf5Var.f17776i, 0, objArr, i, i2);
        this.f17778k += i2;
    }

    /* JADX INFO: renamed from: d */
    public final void m6250d(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.f17778k + size;
        if (this.f17776i.length < i2) {
            m6259m(i2);
        }
        Object[] objArr = this.f17776i;
        int i3 = this.f17778k;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.f17778k += size;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6251e(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.f17778k + size;
        if (this.f17776i.length < i3) {
            m6259m(i3);
        }
        Object[] objArr = this.f17776i;
        int i4 = this.f17778k;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                zl5.m13018R();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.f17778k += size;
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final List m6252f() {
        ne5 ne5Var = this.f17777j;
        if (ne5Var != null) {
            return ne5Var;
        }
        ne5 ne5Var2 = new ne5(this, (byte) 1);
        this.f17777j = ne5Var2;
        return ne5Var2;
    }

    /* JADX INFO: renamed from: g */
    public final void m6253g() {
        Object[] objArr = this.f17776i;
        int i = this.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f17778k = 0;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6254h(Object obj) {
        int i = this.f17778k - 1;
        if (i >= 0) {
            for (int i2 = 0; !z14.m12812k(this.f17776i[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final int m6255i(Object obj) {
        Object[] objArr = this.f17776i;
        int i = this.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            if (z14.m12812k(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6256j(Object obj) {
        int iM6255i = m6255i(obj);
        if (iM6255i < 0) {
            return false;
        }
        m6257k(iM6255i);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final Object m6257k(int i) {
        Object[] objArr = this.f17776i;
        Object obj = objArr[i];
        int i2 = this.f17778k;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.f17778k - 1;
        this.f17778k = i4;
        objArr[i4] = null;
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public final void m6258l(int i, int i2) {
        if (i2 > i) {
            int i3 = this.f17778k;
            if (i2 < i3) {
                Object[] objArr = this.f17776i;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.f17778k;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.f17776i[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f17778k = i5;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6259m(int i) {
        Object[] objArr = this.f17776i;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length << 1)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f17776i = objArr2;
    }
}
