package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p16 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final t89[] f26634i;

    /* JADX INFO: renamed from: j */
    public int f26635j;

    /* JADX INFO: renamed from: k */
    public boolean f26636k = true;

    public p16(s89 s89Var, t89[] t89VarArr) {
        this.f26634i = t89VarArr;
        t89VarArr[0].m10117a(s89Var.f31803d, Integer.bitCount(s89Var.f31800a) << 1, 0);
        this.f26635j = 0;
        m8255a();
    }

    /* JADX INFO: renamed from: a */
    public final void m8255a() {
        int i = this.f26635j;
        t89[] t89VarArr = this.f26634i;
        t89 t89Var = t89VarArr[i];
        if (t89Var.f33561k < t89Var.f33560j) {
            return;
        }
        while (-1 < i) {
            int iM8256c = m8256c(i);
            if (iM8256c == -1) {
                t89 t89Var2 = t89VarArr[i];
                int i2 = t89Var2.f33561k;
                Object[] objArr = t89Var2.f33559i;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    t89Var2.f33561k = i2 + 1;
                    iM8256c = m8256c(i);
                }
            }
            if (iM8256c != -1) {
                this.f26635j = iM8256c;
                return;
            }
            if (i > 0) {
                t89 t89Var3 = t89VarArr[i - 1];
                int i3 = t89Var3.f33561k;
                int length2 = t89Var3.f33559i.length;
                t89Var3.f33561k = i3 + 1;
            }
            t89VarArr[i].m10117a(s89.f31799e.f31803d, 0, 0);
            i--;
        }
        this.f26636k = false;
    }

    /* JADX INFO: renamed from: c */
    public final int m8256c(int i) {
        t89[] t89VarArr = this.f26634i;
        t89 t89Var = t89VarArr[i];
        int i2 = t89Var.f33561k;
        if (i2 < t89Var.f33560j) {
            return i;
        }
        Object[] objArr = t89Var.f33559i;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        s89 s89Var = (s89) obj;
        if (i == 6) {
            t89 t89Var2 = t89VarArr[i + 1];
            Object[] objArr2 = s89Var.f31803d;
            t89Var2.m10117a(objArr2, objArr2.length, 0);
        } else {
            t89VarArr[i + 1].m10117a(s89Var.f31803d, Integer.bitCount(s89Var.f31800a) << 1, 0);
        }
        return m8256c(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26636k;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f26636k) {
            bf2.m1136e();
            return null;
        }
        Object next = this.f26634i[this.f26635j].next();
        m8255a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
