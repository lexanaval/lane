package p000;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class r16 extends p16 {

    /* JADX INFO: renamed from: l */
    public final q16 f29764l;

    /* JADX INFO: renamed from: m */
    public Object f29765m;

    /* JADX INFO: renamed from: n */
    public boolean f29766n;

    /* JADX INFO: renamed from: o */
    public int f29767o;

    public r16(q16 q16Var, t89[] t89VarArr) {
        super(q16Var.f28221k, t89VarArr);
        this.f29764l = q16Var;
        this.f29767o = q16Var.f28223m;
    }

    /* JADX INFO: renamed from: d */
    public final void m9133d(int i, s89 s89Var, Object obj, int i2) {
        int i3 = i2 * 5;
        t89[] t89VarArr = this.f26634i;
        if (i3 <= 30) {
            int iM5956m = 1 << k15.m5956m(i, i3);
            if (s89Var.m9688h(iM5956m)) {
                t89VarArr[i2].m10117a(s89Var.f31803d, Integer.bitCount(s89Var.f31800a) << 1, s89Var.m9686f(iM5956m));
                this.f26635j = i2;
                return;
            } else {
                int iM9699t = s89Var.m9699t(iM5956m);
                s89 s89VarM9698s = s89Var.m9698s(iM9699t);
                t89VarArr[i2].m10117a(s89Var.f31803d, Integer.bitCount(s89Var.f31800a) << 1, iM9699t);
                m9133d(i, s89VarM9698s, obj, i2 + 1);
                return;
            }
        }
        t89 t89Var = t89VarArr[i2];
        Object[] objArr = s89Var.f31803d;
        t89Var.m10117a(objArr, objArr.length, 0);
        while (true) {
            t89 t89Var2 = t89VarArr[i2];
            if (z14.m12812k(t89Var2.f33559i[t89Var2.f33561k], obj)) {
                this.f26635j = i2;
                return;
            } else {
                t89VarArr[i2].f33561k += 2;
            }
        }
    }

    @Override // p000.p16, java.util.Iterator
    public final Object next() {
        if (this.f29764l.f28223m != this.f29767o) {
            throw new ConcurrentModificationException();
        }
        if (!this.f26636k) {
            bf2.m1136e();
            return null;
        }
        t89 t89Var = this.f26634i[this.f26635j];
        this.f29765m = t89Var.f33559i[t89Var.f33561k];
        this.f29766n = true;
        return super.next();
    }

    @Override // p000.p16, java.util.Iterator
    public final void remove() {
        if (!this.f29766n) {
            throw new IllegalStateException();
        }
        boolean z = this.f26636k;
        q16 q16Var = this.f29764l;
        if (!z) {
            o99.m7876v(q16Var).remove(this.f29765m);
        } else {
            if (!z) {
                bf2.m1136e();
                return;
            }
            t89 t89Var = this.f26634i[this.f26635j];
            Object obj = t89Var.f33559i[t89Var.f33561k];
            o99.m7876v(q16Var).remove(this.f29765m);
            m9133d(obj != null ? obj.hashCode() : 0, q16Var.f28221k, obj, 0);
        }
        this.f29765m = null;
        this.f29766n = false;
        this.f29767o = q16Var.f28223m;
    }
}
