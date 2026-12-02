package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class is6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15113m;

    /* JADX INFO: renamed from: n */
    public boolean f15114n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ms6 f15115o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is6(ms6 ms6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15113m = b;
        this.f15115o = ms6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15113m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((is6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((is6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15113m;
        ms6 ms6Var = this.f15115o;
        switch (b) {
            case 0:
                return new is6(ms6Var, nn1Var, (byte) 0);
            default:
                return new is6(ms6Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f15113m;
        ms6 ms6Var = this.f15115o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f15114n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9.f5870a;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = ms6Var.f22709b.f14322p;
                hs6 hs6Var = new hs6(ms6Var, (byte) 0);
                this.f15114n = true;
                se7Var.mo418a(new s10(new ak7(), hs6Var, (byte) 3), this);
                return ap1Var;
            default:
                boolean z2 = this.f15114n;
                if (z2) {
                    if (z2) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = ms6Var.f22710c.f9882m;
                hs6 hs6Var2 = new hs6(ms6Var, (byte) 1);
                this.f15114n = true;
                se7Var2.f32186i.mo418a(hs6Var2, this);
                return ap1Var;
        }
    }
}
