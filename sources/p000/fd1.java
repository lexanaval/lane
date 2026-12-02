package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fd1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f9219m;

    /* JADX INFO: renamed from: n */
    public boolean f9220n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ gd1 f9221o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd1(gd1 gd1Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f9219m = b;
        this.f9221o = gd1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9219m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((fd1) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f9219m;
        gd1 gd1Var = this.f9221o;
        switch (b) {
            case 0:
                return new fd1(gd1Var, nn1Var, (byte) 0);
            case 1:
                return new fd1(gd1Var, nn1Var, (byte) 1);
            default:
                return new fd1(gd1Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f9219m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        gd1 gd1Var = this.f9221o;
        switch (b) {
            case 0:
                boolean z = this.f9220n;
                if (!z) {
                    yy4.m12769w(obj);
                    long jMo7994b = ((zj9) z14.m12822v(gd1Var, oj1.f25537t)).mo7994b();
                    this.f9220n = true;
                    if (C0860x5.m11865s(jMo7994b, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                w73 w73Var = gd1Var.f10892T;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                if (gd1Var.f10893U) {
                    ((t36) ((me3) z14.m12822v(gd1Var, oj1.f25529l))).m10055a(0);
                }
                gd1Var.f10900b0 = true;
                xf8 xf8Var = gd1Var.f10898Z;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                gd1Var.f10898Z = null;
                gd1Var.f10897Y = null;
                return dc9Var;
            case 1:
                boolean z2 = this.f9220n;
                if (!z2) {
                    yy4.m12769w(obj);
                    long jMo7994b2 = ((zj9) z14.m12822v(gd1Var, oj1.f25537t)).mo7994b();
                    this.f9220n = true;
                    if (C0860x5.m11865s(jMo7994b2, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                w73 w73Var2 = gd1Var.f10892T;
                if (w73Var2 != null) {
                    w73Var2.mo240b();
                }
                if (gd1Var.f10893U) {
                    ((t36) ((me3) z14.m12822v(gd1Var, oj1.f25529l))).m10055a(0);
                }
                gd1Var.f10907i0 = true;
                xf8 xf8Var2 = gd1Var.f10905g0;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                gd1Var.f10905g0 = null;
                gd1Var.f10904f0 = null;
                return dc9Var;
            default:
                boolean z3 = this.f9220n;
                if (!z3) {
                    yy4.m12769w(obj);
                    long jMo7994b3 = ((zj9) z14.m12822v(gd1Var, oj1.f25537t)).mo7994b();
                    this.f9220n = true;
                    if (C0860x5.m11865s(jMo7994b3, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                w73 w73Var3 = gd1Var.f10892T;
                if (w73Var3 == null) {
                    return dc9Var;
                }
                w73Var3.mo240b();
                return dc9Var;
        }
    }
}
