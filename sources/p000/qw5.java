package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qw5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f29469m;

    /* JADX INFO: renamed from: n */
    public boolean f29470n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l12 f29471o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qw5(l12 l12Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29469m = b;
        this.f29471o = l12Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29469m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((qw5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f29469m;
        l12 l12Var = this.f29471o;
        switch (b) {
            case 0:
                return new qw5(l12Var, nn1Var, (byte) 0);
            case 1:
                return new qw5(l12Var, nn1Var, (byte) 1);
            default:
                return new qw5(l12Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM2588g;
        Object objM2588g2;
        byte b = this.f29469m;
        l12 l12Var = this.f29471o;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f29470n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f29470n = true;
                    ex5 ex5Var = fx5.f10190a;
                    if (l12Var.m2599k() - 1 < 0 || (objM2588g = dx5.m2588g(l12Var, l12Var.m2599k() - 1, null, this, 6)) != ap1Var) {
                        objM2588g = dc9Var;
                    }
                    if (objM2588g == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 1:
                boolean z2 = this.f29470n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f29470n = true;
                    ex5 ex5Var2 = fx5.f10190a;
                    if (l12Var.m2599k() + 1 >= l12Var.mo2602n() || (objM2588g2 = dx5.m2588g(l12Var, l12Var.m2599k() + 1, null, this, 6)) != ap1Var) {
                        objM2588g2 = dc9Var;
                    }
                    if (objM2588g2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z3 = this.f29470n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f29470n = true;
                    C0006a5 c0006a5 = new C0006a5(2, null, (byte) 26);
                    l12Var.getClass();
                    Object objM2589s = dx5.m2589s(l12Var, nf5.f23753i, c0006a5, this);
                    if (objM2589s != ap1Var) {
                        objM2589s = dc9Var;
                    }
                    if (objM2589s == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
