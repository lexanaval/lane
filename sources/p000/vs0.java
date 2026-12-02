package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vs0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37497m;

    /* JADX INFO: renamed from: n */
    public boolean f37498n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f37499o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f37500p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zt0 f37501q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs0(byte b, zt0 zt0Var, nn1 nn1Var, String str) {
        super(2, nn1Var);
        this.f37497m = b;
        this.f37500p = str;
        this.f37501q = zt0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37497m;
        dc9 dc9Var = dc9.f5870a;
        t07 t07Var = (t07) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((vs0) mo6u(nn1Var, t07Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f37497m) {
            case 0:
                vs0 vs0Var = new vs0((byte) 0, this.f37501q, nn1Var, this.f37500p);
                vs0Var.f37499o = obj;
                return vs0Var;
            default:
                vs0 vs0Var2 = new vs0((byte) 1, this.f37501q, nn1Var, this.f37500p);
                vs0Var2.f37499o = obj;
                return vs0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f37497m;
        int i = 400;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                t07 t07Var = (t07) this.f37499o;
                boolean z = this.f37498n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                xk7 xk7Var = zt0.f43874x;
                String str = this.f37500p;
                if (!xk7Var.m12222d(str)) {
                    return new nq7(new vo0(i, "INVALID_BADGE_AWARD_ID"));
                }
                zt0 zt0Var = this.f37501q;
                ts0 ts0Var = new ts0(zt0Var, str, t07Var, null, (byte) 0);
                us0 us0Var = new us0((byte) 0, zt0Var, null, str);
                this.f37499o = null;
                this.f37498n = true;
                Object objM13125o = zt0.m13125o(zt0Var, t07Var, ts0Var, us0Var, this);
                return objM13125o == ap1Var ? ap1Var : objM13125o;
            default:
                t07 t07Var2 = (t07) this.f37499o;
                boolean z2 = this.f37498n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str2 = this.f37500p;
                if (nl8.m7654p0(str2)) {
                    return new nq7(new vo0(i, "INVALID_BADGE_DROP_ID"));
                }
                zt0 zt0Var2 = this.f37501q;
                ts0 ts0Var2 = new ts0(zt0Var2, str2, t07Var2, null, (byte) 4);
                us0 us0Var2 = new us0((byte) 3, zt0Var2, null, str2);
                this.f37499o = null;
                this.f37498n = true;
                Object objM13125o2 = zt0.m13125o(zt0Var2, t07Var2, ts0Var2, us0Var2, this);
                return objM13125o2 == ap1Var ? ap1Var : objM13125o2;
        }
    }
}
