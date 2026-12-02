package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0052bb implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2394i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f2395j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2396k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2397l;

    public /* synthetic */ C0052bb(fh3 fh3Var, long j, String str) {
        this.f2394i = (byte) 3;
        this.f2397l = fh3Var;
        this.f2395j = j;
        this.f2396k = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Object value;
        ng3 ng3VarM7495a;
        byte b = this.f2394i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f2396k;
        Object obj4 = this.f2397l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                jo7.m5794a((C0421lb) obj4, this.f2395j, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 1:
                ((Integer) obj2).getClass();
                jo7.m5795b(i15.m4828F(385), this.f2395j, (k93) obj, (ob5) obj3, (String) obj4);
                return dc9Var;
            case 2:
                iw5 iw5Var = (iw5) obj4;
                n83 n83Var = (n83) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    cp4.m2024g(this.f2395j, ((e15) k93Var.m6078j(h15.f12043a)).f7019b.f9107m, e72.m2831y(417635459, new C0090cd(iw5Var, n83Var, (byte) 11), k93Var), k93Var, 384);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 3:
                fh3 fh3Var = (fh3) obj4;
                String str = (String) obj3;
                lg3 lg3Var = (lg3) obj;
                oe9 oe9Var = (oe9) obj2;
                lg3Var.getClass();
                oe9Var.getClass();
                mg8 mg8Var = fh3Var.f9435l;
                do {
                    value = mg8Var.getValue();
                    ng3VarM7495a = (ng3) value;
                    if (!z14.m12812k(oe9Var.f25267f, "preparing")) {
                        if (z14.m12812k(ng3VarM7495a != null ? ng3VarM7495a.f23782a : null, lg3Var) && z14.m12812k(fh3Var.m3508c(), lg3Var)) {
                            if (this.f2395j == fh3Var.f9438o) {
                                og3 og3VarM7496b = ng3VarM7495a.m7496b();
                                List list = ng3VarM7495a.f23783b;
                                oe9 oe9Var2 = og3VarM7496b != null ? og3VarM7496b.f25343a : null;
                                if (oe9Var2 == null || z14.m12812k(oe9Var2.f25264c, oe9Var.f25264c)) {
                                    og3 og3Var = (og3) xb1.m12068s0(list);
                                    if (z14.m12812k(og3Var != null ? og3Var.f25343a.f25271j : null, str)) {
                                        if (list == null || !list.isEmpty()) {
                                            Iterator it = list.iterator();
                                            do {
                                                if (!it.hasNext()) {
                                                    ng3VarM7495a = ng3.m7495a(ng3VarM7495a, xb1.m12074y0(list, new og3(oe9Var, str, fh3Var.m3515j())), null, null, null, false, false, 0L, 0L, null, null, 2045);
                                                }
                                            } while (!z14.m12812k(((og3) it.next()).f25344b, str));
                                        } else {
                                            ng3VarM7495a = ng3.m7495a(ng3VarM7495a, xb1.m12074y0(list, new og3(oe9Var, str, fh3Var.m3515j())), null, null, null, false, false, 0L, 0L, null, null, 2045);
                                        }
                                    }
                                } else {
                                    ng3VarM7495a = ng3.m7495a(ng3VarM7495a, null, null, null, null, true, false, ng3VarM7495a.f23789h + 1, 0L, null, null, 1887);
                                }
                            }
                        }
                    }
                } while (!mg8Var.m7179k(value, ng3VarM7495a));
                return oe9Var;
            case 4:
                ((Integer) obj2).getClass();
                wk4.m11576a(this.f2395j, (w73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                tt4.m10377c(this.f2395j, (w73) obj4, (w73) obj3, (k93) obj, i15.m4828F(49));
                return dc9Var;
            default:
                lx8 lx8Var = (lx8) obj4;
                bh1 bh1Var = (bh1) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vz4.m11189c(this.f2395j, lx8Var, bh1Var, k93Var2, 0);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0052bb(long j, Object obj, n83 n83Var, byte b) {
        this.f2394i = b;
        this.f2395j = j;
        this.f2397l = obj;
        this.f2396k = n83Var;
    }

    public /* synthetic */ C0052bb(long j, w73 w73Var, Object obj, int i, byte b) {
        this.f2394i = b;
        this.f2395j = j;
        this.f2397l = w73Var;
        this.f2396k = obj;
    }

    public /* synthetic */ C0052bb(Object obj, long j, ob5 ob5Var, int i, byte b) {
        this.f2394i = b;
        this.f2397l = obj;
        this.f2395j = j;
        this.f2396k = ob5Var;
    }
}
