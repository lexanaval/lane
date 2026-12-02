package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sz0 implements s15 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0648rf f33112a;

    /* JADX INFO: renamed from: b */
    public final boolean f33113b;

    public sz0(InterfaceC0648rf interfaceC0648rf, boolean z) {
        this.f33112a = interfaceC0648rf;
        this.f33113b = z;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        int iM7605j;
        int iM7604i;
        l36 l36VarMo30s;
        boolean zIsEmpty = list.isEmpty();
        xn2 xn2Var = xn2.f40641i;
        if (zIsEmpty) {
            return u15Var.mo7507T(nl1.m7605j(j), nl1.m7604i(j), xn2Var, new op0((byte) 22));
        }
        long j2 = this.f33113b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            o15 o15Var = (o15) list.get(0);
            Object objMo31y = o15Var.mo31y();
            oz0 oz0Var = objMo31y instanceof oz0 ? (oz0) objMo31y : null;
            if (oz0Var != null ? oz0Var.f26500x : false) {
                iM7605j = nl1.m7605j(j);
                iM7604i = nl1.m7604i(j);
                int iM7605j2 = nl1.m7605j(j);
                int iM7604i2 = nl1.m7604i(j);
                if (!((iM7605j2 >= 0) & (iM7604i2 >= 0))) {
                    uy3.m10832a("width and height must be >= 0");
                }
                l36VarMo30s = o15Var.mo30s(ol1.m8078h(iM7605j2, iM7605j2, iM7604i2, iM7604i2));
            } else {
                l36VarMo30s = o15Var.mo30s(j2);
                iM7605j = Math.max(nl1.m7605j(j), l36VarMo30s.f19043i);
                iM7604i = Math.max(nl1.m7604i(j), l36VarMo30s.f19044j);
            }
            int i = iM7604i;
            int i2 = iM7605j;
            return u15Var.mo7507T(i2, i, xn2Var, new rz0(l36VarMo30s, o15Var, u15Var, i2, i, this));
        }
        l36[] l36VarArr = new l36[list.size()];
        ak7 ak7Var = new ak7();
        ak7Var.f987i = nl1.m7605j(j);
        ak7 ak7Var2 = new ak7();
        ak7Var2.f987i = nl1.m7604i(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            o15 o15Var2 = (o15) list.get(i3);
            Object objMo31y2 = o15Var2.mo31y();
            oz0 oz0Var2 = objMo31y2 instanceof oz0 ? (oz0) objMo31y2 : null;
            if (oz0Var2 != null ? oz0Var2.f26500x : false) {
                z = true;
            } else {
                l36 l36VarMo30s2 = o15Var2.mo30s(j2);
                l36VarArr[i3] = l36VarMo30s2;
                ak7Var.f987i = Math.max(ak7Var.f987i, l36VarMo30s2.f19043i);
                ak7Var2.f987i = Math.max(ak7Var2.f987i, l36VarMo30s2.f19044j);
            }
        }
        if (z) {
            int i4 = ak7Var.f987i;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = ak7Var2.f987i;
            long jM8071a = ol1.m8071a(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                o15 o15Var3 = (o15) list.get(i7);
                Object objMo31y3 = o15Var3.mo31y();
                oz0 oz0Var3 = objMo31y3 instanceof oz0 ? (oz0) objMo31y3 : null;
                if (oz0Var3 != null ? oz0Var3.f26500x : false) {
                    l36VarArr[i7] = o15Var3.mo30s(jM8071a);
                }
            }
        }
        return u15Var.mo7507T(ak7Var.f987i, ak7Var2.f987i, xn2Var, new sr0(l36VarArr, list, u15Var, ak7Var, ak7Var2, this, (byte) 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz0)) {
            return false;
        }
        sz0 sz0Var = (sz0) obj;
        return z14.m12812k(this.f33112a, sz0Var.f33112a) && this.f33113b == sz0Var.f33113b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33113b) + (this.f33112a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f33112a + ", propagateMinConstraints=" + this.f33113b + ")";
    }
}
