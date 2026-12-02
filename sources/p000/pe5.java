package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pe5 {

    /* JADX INFO: renamed from: a */
    public Object[] f27193a;

    /* JADX INFO: renamed from: b */
    public int f27194b;

    /* JADX INFO: renamed from: c */
    public ne5 f27195c;

    public pe5(int i) {
        this.f27193a = i == 0 ? bp5.f3094a : new Object[i];
    }

    /* JADX INFO: renamed from: a */
    public final void m8393a(Object obj) {
        int i = this.f27194b + 1;
        Object[] objArr = this.f27193a;
        if (objArr.length < i) {
            m8406n(i, objArr);
        }
        Object[] objArr2 = this.f27193a;
        int i2 = this.f27194b;
        objArr2[i2] = obj;
        this.f27194b = i2 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m8394b(pe5 pe5Var) {
        pe5Var.getClass();
        if (pe5Var.m8401i()) {
            return;
        }
        int i = this.f27194b + pe5Var.f27194b;
        Object[] objArr = this.f27193a;
        if (objArr.length < i) {
            m8406n(i, objArr);
        }
        r00.m9109r(this.f27194b, 0, pe5Var.f27194b, pe5Var.f27193a, this.f27193a);
        this.f27194b += pe5Var.f27194b;
    }

    /* JADX INFO: renamed from: c */
    public final void m8395c(List list) {
        if (list.isEmpty()) {
            return;
        }
        int i = this.f27194b;
        int size = list.size() + i;
        Object[] objArr = this.f27193a;
        if (objArr.length < size) {
            m8406n(size, objArr);
        }
        Object[] objArr2 = this.f27193a;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this.f27194b = list.size() + this.f27194b;
    }

    /* JADX INFO: renamed from: d */
    public final void m8396d() {
        r00.m9052D(0, this.f27194b, null, this.f27193a);
        this.f27194b = 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8397e(Object obj) {
        return m8400h(obj) >= 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pe5) {
            pe5 pe5Var = (pe5) obj;
            int i = pe5Var.f27194b;
            int i2 = this.f27194b;
            if (i == i2) {
                Object[] objArr = this.f27193a;
                Object[] objArr2 = pe5Var.f27193a;
                s04 s04VarM7740D = nv4.m7740D(0, i2);
                int i3 = s04VarM7740D.f28185i;
                int i4 = s04VarM7740D.f28186j;
                if (i3 > i4) {
                    return true;
                }
                while (z14.m12812k(objArr[i3], objArr2[i3])) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Object m8398f() {
        if (!m8401i()) {
            return this.f27193a[0];
        }
        px7.m8571h("ObjectList is empty.");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Object m8399g(int i) {
        if (i >= 0 && i < this.f27194b) {
            return this.f27193a[i];
        }
        m8408p(i);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final int m8400h(Object obj) {
        Object[] objArr = this.f27193a;
        int i = 0;
        if (obj == null) {
            int i2 = this.f27194b;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int i3 = this.f27194b;
        while (i < i3) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int hashCode() {
        Object[] objArr = this.f27193a;
        int i = this.f27194b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8401i() {
        return this.f27194b == 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8402j() {
        return this.f27194b != 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8403k(Object obj) {
        int iM8400h = m8400h(obj);
        if (iM8400h < 0) {
            return false;
        }
        m8404l(iM8400h);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final Object m8404l(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f27194b)) {
            m8408p(i);
            throw null;
        }
        Object[] objArr = this.f27193a;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            r00.m9109r(i, i + 1, i2, objArr, objArr);
        }
        int i3 = this.f27194b - 1;
        this.f27194b = i3;
        objArr[i3] = null;
        return obj;
    }

    /* JADX INFO: renamed from: m */
    public final void m8405m(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.f27194b) || i2 < 0 || i2 > i3) {
            b85.m934c(this.f27194b, tc5.m10178u("Start (", i, ") and end (", i2, ") must be in 0.."));
            return;
        }
        if (i2 < i) {
            throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.f27193a;
                r00.m9109r(i, i2, i3, objArr, objArr);
            }
            int i4 = this.f27194b;
            int i5 = i4 - (i2 - i);
            r00.m9052D(i5, i4, null, this.f27193a);
            this.f27194b = i5;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m8406n(int i, Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        r00.m9109r(0, 0, length, objArr, objArr2);
        this.f27193a = objArr2;
    }

    /* JADX INFO: renamed from: o */
    public final Object m8407o(int i, Object obj) {
        if (i < 0 || i >= this.f27194b) {
            m8408p(i);
            throw null;
        }
        Object[] objArr = this.f27193a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: p */
    public final void m8408p(int i) {
        StringBuilder sbM10175r = tc5.m10175r(i, "Index ", " must be in 0..");
        sbM10175r.append(this.f27194b - 1);
        throw new IndexOutOfBoundsException(sbM10175r.toString());
    }

    /* JADX INFO: renamed from: q */
    public final void m8409q(int i) {
        StringBuilder sbM10175r = tc5.m10175r(i, "Index ", " must be in 0..");
        sbM10175r.append(this.f27194b);
        throw new IndexOutOfBoundsException(sbM10175r.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.f27193a;
        int i = this.f27194b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ pe5() {
        this(16);
    }
}
