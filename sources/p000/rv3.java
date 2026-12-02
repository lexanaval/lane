package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rv3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f31188m;

    /* JADX INFO: renamed from: n */
    public boolean f31189n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ aw3 f31190o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rv3(aw3 aw3Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f31188m = b;
        this.f31190o = aw3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31188m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((rv3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((rv3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f31188m;
        aw3 aw3Var = this.f31190o;
        switch (b) {
            case 0:
                return new rv3(aw3Var, nn1Var, (byte) 0);
            default:
                return new rv3(aw3Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f31188m;
        aw3 aw3Var = this.f31190o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f31189n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = aw3Var.f1750f;
                C0650rh c0650rh = new C0650rh(2, null, (byte) 13);
                this.f31189n = true;
                Object objM6768u = ld0.m6768u(se7Var, c0650rh, this);
                return objM6768u == ap1Var ? ap1Var : objM6768u;
            default:
                boolean z2 = this.f31189n;
                if (z2) {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = aw3Var.f1748d;
                eo1 eo1Var = new eo1(aw3Var, (nn1) null, (byte) 28);
                this.f31189n = true;
                if (jo7.m5810q(se7Var2, eo1Var, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3619r("SharedFlow never completes, this call should never return.");
                return null;
        }
    }
}
