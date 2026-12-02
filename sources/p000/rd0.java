package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rd0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f30305m;

    /* JADX INFO: renamed from: n */
    public boolean f30306n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f30307o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ td0 f30308p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd0(td0 td0Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f30305m = b;
        this.f30308p = td0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30305m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((rd0) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f30305m) {
            case 0:
                rd0 rd0Var = new rd0(this.f30308p, nn1Var, (byte) 0);
                rd0Var.f30307o = obj;
                return rd0Var;
            default:
                rd0 rd0Var2 = new rd0(this.f30308p, nn1Var, (byte) 1);
                rd0Var2.f30307o = obj;
                return rd0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f30305m;
        td0 td0Var = this.f30308p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f30307o;
                boolean z = this.f30306n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = td0Var.f33732a;
                this.f30307o = null;
                this.f30306n = true;
                Object objM10473O = tx9Var.m10473O(str, this);
                return objM10473O == ap1Var ? ap1Var : objM10473O;
            default:
                String str2 = (String) this.f30307o;
                boolean z2 = this.f30306n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = td0Var.f33732a;
                this.f30307o = null;
                this.f30306n = true;
                Object objM10567v1 = tx9Var2.m10567v1(str2, this);
                return objM10567v1 == ap1Var ? ap1Var : objM10567v1;
        }
    }
}
