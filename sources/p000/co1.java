package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class co1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4687i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f4688j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f4689k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f4690l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f4691m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f4692n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f4693o;

    public /* synthetic */ co1(td1 td1Var, g39 g39Var, String str, Long l, String str2, boolean z) {
        this.f4687i = (byte) 3;
        this.f4689k = td1Var;
        this.f4690l = g39Var;
        this.f4691m = str;
        this.f4692n = l;
        this.f4693o = str2;
        this.f4688j = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        lw8 lw8Var;
        be4 be4Var;
        be4 be4Var2;
        byte b = this.f4687i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f4688j;
        Object obj2 = this.f4693o;
        Object obj3 = this.f4692n;
        Object obj4 = this.f4691m;
        Object obj5 = this.f4690l;
        Object obj6 = this.f4689k;
        boolean z2 = true;
        boolean z3 = true;
        switch (b) {
            case 0:
                sj4 sj4Var = (sj4) obj6;
                ky5 ky5Var = sj4Var.f32461o;
                dm9 dm9Var = (dm9) obj5;
                yu8 yu8Var = (yu8) obj4;
                bw8 bw8Var = (bw8) obj3;
                wq5 wq5Var = (wq5) obj2;
                be4 be4Var3 = (be4) obj;
                sj4Var.f32454h = be4Var3;
                tw8 tw8VarM9871d = sj4Var.m9871d();
                if (tw8VarM9871d != null) {
                    tw8VarM9871d.f34800b = be4Var3;
                }
                if (z) {
                    if (sj4Var.m9868a() == ee3.f7585j) {
                        if (((Boolean) sj4Var.f32458l.getValue()).booleanValue() && ((jj4) dm9Var).m5719b()) {
                            yu8Var.m12739s();
                        } else {
                            yu8Var.m12733m();
                        }
                        sj4Var.f32459m.setValue(Boolean.valueOf(v15.m10912w(yu8Var, true)));
                        sj4Var.f32460n.setValue(Boolean.valueOf(v15.m10912w(yu8Var, false)));
                        ky5Var.setValue(Boolean.valueOf(dx8.m2611d(bw8Var.f3362b)));
                    } else if (sj4Var.m9868a() == ee3.f7586k) {
                        ky5Var.setValue(Boolean.valueOf(v15.m10912w(yu8Var, true)));
                    }
                    dz0.m2644Y(sj4Var, bw8Var, wq5Var);
                    tw8 tw8VarM9871d2 = sj4Var.m9871d();
                    if (tw8VarM9871d2 != null && (lw8Var = sj4Var.f32451e) != null && sj4Var.m9869b() && (be4Var = tw8VarM9871d2.f34800b) != null && be4Var.mo639g() && (be4Var2 = tw8VarM9871d2.f34801c) != null) {
                        sw8 sw8Var = tw8VarM9871d2.f34799a;
                        C0804vn c0804vn = new C0804vn(be4Var, (byte) 7);
                        uj7 uj7VarM8895K = qr4.m8895K(be4Var);
                        uj7 uj7VarMo635N = be4Var.mo635N(be4Var2, false);
                        if (z14.m12812k((lw8) lw8Var.f20499a.f15321b.get(), lw8Var)) {
                            lw8Var.f20500b.mo3005c(bw8Var, wq5Var, sw8Var, c0804vn, uj7VarM8895K, uj7VarMo635N);
                        }
                    }
                }
                return dc9Var;
            case 1:
                List list = (List) obj6;
                Set set = (Set) obj3;
                y73 y73Var = (y73) obj2;
                sf4 sf4Var = (sf4) obj;
                sf4Var.getClass();
                sf4.m9780R(sf4Var, null, new wl5((byte) 27), new bh1(1766534252, true, new zm0(z2 ? 1 : 0, (y73) obj4, (String) obj5)), 5);
                if (z) {
                    sf4Var.m9781S(15, null, C0767un.f35899n, ld0.f19574i);
                } else {
                    sf4Var.m9781S(list.size(), new ov3(new wl5((byte) 28), list, (byte) 17), new C0791va(list, (byte) 21), new bh1(-1117249557, true, new am0(list, set, y73Var, (byte) 6)));
                }
                return dc9Var;
            case 2:
                List list2 = (List) obj6;
                String str = (String) obj5;
                w73 w73Var = (w73) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4.m7188S(mi4Var, "title", fy5.f10220e, 2);
                mi4Var.m7191T(list2.size(), new ov3(new h67((byte) 0), list2, (byte) 29), new C0791va(list2, (byte) 28), new bh1(802480018, true, new C0828wa(list2, (bz0) obj4, (y73) obj3, z3 ? 1 : 0)));
                if (z) {
                    mi4.m7188S(mi4Var, "loading", fy5.f10221f, 2);
                }
                if (str != null) {
                    mi4.m7188S(mi4Var, "error", new bh1(-830243145, true, new um0(str, w73Var, (byte) 8)), 2);
                }
                return dc9Var;
            default:
                td1 td1Var = (td1) obj6;
                g39 g39Var = (g39) obj5;
                String str2 = (String) obj4;
                Long l = (Long) obj3;
                String str3 = (String) obj2;
                ((x92) obj).getClass();
                td1Var.f33739a = true;
                str2.getClass();
                c39 c39Var = g39Var.f10452b;
                mg8 mg8Var = c39Var.f3658j;
                c39Var.m1533O();
                if (!nl8.m7654p0(str2) && ((d39) mg8Var.getValue()).f5447a == null) {
                    if (str3 == null || nl8.m7654p0(str3)) {
                        str3 = null;
                    }
                    c39Var.f3666r = str3;
                    c39Var.f3667s = false;
                    c39Var.f3668t = z;
                    c39Var.f3665q = l != null;
                    d39 d39VarM1542t = c39Var.m1542t(str2);
                    long j = 0;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue >= 0) {
                            j = jLongValue;
                        }
                    }
                    mg8Var.m7181m(null, d39.m2214b(d39VarM1542t, null, j, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -5, 15));
                    if (c39Var.f3659k.f36466a != null) {
                        c39Var.m1548z();
                        c39Var.m1547y();
                        if (l == null) {
                            c39Var.m1523E(false);
                        }
                    }
                }
                return new f90(td1Var, g39Var, (byte) 23);
        }
    }

    public /* synthetic */ co1(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f4687i = b;
        this.f4689k = obj;
        this.f4688j = z;
        this.f4690l = obj2;
        this.f4691m = obj3;
        this.f4692n = obj4;
        this.f4693o = obj5;
    }

    public /* synthetic */ co1(boolean z, List list, String str, y73 y73Var, Set set, y73 y73Var2) {
        this.f4687i = (byte) 1;
        this.f4688j = z;
        this.f4689k = list;
        this.f4690l = str;
        this.f4691m = y73Var;
        this.f4692n = set;
        this.f4693o = y73Var2;
    }
}
