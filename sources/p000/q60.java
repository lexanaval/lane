package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q60 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28419m;

    /* JADX INFO: renamed from: n */
    public boolean f28420n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y60 f28421o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q60(y60 y60Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28419m = b;
        this.f28421o = y60Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28419m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((q60) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((q60) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f28419m;
        y60 y60Var = this.f28421o;
        switch (b) {
            case 0:
                return new q60(y60Var, nn1Var, (byte) 0);
            default:
                return new q60(y60Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f28419m;
        y60 y60Var = this.f28421o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f28420n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9.f5870a;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = y60Var.f41395c.f14322p;
                p60 p60Var = new p60(y60Var, (byte) 0);
                this.f28420n = true;
                se7Var.mo418a(new s10(new ak7(), p60Var, (byte) 3), this);
                return ap1Var;
            default:
                boolean z2 = this.f28420n;
                if (z2) {
                    if (z2) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qe7 qe7Var = y60Var.f41394b.f3719h;
                p60 p60Var2 = new p60(y60Var, (byte) 1);
                this.f28420n = true;
                qe7Var.f28695i.mo418a(p60Var2, this);
                return ap1Var;
        }
    }
}
