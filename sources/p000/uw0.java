package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uw0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36199m;

    /* JADX INFO: renamed from: n */
    public boolean f36200n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f36201o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rt6 f36202p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ o09 f36203q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uw0(rt6 rt6Var, o09 o09Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36199m = b;
        this.f36202p = rt6Var;
        this.f36203q = o09Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36199m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((uw0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f36199m) {
            case 0:
                uw0 uw0Var = new uw0(this.f36202p, this.f36203q, nn1Var, (byte) 0);
                uw0Var.f36201o = obj;
                return uw0Var;
            default:
                uw0 uw0Var2 = new uw0(this.f36202p, this.f36203q, nn1Var, (byte) 1);
                uw0Var2.f36201o = obj;
                return uw0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f36199m;
        dc9 dc9Var = dc9.f5870a;
        o09 o09Var = this.f36203q;
        rt6 rt6Var = this.f36202p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f36200n;
                if (!z) {
                    yy4.m12769w(obj);
                    tw0 tw0Var = new tw0((zo1) this.f36201o, o09Var, null);
                    this.f36200n = true;
                    return z14.m12816o(rt6Var, tw0Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f36200n;
                if (!z2) {
                    yy4.m12769w(obj);
                    ww0 ww0Var = new ww0((zo1) this.f36201o, o09Var, null);
                    this.f36200n = true;
                    return ((fp8) rt6Var).m3602n1(ww0Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
