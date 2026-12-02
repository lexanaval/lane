package p000;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y16 extends AbstractC0336j1 {

    /* JADX INFO: renamed from: i */
    public final Object[] f41177i;

    /* JADX INFO: renamed from: j */
    public final Object[] f41178j;

    /* JADX INFO: renamed from: k */
    public final int f41179k;

    /* JADX INFO: renamed from: l */
    public final int f41180l;

    public y16(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.f41177i = objArr;
        this.f41178j = objArr2;
        this.f41179k = i;
        this.f41180l = i2;
        if (!(mo34a() > 32)) {
            yu6.m12719a("Trie-based persistent vector should have at least 33 elements, got " + mo34a());
        }
        int length = objArr2.length;
    }

    /* JADX INFO: renamed from: l */
    public static Object[] m12385l(Object[] objArr, int i, int i2, Object obj, b14 b14Var) {
        int iM7060u = m15.m7060u(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iM7060u == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            r00.m9109r(iM7060u + 1, iM7060u, 31, objArr, objArrCopyOf);
            b14Var.f1949a = objArr[31];
            objArrCopyOf[iM7060u] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iM7060u];
        obj2.getClass();
        objArrCopyOf2[iM7060u] = m12385l((Object[]) obj2, i3, i2, obj, b14Var);
        while (true) {
            iM7060u++;
            if (iM7060u >= 32 || objArrCopyOf2[iM7060u] == null) {
                break;
            }
            Object obj3 = objArr[iM7060u];
            obj3.getClass();
            objArrCopyOf2[iM7060u] = m12385l((Object[]) obj3, i3, 0, b14Var.f1949a, b14Var);
        }
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: n */
    public static Object[] m12386n(Object[] objArr, int i, int i2, b14 b14Var) {
        Object[] objArrM12386n;
        int iM7060u = m15.m7060u(i2, i);
        if (i == 5) {
            b14Var.f1949a = objArr[iM7060u];
            objArrM12386n = null;
        } else {
            Object obj = objArr[iM7060u];
            obj.getClass();
            objArrM12386n = m12386n((Object[]) obj, i - 5, i2, b14Var);
        }
        if (objArrM12386n == null && iM7060u == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iM7060u] = objArrM12386n;
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: t */
    public static Object[] m12387t(int i, int i2, Object obj, Object[] objArr) {
        int iM7060u = m15.m7060u(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iM7060u] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iM7060u];
        obj2.getClass();
        objArrCopyOf[iM7060u] = m12387t(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f41179k;
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: c */
    public final AbstractC0336j1 mo5421c(int i, Object obj) {
        int i2 = this.f41179k;
        gp4.m4240i(i, i2);
        if (i == i2) {
            return mo5422f(obj);
        }
        int iM12393s = m12393s();
        Object[] objArr = this.f41177i;
        if (i >= iM12393s) {
            return m12388m(i - iM12393s, obj, objArr);
        }
        b14 b14Var = new b14(null);
        return m12388m(0, b14Var.f1949a, m12385l(objArr, this.f41180l, i, obj, b14Var));
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: f */
    public final AbstractC0336j1 mo5422f(Object obj) {
        int iM12393s = m12393s();
        int i = this.f41179k;
        int i2 = i - iM12393s;
        Object[] objArr = this.f41177i;
        Object[] objArr2 = this.f41178j;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new y16(objArr, objArrCopyOf, i + 1, this.f41180l);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return m12389o(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        gp4.m4239h(i, mo34a());
        if (m12393s() <= i) {
            objArr = this.f41178j;
        } else {
            Object[] objArr2 = this.f41177i;
            for (int i2 = this.f41180l; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[m15.m7060u(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: h */
    public final z16 mo5424h() {
        return new z16(this, this.f41177i, this.f41178j, this.f41180l);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: i */
    public final AbstractC0336j1 mo5425i(C0301i1 c0301i1) {
        z16 z16Var = new z16(this, this.f41177i, this.f41178j, this.f41180l);
        z16Var.m12829B(c0301i1);
        return z16Var.m12836f();
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: j */
    public final AbstractC0336j1 mo5426j(int i) {
        gp4.m4239h(i, mo34a());
        int iM12393s = m12393s();
        int i2 = this.f41180l;
        Object[] objArr = this.f41177i;
        return i >= iM12393s ? m12392r(objArr, iM12393s, i2, i - iM12393s) : m12392r(m12391q(objArr, i2, i, new b14(this.f41178j[0])), iM12393s, i2, 0);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: k */
    public final AbstractC0336j1 mo5427k(int i, Object obj) {
        int i2 = this.f41179k;
        gp4.m4239h(i, i2);
        int iM12393s = m12393s();
        Object[] objArr = this.f41177i;
        Object[] objArr2 = this.f41178j;
        int i3 = this.f41180l;
        if (iM12393s > i) {
            return new y16(m12387t(i3, i, obj, objArr), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new y16(objArr, objArrCopyOf, i2, i3);
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final ListIterator listIterator(int i) {
        gp4.m4240i(i, this.f41179k);
        return new a26(i, this.f41179k, (this.f41180l / 5) + 1, this.f41177i, this.f41178j);
    }

    /* JADX INFO: renamed from: m */
    public final y16 m12388m(int i, Object obj, Object[] objArr) {
        int iM12393s = m12393s();
        int i2 = this.f41179k;
        int i3 = i2 - iM12393s;
        Object[] objArr2 = this.f41178j;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            r00.m9109r(i + 1, i, i3, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new y16(objArr, objArrCopyOf, i2 + 1, this.f41180l);
        }
        Object obj2 = objArr2[31];
        r00.m9109r(i + 1, i, i3 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m12389o(objArr, objArrCopyOf, objArr3);
    }

    /* JADX INFO: renamed from: o */
    public final y16 m12389o(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.f41179k;
        int i2 = i >> 5;
        int i3 = this.f41180l;
        if (i2 <= (1 << i3)) {
            return new y16(m12390p(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new y16(m12390p(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    /* JADX INFO: renamed from: p */
    public final Object[] m12390p(int i, Object[] objArr, Object[] objArr2) {
        int iM7060u = m15.m7060u(mo34a() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iM7060u] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iM7060u] = m12390p(i - 5, (Object[]) objArrCopyOf[iM7060u], objArr2);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: q */
    public final Object[] m12391q(Object[] objArr, int i, int i2, b14 b14Var) {
        int iM7060u = m15.m7060u(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iM7060u == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            r00.m9109r(iM7060u, iM7060u + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = b14Var.f1949a;
            b14Var.f1949a = objArr[iM7060u];
            return objArrCopyOf;
        }
        int iM7060u2 = objArr[31] == null ? m15.m7060u(m12393s() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iM7060u + 1;
        if (i4 <= iM7060u2) {
            while (true) {
                Object obj = objArrCopyOf2[iM7060u2];
                obj.getClass();
                objArrCopyOf2[iM7060u2] = m12391q((Object[]) obj, i3, 0, b14Var);
                if (iM7060u2 == i4) {
                    break;
                }
                iM7060u2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM7060u];
        obj2.getClass();
        objArrCopyOf2[iM7060u] = m12391q((Object[]) obj2, i3, i2, b14Var);
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC0336j1 m12392r(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.f41179k - i;
        if (i4 != 1) {
            Object[] objArr2 = this.f41178j;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                r00.m9109r(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new y16(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new kc8(objArr);
        }
        b14 b14Var = new b14(null);
        Object[] objArrM12386n = m12386n(objArr, i2, i - 1, b14Var);
        objArrM12386n.getClass();
        Object obj = b14Var.f1949a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrM12386n[1] != null) {
            return new y16(objArrM12386n, objArr3, i, i2);
        }
        Object obj2 = objArrM12386n[0];
        obj2.getClass();
        return new y16((Object[]) obj2, objArr3, i, i2 - 5);
    }

    /* JADX INFO: renamed from: s */
    public final int m12393s() {
        return (this.f41179k - 1) & (-32);
    }
}
