package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mj2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22304i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f22305j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f22306k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f22307l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f22308m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f22309n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f22310o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f22311p;

    public /* synthetic */ mj2(dp2 dp2Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, hy5 hy5Var) {
        this.f22306k = dp2Var;
        this.f22307l = hy5Var;
        this.f22305j = ef5Var;
        this.f22308m = ef5Var2;
        this.f22309n = ef5Var3;
        this.f22310o = ef5Var4;
        this.f22311p = ef5Var5;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f22304i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f22308m;
        Object obj2 = this.f22311p;
        Object obj3 = this.f22310o;
        Object obj4 = this.f22309n;
        ef5 ef5Var = this.f22305j;
        Object obj5 = this.f22307l;
        Object obj6 = this.f22306k;
        switch (b) {
            case 0:
                dp2 dp2Var = (dp2) obj6;
                hy5 hy5Var = (hy5) obj5;
                ef5 ef5Var2 = (ef5) obj;
                dp2Var.m2438d(0.0f);
                Boolean bool = Boolean.FALSE;
                ef5Var.setValue(bool);
                ef5Var2.setValue(bool);
                ((ef5) obj4).setValue(bool);
                ((ef5) obj3).setValue(bool);
                hy5Var.m4728i(hy5Var.m4727h() + 1);
                r00.m9079c(dp2Var, (ef5) obj2, ef5Var2);
                break;
            case 1:
                xi5 xi5Var = (xi5) obj6;
                t07 t07Var = (t07) obj;
                id0 id0Var = (id0) obj4;
                el2 el2Var = (el2) obj3;
                String str = (String) obj2;
                if (z14.m12812k(xi5Var.f40371b.m5113f(), (bi5) obj5) && z14.m12812k(t07Var, id0Var.f14322p.f32186i.getValue()) && !id0Var.f14301A) {
                    wk2 wk2Var = (wk2) ef5Var.getValue();
                    el2Var.getClass();
                    wk2Var.getClass();
                    mg8 mg8Var = el2Var.f7924k;
                    if (((wk2) mg8Var.getValue()).f38866g == null && el2Var.m2997w(wk2Var) && ((Boolean) el2Var.f7926m.f32186i.getValue()).booleanValue() && ((Boolean) el2Var.f7922i.mo240b()).booleanValue()) {
                        el2Var.m3000z();
                        mg8Var.m7181m(null, wk2.m11574a((wk2) mg8Var.getValue(), new Object(), 63));
                        xi5Var.m12194b(new gx4((byte) 12), new oh2(str, ((wk2) ef5Var.getValue()).f38865f, false));
                    }
                }
                break;
            case 2:
                cp4.m2028k((qe8) obj6, (bz0) obj5, (pd4) obj2, (ef5) obj, (ef5) obj4, (ef5) obj3, new in8(ef5Var, (byte) 5));
                break;
            default:
                ((r78) obj6).m9206c(new u49((j39) obj5, ef5Var, null, (byte) 0), new lq8((va1) obj4, (y73) obj3, (String) obj2, (ef5) obj, null, (byte) 2));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ mj2(ef5 ef5Var, qe8 qe8Var, bz0 bz0Var, pd4 pd4Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4) {
        this.f22305j = ef5Var;
        this.f22306k = qe8Var;
        this.f22307l = bz0Var;
        this.f22311p = pd4Var;
        this.f22308m = ef5Var2;
        this.f22309n = ef5Var3;
        this.f22310o = ef5Var4;
    }

    public /* synthetic */ mj2(xi5 xi5Var, bi5 bi5Var, t07 t07Var, id0 id0Var, el2 el2Var, String str, ef5 ef5Var) {
        this.f22306k = xi5Var;
        this.f22307l = bi5Var;
        this.f22308m = t07Var;
        this.f22309n = id0Var;
        this.f22310o = el2Var;
        this.f22311p = str;
        this.f22305j = ef5Var;
    }

    public /* synthetic */ mj2(r78 r78Var, j39 j39Var, ef5 ef5Var, va1 va1Var, y73 y73Var, String str, ef5 ef5Var2) {
        this.f22306k = r78Var;
        this.f22307l = j39Var;
        this.f22305j = ef5Var;
        this.f22309n = va1Var;
        this.f22310o = y73Var;
        this.f22311p = str;
        this.f22308m = ef5Var2;
    }
}
