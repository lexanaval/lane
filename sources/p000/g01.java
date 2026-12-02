package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g01 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f10290m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10291n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f10292o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f10293p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f10294q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f10295r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g01(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f10290m = b;
        this.f10291n = obj;
        this.f10292o = obj2;
        this.f10293p = obj3;
        this.f10294q = obj4;
        this.f10295r = obj5;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10290m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((g01) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                ((g01) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((g01) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f10290m;
        Object obj2 = this.f10295r;
        Object obj3 = this.f10294q;
        Object obj4 = this.f10293p;
        Object obj5 = this.f10292o;
        switch (b) {
            case 0:
                g01 g01Var = new g01((h01) obj5, (im5) obj4, (C0058bh) obj3, (C0053bc) obj2, nn1Var);
                g01Var.f10291n = obj;
                return g01Var;
            case 1:
                return new g01((String) this.f10291n, (ai6) obj5, (y73) obj4, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 1);
            default:
                return new g01((bj6) this.f10291n, (za4) obj5, (jk4) obj4, (hj6) obj3, (y73) obj2, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        byte b = this.f10290m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f10295r;
        Object obj3 = this.f10294q;
        Object obj4 = this.f10293p;
        Object obj5 = this.f10292o;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f10291n;
                h01 h01Var = (h01) obj5;
                nn1 nn1Var = null;
                e65.m2776G(zo1Var, null, null, new C0594q(h01Var, (im5) obj4, (C0058bh) obj3, nn1Var, (byte) 21), 3);
                return e65.m2776G(zo1Var, null, null, new C0520o(h01Var, (C0053bc) obj2, nn1Var, (byte) 19), 3);
            case 1:
                yy4.m12769w(obj);
                ef5 ef5Var = (ef5) obj3;
                String str = ((z24) ef5Var.getValue()).f42760u;
                if (str != null && ((Boolean) ((ef5) obj2).getValue()).booleanValue() && z14.m12812k(((z24) ef5Var.getValue()).f42740a, (String) this.f10291n)) {
                    y24 y24Var = ((ai6) obj5).f861c;
                    mg8 mg8Var = y24Var.f41202l;
                    if (y24Var.m12402d() && z14.m12812k(((z24) mg8Var.getValue()).f42760u, str)) {
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, z24.m12867b((z24) value, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, null, null, false, null, null, 3145727)));
                        ((y73) obj4).mo37c(str);
                    }
                }
                return dc9Var;
            default:
                za4 za4Var = (za4) obj5;
                jk4 jk4Var = (jk4) obj4;
                yy4.m12769w(obj);
                bj6 bj6Var = (bj6) this.f10291n;
                mg8 mg8Var2 = bj6Var.f2752p;
                bj6Var.m1208s();
                if (bj6Var.m1192a(bj6Var.f2760x) && (za4Var != null || !bj6Var.f2758v.contains(cr4.m2084u(jk4Var, null)))) {
                    if (bj6Var.f2735G != null) {
                        uj6 uj6Var = (uj6) mg8Var2.getValue();
                        String strM2084u = cr4.m2084u(jk4Var, za4Var);
                        jk4 jk4Var2 = ((uj6) mg8Var2.getValue()).f35781b;
                        mg8Var2.m7181m(null, uj6.m10725a(uj6Var, true, null, null, null, null, false, 0, 0, null, 0L, 0L, 0L, strM2084u.equals(jk4Var2 != null ? cr4.m2084u(jk4Var2, ((uj6) mg8Var2.getValue()).f35796q) : null) ? ((uj6) mg8Var2.getValue()).f35793n : jd4.m5641b(mc4.f21277Ed, new Object[0]), false, null, null, 253950));
                    } else {
                        String str2 = jk4Var.f16351a;
                        if (str2 != null && !nl8.m7654p0(str2)) {
                            xf8 xf8Var = bj6Var.f2733E;
                            if (xf8Var != null) {
                                xf8Var.mo895i(null);
                            }
                            long j = bj6Var.f2729A + 1;
                            bj6Var.f2729A = j;
                            ni6 ni6Var = bj6Var.f2760x;
                            bj6Var.f2736H = false;
                            hj6 hj6Var = (hj6) obj3;
                            if (hj6Var == null) {
                                hj6Var = hj6.f12914i;
                            }
                            uj6 uj6Var2 = new uj6(jk4Var, hj6Var, za4Var, 163804);
                            mg8Var2.getClass();
                            mg8Var2.m7181m(null, uj6Var2);
                            bj6Var.f2733E = e65.m2776G(bj6Var.f2751o, null, null, new ri6(bj6Var, ni6Var, (y73) obj2, j, (jk4) obj4, (za4) obj5, (hj6) obj3, null), 3);
                        }
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g01(h01 h01Var, im5 im5Var, C0058bh c0058bh, C0053bc c0053bc, nn1 nn1Var) {
        super(2, nn1Var);
        this.f10290m = (byte) 0;
        this.f10292o = h01Var;
        this.f10293p = im5Var;
        this.f10294q = c0058bh;
        this.f10295r = c0053bc;
    }
}
