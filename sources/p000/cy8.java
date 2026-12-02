package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cy8 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ long f5277b = t00.f33165a.objectFieldOffset(cy8.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public jr2[] f5278a;

    /* JADX INFO: renamed from: a */
    public final void m2170a(jr2 jr2Var) {
        jr2Var.m5837d((kr2) this);
        jr2[] jr2VarArr = this.f5278a;
        if (jr2VarArr == null) {
            jr2VarArr = new jr2[4];
            this.f5278a = jr2VarArr;
        } else if (m2171b() >= jr2VarArr.length) {
            jr2VarArr = (jr2[]) Arrays.copyOf(jr2VarArr, m2171b() << 1);
            this.f5278a = jr2VarArr;
        }
        int iM2171b = m2171b();
        t00.f33165a.putIntVolatile(this, f5277b, iM2171b + 1);
        jr2VarArr[iM2171b] = jr2Var;
        jr2Var.f16703j = iM2171b;
        m2173d(iM2171b);
    }

    /* JADX INFO: renamed from: b */
    public final int m2171b() {
        return t00.f33165a.getIntVolatile(this, f5277b);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074 A[LOOP:0: B:9:0x003c->B:18:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[EDGE_INSN: B:21:0x0079->B:19:0x0079 BREAK  A[LOOP:0: B:9:0x003c->B:18:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0079 A[EDGE_INSN: B:22:0x0079->B:19:0x0079 BREAK  A[LOOP:0: B:9:0x003c->B:18:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final jr2 m2172c(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f5278a;
        objArr2.getClass();
        t00.f33165a.putIntVolatile(this, f5277b, m2171b() - 1);
        if (i < m2171b()) {
            m2174e(i, m2171b());
            int i5 = (i - 1) / 2;
            if (i <= 0) {
                while (true) {
                    i2 = i << 1;
                    i3 = i2 + 1;
                    if (i3 < m2171b()) {
                        break;
                        break;
                    }
                    objArr = this.f5278a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < m2171b()) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) > 0) {
                        break;
                        break;
                    }
                    m2174e(i, i4);
                    i = i4;
                }
            } else {
                jr2 jr2Var = objArr2[i];
                jr2Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (jr2Var.compareTo(obj2) >= 0) {
                    while (true) {
                        i2 = i << 1;
                        i3 = i2 + 1;
                        if (i3 < m2171b()) {
                            break;
                        }
                        objArr = this.f5278a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < m2171b()) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) > 0) {
                            break;
                        }
                        m2174e(i, i4);
                        i = i4;
                    }
                } else {
                    m2174e(i, i5);
                    m2173d(i5);
                }
            }
        }
        jr2 jr2Var2 = objArr2[m2171b()];
        jr2Var2.getClass();
        jr2Var2.m5837d(null);
        jr2Var2.f16703j = -1;
        objArr2[m2171b()] = null;
        return jr2Var2;
    }

    /* JADX INFO: renamed from: d */
    public final void m2173d(int i) {
        while (i > 0) {
            jr2[] jr2VarArr = this.f5278a;
            jr2VarArr.getClass();
            int i2 = (i - 1) / 2;
            jr2 jr2Var = jr2VarArr[i2];
            jr2Var.getClass();
            jr2 jr2Var2 = jr2VarArr[i];
            jr2Var2.getClass();
            if (jr2Var.compareTo(jr2Var2) <= 0) {
                return;
            }
            m2174e(i, i2);
            i = i2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2174e(int i, int i2) {
        jr2[] jr2VarArr = this.f5278a;
        jr2VarArr.getClass();
        jr2 jr2Var = jr2VarArr[i2];
        jr2Var.getClass();
        jr2 jr2Var2 = jr2VarArr[i];
        jr2Var2.getClass();
        jr2VarArr[i] = jr2Var;
        jr2VarArr[i2] = jr2Var2;
        jr2Var.f16703j = i;
        jr2Var2.f16703j = i2;
    }
}
