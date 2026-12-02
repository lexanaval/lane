package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pn5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27547m;

    /* JADX INFO: renamed from: n */
    public boolean f27548n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f27549o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rn5 f27550p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn5(rn5 rn5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27547m = b;
        this.f27550p = rn5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27547m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((pn5) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27547m;
        rn5 rn5Var = this.f27550p;
        switch (b) {
            case 0:
                pn5 pn5Var = new pn5(rn5Var, nn1Var, (byte) 0);
                pn5Var.f27549o = obj;
                return pn5Var;
            default:
                pn5 pn5Var2 = new pn5(rn5Var, nn1Var, (byte) 1);
                pn5Var2.f27549o = obj;
                return pn5Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f27547m;
        rn5 rn5Var = this.f27550p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f27549o;
                boolean z = this.f27548n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = rn5Var.f30821a;
                this.f27549o = null;
                this.f27548n = true;
                Object objM10505a1 = tx9Var.m10505a1(str, this);
                return objM10505a1 == ap1Var ? ap1Var : objM10505a1;
            default:
                String str2 = (String) this.f27549o;
                boolean z2 = this.f27548n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = rn5Var.f30821a;
                this.f27549o = null;
                this.f27548n = true;
                Object objM10480Q0 = tx9Var2.m10480Q0(str2, this);
                return objM10480Q0 == ap1Var ? ap1Var : objM10480Q0;
        }
    }
}
