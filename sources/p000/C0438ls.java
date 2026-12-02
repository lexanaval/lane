package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ls */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0438ls implements s15 {

    /* JADX INFO: renamed from: a */
    public final C0920ys f20301a;

    /* JADX INFO: renamed from: b */
    public boolean f20302b;

    public C0438ls(C0920ys c0920ys) {
        this.f20301a = c0920ys;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo29q = ((o15) list.get(0)).mo29q(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iMo29q2 = ((o15) list.get(i2)).mo29q(i);
                if (iMo29q2 > iMo29q) {
                    iMo29q = iMo29q2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iMo29q;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        ky5 ky5Var = this.f20301a.f42286b;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            l36 l36VarMo30s = ((o15) list.get(i)).mo30s(j);
            iMax = Math.max(iMax, l36VarMo30s.f19043i);
            iMax2 = Math.max(iMax2, l36VarMo30s.f19044j);
            arrayList.add(l36VarMo30s);
        }
        if (u15Var.mo1151o0()) {
            this.f20302b = true;
            ky5Var.setValue(new x04((((long) iMax) << 32) | (((long) iMax2) & 4294967295L)));
        } else if (!this.f20302b) {
            ky5Var.setValue(new x04((((long) iMax) << 32) | (((long) iMax2) & 4294967295L)));
        }
        return u15Var.mo7507T(iMax, iMax2, xn2.f40641i, new C0808vr(arrayList, (byte) 1));
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: f */
    public final int mo1676f(t14 t14Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo28l = ((o15) list.get(0)).mo28l(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iMo28l2 = ((o15) list.get(i2)).mo28l(i);
                if (iMo28l2 > iMo28l) {
                    iMo28l = iMo28l2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iMo28l;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: g */
    public final int mo1677g(t14 t14Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo27a = ((o15) list.get(0)).mo27a(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iMo27a2 = ((o15) list.get(i2)).mo27a(i);
                if (iMo27a2 > iMo27a) {
                    iMo27a = iMo27a2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iMo27a;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: i */
    public final int mo1678i(t14 t14Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo26S = ((o15) list.get(0)).mo26S(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iMo26S2 = ((o15) list.get(i2)).mo26S(i);
                if (iMo26S2 > iMo26S) {
                    iMo26S = iMo26S2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iMo26S;
    }
}
