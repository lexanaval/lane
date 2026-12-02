package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a81 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f343m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f344n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f345o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ d81 f346p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ fx2 f347q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(d81 d81Var, fx2 fx2Var, Object obj, nn1 nn1Var) {
        super(2, nn1Var);
        this.f346p = d81Var;
        this.f347q = fx2Var;
        this.f345o = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f343m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((a81) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f343m;
        fx2 fx2Var = this.f347q;
        d81 d81Var = this.f346p;
        switch (b) {
            case 0:
                return new a81(d81Var, fx2Var, this.f345o, nn1Var);
            default:
                a81 a81Var = new a81(d81Var, fx2Var, nn1Var);
                a81Var.f345o = obj;
                return a81Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f343m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f344n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                n83 n83Var = this.f346p.f5648m;
                Object obj2 = this.f345o;
                this.f344n = true;
                return n83Var.mo25g(this.f347q, obj2, this) == ap1Var ? ap1Var : dc9Var;
            default:
                zo1 zo1Var = (zo1) this.f345o;
                boolean z2 = this.f344n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ck7 ck7VarM7217e = ml1.m7217e(obj);
                d81 d81Var = this.f346p;
                ex2 ex2Var = d81Var.f41444l;
                c81 c81Var = new c81(ck7VarM7217e, zo1Var, d81Var, this.f347q, (byte) 0);
                this.f345o = null;
                this.f344n = true;
                return ex2Var.mo418a(c81Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(d81 d81Var, fx2 fx2Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f346p = d81Var;
        this.f347q = fx2Var;
    }
}
