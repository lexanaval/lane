package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lq0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20219m;

    /* JADX INFO: renamed from: n */
    public boolean f20220n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qn4 f20221o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ gy5 f20222p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq0(qn4 qn4Var, gy5 gy5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20219m = b;
        this.f20221o = qn4Var;
        this.f20222p = gy5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20219m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((lq0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f20219m) {
            case 0:
                return new lq0(this.f20221o, this.f20222p, nn1Var, (byte) 0);
            default:
                return new lq0(this.f20221o, this.f20222p, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f20219m;
        gy5 gy5Var = this.f20222p;
        en4 en4Var = en4.f8027m;
        qn4 qn4Var = this.f20221o;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f20220n;
                if (!z) {
                    yy4.m12769w(obj);
                    if (qn4Var != null) {
                        kq0 kq0Var = new kq0(gy5Var, null, (byte) 0);
                        this.f20220n = true;
                        if (jt4.m5870r(qn4Var, en4Var, kq0Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z2 = this.f20220n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (qn4Var != null) {
                        kq0 kq0Var2 = new kq0(gy5Var, null, (byte) 1);
                        this.f20220n = true;
                        if (jt4.m5870r(qn4Var, en4Var, kq0Var2, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
