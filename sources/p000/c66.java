package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c66 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3766m;

    /* JADX INFO: renamed from: n */
    public boolean f3767n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ g66 f3768o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c66(g66 g66Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f3766m = b;
        this.f3768o = g66Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f3766m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((c66) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f3766m;
        g66 g66Var = this.f3768o;
        switch (b) {
            case 0:
                return new c66(g66Var, nn1Var, (byte) 0);
            case 1:
                return new c66(g66Var, nn1Var, (byte) 1);
            default:
                return new c66(g66Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f3766m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        g66 g66Var = this.f3768o;
        switch (b) {
            case 0:
                boolean z = this.f3767n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f3767n = true;
                    if (C0860x5.m11865s(5000L, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                g66Var.m3943b();
                return dc9Var;
            case 1:
                boolean z2 = this.f3767n;
                if (!z2) {
                    yy4.m12769w(obj);
                    long jM7754m = nv4.m7754m(15000 - (((Number) ((w73) g66Var.f10609i.f11007b).mo240b()).longValue() - g66Var.f10622v), 250L, 15000L);
                    this.f3767n = true;
                    if (C0860x5.m11865s(jM7754m, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                g66Var.m3944c();
                if (g66Var.f10623w || !((Boolean) g66Var.f10612l.getValue()).booleanValue() || !g66Var.f10620t) {
                    return dc9Var;
                }
                g66Var.m3947f(a66.f257k, ((Number) g66Var.f10608h.mo240b()).longValue());
                return dc9Var;
            default:
                boolean z3 = this.f3767n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f3767n = true;
                    if (g66Var.m3949h(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (g66Var.f10621u != null) {
                    g66Var.m3943b();
                    return dc9Var;
                }
                xf8 xf8Var = g66Var.f10625y;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                if (g66Var.f10623w || !g66Var.f10620t || !((Boolean) g66Var.f10612l.getValue()).booleanValue() || g66Var.f10615o == null) {
                    return dc9Var;
                }
                g66Var.f10625y = e65.m2776G(g66Var.f10601a, null, null, new c66(g66Var, null, (byte) 1), 3);
                return dc9Var;
        }
    }
}
