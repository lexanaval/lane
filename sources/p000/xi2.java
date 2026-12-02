package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xi2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40347m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f40348n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f40349o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f40350p;

    /* JADX INFO: renamed from: q */
    public Object f40351q;

    /* JADX INFO: renamed from: r */
    public Object f40352r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f40353s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f40354t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f40355u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Comparable f40356v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi2(l86 l86Var, j39 j39Var, String str, long j, cb6 cb6Var, String str2, String str3, String str4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40350p = l86Var;
        this.f40351q = j39Var;
        this.f40352r = str;
        this.f40349o = j;
        this.f40353s = cb6Var;
        this.f40354t = str2;
        this.f40355u = str3;
        this.f40356v = str4;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40347m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((xi2) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((xi2) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((xi2) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40347m;
        Comparable comparable = this.f40356v;
        Object obj2 = this.f40355u;
        Object obj3 = this.f40354t;
        Object obj4 = this.f40353s;
        switch (b) {
            case 0:
                xi2 xi2Var = new xi2((ArrayList) this.f40351q, (t38) this.f40352r, (zi2) obj4, (t07) obj3, this.f40349o, (cj2) obj2, (yy8) comparable, nn1Var);
                xi2Var.f40350p = obj;
                return xi2Var;
            case 1:
                return new xi2((l86) this.f40350p, (j39) this.f40351q, (String) this.f40352r, this.f40349o, (cb6) obj4, (String) obj3, (String) obj2, (String) comparable, nn1Var);
            default:
                xi2 xi2Var2 = new xi2((lx5) obj4, this.f40349o, (t04) obj3, (e42) obj2, (ce4) comparable, nn1Var);
                xi2Var2.f40350p = obj;
                return xi2Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM6553o;
        n56 n56Var;
        Object objM7738B;
        x47 x47Var;
        byte b = this.f40347m;
        dc9 dc9Var = dc9.f5870a;
        Comparable comparable = this.f40356v;
        Object obj2 = this.f40355u;
        Object obj3 = this.f40354t;
        Object obj4 = this.f40353s;
        ap1 ap1Var = ap1.f1423i;
        C0765ul c0765ul = null;
        switch (b) {
            case 0:
                int i = 0;
                zo1 zo1Var = (zo1) this.f40350p;
                boolean z = this.f40348n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ArrayList arrayList = (ArrayList) this.f40351q;
                t38 t38Var = (t38) this.f40352r;
                zi2 zi2Var = (zi2) obj4;
                t07 t07Var = (t07) obj3;
                cj2 cj2Var = (cj2) obj2;
                yy8 yy8Var = (yy8) comparable;
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj5 = arrayList.get(i);
                    i++;
                    arrayList2.add(e65.m2788l(zo1Var, null, null, new wi2(t38Var, zi2Var, t07Var, this.f40349o, (vh2) obj5, cj2Var, yy8Var, null), 3));
                }
                this.f40350p = null;
                this.f40348n = true;
                Object objM9089h = r00.m9089h(arrayList2, this);
                return objM9089h == ap1Var ? ap1Var : objM9089h;
            case 1:
                String str = (String) this.f40352r;
                j39 j39Var = (j39) this.f40351q;
                cb6 cb6Var = (cb6) obj4;
                l86 l86Var = (l86) this.f40350p;
                p86 p86Var = l86Var.f19353b;
                l58 l58Var = l86Var.f19351a;
                boolean z2 = this.f40348n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f40348n = true;
                    objM6553o = l58.m6553o(l58Var, j39Var, str, this);
                    if (objM6553o == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM6553o = obj;
                }
                qq7 qq7Var = (qq7) objM6553o;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                pq7 pq7Var = qq7Var instanceof pq7 ? (pq7) qq7Var : null;
                if (pq7Var == null || (n56Var = (n56) pq7Var.f27693a) == null) {
                    return dc9Var;
                }
                sa6 sa6Var = (sa6) l86Var.f19399y.f32186i.getValue();
                if (l86Var.f19392u0 != this.f40349o || l58Var.f19175i.getValue() != cb6Var) {
                    return dc9Var;
                }
                List list = sa6Var.f32020n;
                long j = sa6Var.f32012f;
                int i2 = sa6Var.f32008b;
                if (!z14.m12812k(xb1.m12061l0(i2, list), (String) obj3) || !z14.m12812k(l86Var.m6618N(i2).f15858a, str) || !z14.m12812k(l86Var.f19355c.getValue(), (String) obj2) || !z14.m12812k(l86Var.f19359e.m10105h(), (String) comparable) || !l86.m6597T(sa6Var, l86Var, cb6Var) || n56Var.f23292j != cb6Var.m1658a()) {
                    return dc9Var;
                }
                l86Var.m6608A(false);
                g66 g66Var = l86Var.f19321K0;
                if (g66Var != null) {
                    g66Var.m3948g(j, false);
                }
                l86Var.f19361f.m10624g(false);
                l86Var.m6661u(o86.f24996n);
                l86Var.m6666x();
                l86Var.f19392u0++;
                l86Var.f19400y0 = true;
                mg8 mg8Var = l86Var.f19397x;
                sa6 sa6VarM9707a = sa6.m9707a(sa6Var, null, 0, xa6.f40018k, false, false, 0L, 0L, null, null, false, null, null, null, null, null, null, null, null, null, null, n56Var.f23292j, 1048563);
                mg8Var.getClass();
                mg8Var.m7181m(null, sa6VarM9707a);
                l86.m6596S(l86Var, 5, 0, null, null, 30);
                v86 v86VarM10976a = v86.m10976a(lq4.m6942a(j39Var, n56Var, e19.f7035j), l86Var.f19402z0, null, null, 129023);
                boolean z3 = l86Var.f19327N0;
                wh5 wh5Var = (wh5) p86Var;
                wh5Var.getClass();
                wh5Var.m11519d(v86VarM10976a, z3, 0);
                if (j <= 0) {
                    return dc9Var;
                }
                ((wh5) p86Var).m11524i(j);
                return dc9Var;
            default:
                x47 x47Var2 = (x47) this.f40350p;
                boolean z4 = this.f40348n;
                try {
                    if (!z4) {
                        yy4.m12769w(obj);
                        try {
                            this.f40350p = null;
                            this.f40351q = x47Var2;
                            this.f40352r = x47Var2;
                            this.f40348n = true;
                            objM7738B = nv4.m7738B((lx5) obj4, this.f40349o, (t04) obj3, (e42) obj2, (ce4) comparable, this);
                            if (objM7738B == ap1Var) {
                                return ap1Var;
                            }
                            x47Var = x47Var2;
                            c0765ul = (C0765ul) objM7738B;
                        } catch (Exception unused) {
                        }
                    } else {
                        if (!z4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x47Var2 = (x47) this.f40352r;
                        x47 x47Var3 = (x47) this.f40351q;
                        try {
                            yy4.m12769w(obj);
                            x47Var = x47Var3;
                            objM7738B = obj;
                            try {
                                c0765ul = (C0765ul) objM7738B;
                            } catch (Exception unused2) {
                                x47Var2 = x47Var;
                            }
                        } catch (Exception unused3) {
                            x47Var2 = x47Var3;
                        }
                    }
                    x47Var2.setValue(c0765ul);
                    return dc9Var;
                } catch (CancellationException e) {
                    throw e;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi2(lx5 lx5Var, long j, t04 t04Var, e42 e42Var, ce4 ce4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40353s = lx5Var;
        this.f40349o = j;
        this.f40354t = t04Var;
        this.f40355u = e42Var;
        this.f40356v = ce4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi2(ArrayList arrayList, t38 t38Var, zi2 zi2Var, t07 t07Var, long j, cj2 cj2Var, yy8 yy8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40351q = arrayList;
        this.f40352r = t38Var;
        this.f40353s = zi2Var;
        this.f40354t = t07Var;
        this.f40349o = j;
        this.f40355u = cj2Var;
        this.f40356v = yy8Var;
    }
}
