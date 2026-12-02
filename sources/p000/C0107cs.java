package p000;

import java.util.List;

/* JADX INFO: renamed from: cs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0107cs implements s15 {

    /* JADX INFO: renamed from: a */
    public final C0401ks f5010a;

    /* JADX INFO: renamed from: b */
    public l36[] f5011b;

    /* JADX INFO: renamed from: c */
    public l36[] f5012c;

    /* JADX INFO: renamed from: d */
    public int f5013d;

    /* JADX INFO: renamed from: e */
    public int f5014e;

    /* JADX INFO: renamed from: f */
    public int f5015f;

    /* JADX INFO: renamed from: g */
    public int f5016g;

    /* JADX INFO: renamed from: h */
    public final C0069bs f5017h = new C0069bs(this, (byte) 1);

    /* JADX INFO: renamed from: i */
    public final C0069bs f5018i = new C0069bs(this, (byte) 0);

    public C0107cs(C0401ks c0401ks) {
        this.f5010a = c0401ks;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((o15) list.get(0)).mo29q(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((o15) list.get(i2)).mo29q(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        ox5 ox5Var;
        int size = list.size();
        l36[] l36VarArr = new l36[size];
        int size2 = list.size();
        long j2 = 0;
        for (int i = 0; i < size2; i++) {
            o15 o15Var = (o15) list.get(i);
            Object objMo31y = o15Var.mo31y();
            C0217fs c0217fs = objMo31y instanceof C0217fs ? (C0217fs) objMo31y : null;
            if (c0217fs != null && ((Boolean) c0217fs.f9901i.getValue()).booleanValue()) {
                l36 l36VarMo30s = o15Var.mo30s(j);
                long j3 = (((long) l36VarMo30s.f19043i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L);
                l36VarArr[i] = l36VarMo30s;
                j2 = j3;
            }
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            o15 o15Var2 = (o15) list.get(i2);
            if (l36VarArr[i2] == null) {
                l36VarArr[i2] = o15Var2.mo30s(j);
            }
        }
        if (u15Var.mo1151o0()) {
            ox5Var = new ox5(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)));
        } else {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                l36 l36Var = l36VarArr[i5];
                if (l36Var != null) {
                    Object objMo31y2 = ((o15) list.get(i5)).mo31y();
                    C0217fs c0217fs2 = objMo31y2 instanceof C0217fs ? (C0217fs) objMo31y2 : null;
                    if (c0217fs2 == null || !((Boolean) c0217fs2.f9902j.getValue()).booleanValue()) {
                        int i6 = l36Var.f19043i;
                        if (i6 > i3) {
                            i3 = i6;
                        }
                        int i7 = l36Var.f19044j;
                        if (i7 > i4) {
                            i4 = i7;
                        }
                    }
                }
            }
            ox5Var = new ox5(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        int iIntValue = ((Number) ox5Var.f26456i).intValue();
        int iIntValue2 = ((Number) ox5Var.f26457j).intValue();
        boolean zMo1151o0 = u15Var.mo1151o0();
        xn2 xn2Var = xn2.f40641i;
        if (zMo1151o0) {
            this.f5011b = l36VarArr;
            this.f5013d = iIntValue;
            this.f5015f = iIntValue2;
            return u15Var.mo7507T(iIntValue, iIntValue2, xn2Var, this.f5017h);
        }
        this.f5010a.f18524c.setValue(new x04((((long) iIntValue) << 32) | (((long) iIntValue2) & 4294967295L)));
        this.f5012c = l36VarArr;
        this.f5014e = iIntValue;
        this.f5016g = iIntValue2;
        return u15Var.mo7507T(iIntValue, iIntValue2, xn2Var, this.f5018i);
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: f */
    public final int mo1676f(t14 t14Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((o15) list.get(0)).mo28l(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((o15) list.get(i2)).mo28l(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: g */
    public final int mo1677g(t14 t14Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((o15) list.get(0)).mo27a(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((o15) list.get(i2)).mo27a(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: i */
    public final int mo1678i(t14 t14Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((o15) list.get(0)).mo26S(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((o15) list.get(i2)).mo26S(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
