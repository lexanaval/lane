package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p27 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26689m;

    /* JADX INFO: renamed from: n */
    public boolean f26690n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ se7 f26691o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ f11 f26692p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p27(se7 se7Var, f11 f11Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f26689m = b;
        this.f26691o = se7Var;
        this.f26692p = f11Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26689m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((p27) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 1:
                return ((p27) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((p27) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f26689m;
        f11 f11Var = this.f26692p;
        se7 se7Var = this.f26691o;
        switch (b) {
            case 0:
                return new p27(se7Var, f11Var, nn1Var, (byte) 0);
            case 1:
                return new p27(se7Var, f11Var, nn1Var, (byte) 1);
            default:
                return new p27(se7Var, f11Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f26689m;
        f11 f11Var = this.f26692p;
        se7 se7Var = this.f26691o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f26690n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                o27 o27Var = new o27(f11Var, (byte) 0);
                this.f26690n = true;
                se7Var.mo418a(o27Var, this);
                return ap1Var;
            case 1:
                boolean z2 = this.f26690n;
                if (!z2) {
                    yy4.m12769w(obj);
                    ff6 ff6Var = new ff6((byte) 14);
                    sw7 sw7Var = iz1.f15395h;
                    o99.m7877w(2, ff6Var);
                    da2 da2VarM5374x = iz1.m5374x(se7Var, sw7Var, ff6Var);
                    o27 o27Var2 = new o27(f11Var, (byte) 2);
                    this.f26690n = true;
                    if (da2VarM5374x.mo418a(o27Var2, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            default:
                boolean z3 = this.f26690n;
                if (z3) {
                    if (z3) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                o27 o27Var3 = new o27(f11Var, (byte) 3);
                this.f26690n = true;
                se7Var.mo418a(o27Var3, this);
                return ap1Var;
        }
    }
}
