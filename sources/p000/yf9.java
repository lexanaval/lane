package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yf9 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41820m;

    /* JADX INFO: renamed from: n */
    public boolean f41821n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f41822o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ig9 f41823p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f41824q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f41825r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yf9(ig9 ig9Var, String str, String str2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41820m = b;
        this.f41823p = ig9Var;
        this.f41824q = str;
        this.f41825r = str2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41820m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((yf9) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f41820m) {
            case 0:
                yf9 yf9Var = new yf9(this.f41823p, this.f41824q, this.f41825r, nn1Var, (byte) 0);
                yf9Var.f41822o = obj;
                return yf9Var;
            case 1:
                yf9 yf9Var2 = new yf9(this.f41823p, this.f41824q, this.f41825r, nn1Var, (byte) 1);
                yf9Var2.f41822o = obj;
                return yf9Var2;
            default:
                yf9 yf9Var3 = new yf9(this.f41823p, this.f41824q, this.f41825r, nn1Var, (byte) 2);
                yf9Var3.f41822o = obj;
                return yf9Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f41820m;
        String str = this.f41825r;
        String str2 = this.f41824q;
        ig9 ig9Var = this.f41823p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str3 = (String) this.f41822o;
                boolean z = this.f41821n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ig9Var.f14551a;
                this.f41822o = null;
                this.f41821n = true;
                Object objM10549p1 = tx9Var.m10549p1(str2, str, str3, this);
                return objM10549p1 == ap1Var ? ap1Var : objM10549p1;
            case 1:
                String str4 = (String) this.f41822o;
                boolean z2 = this.f41821n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = ig9Var.f14551a;
                this.f41822o = null;
                this.f41821n = true;
                Object objM10467L1 = tx9Var2.m10467L1(str2, str, str4, this);
                return objM10467L1 == ap1Var ? ap1Var : objM10467L1;
            default:
                String str5 = (String) this.f41822o;
                boolean z3 = this.f41821n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var3 = ig9Var.f14551a;
                this.f41822o = null;
                this.f41821n = true;
                Object objM10514d1 = tx9Var3.m10514d1(str2, str, str5, this);
                return objM10514d1 == ap1Var ? ap1Var : objM10514d1;
        }
    }
}
