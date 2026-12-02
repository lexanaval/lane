package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p77 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26923i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f26924j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ o77 f26925k;

    public /* synthetic */ p77(w73 w73Var, o77 o77Var, byte b) {
        this.f26923i = b;
        this.f26924j = w73Var;
        this.f26925k = o77Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        b45 b45Var;
        b45 b45Var2;
        byte b = this.f26923i;
        dc9 dc9Var = dc9.f5870a;
        o77 o77Var = this.f26925k;
        w73 w73Var = this.f26924j;
        switch (b) {
            case 0:
                w73Var.mo240b();
                x77 x77Var = o77Var.f24946b.f2272b;
                mg8 mg8Var = x77Var.f39907j;
                if (!x77Var.f39919v) {
                    if (((y77) mg8Var.getValue()).f41459a == null) {
                        x77Var.m11923k();
                    } else if (x77Var.m11913a()) {
                        y77 y77Var = (y77) mg8Var.getValue();
                        if (y77Var.f41473o == a87.f367n) {
                            x77Var.m11920h();
                        }
                        if (y77Var.f41471m != null && (b45Var2 = y77Var.f41465g) != null) {
                            x77Var.m11925m(b45Var2, false);
                        }
                        if (y77Var.f41472n != null && (b45Var = y77Var.f41466h) != null) {
                            x77Var.m11925m(b45Var, true);
                        }
                    }
                }
                break;
            case 1:
                w73Var.mo240b();
                x77 x77Var2 = o77Var.f24946b.f2272b;
                mg8 mg8Var2 = x77Var2.f39907j;
                if (x77Var2.m11913a() && ((y77) mg8Var2.getValue()).m12492b()) {
                    y77 y77Var2 = (y77) mg8Var2.getValue();
                    long j = x77Var2.f39909l;
                    mg8Var2.m7181m(null, y77.m12491a(y77Var2, null, null, null, null, null, null, null, false, true, false, false, null, null, null, null, false, false, null, 1932799));
                    xf8 xf8VarM2776G = e65.m2776G(x77Var2.f39898a, null, cp1.f4895j, new C0572pe((Object) x77Var2, (Object) new km2(y77Var2.f41460b, y77Var2.f41461c, y77Var2.f41463e, y77Var2.f41464f, y77Var2.f41462d), j, (Object) y77Var2, (nn1) null, (byte) 21), 1);
                    x77Var2.f39917t = xf8VarM2776G;
                    xf8VarM2776G.start();
                }
                break;
            case 2:
                w73Var.mo240b();
                o77Var.f24945a.mo240b();
                break;
            case 3:
                w73Var.mo240b();
                o77Var.f24947c.mo240b();
                break;
            default:
                w73Var.mo240b();
                x77 x77Var3 = o77Var.f24946b.f2272b;
                mg8 mg8Var3 = x77Var3.f39907j;
                if (x77Var3.m11913a()) {
                    C0561p3 c0561p3 = ((y77) mg8Var3.getValue()).f41459a;
                    mg8Var3.m7181m(null, y77.m12491a((y77) mg8Var3.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, c0561p3 != null && c0561p3.f26715j > ((Number) x77Var3.f39905h.mo240b()).longValue(), null, 1572863));
                    o77Var.f24948d.mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
