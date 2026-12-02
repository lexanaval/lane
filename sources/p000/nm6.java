package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nm6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24067m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f24068n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ rm6 f24069o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ sm6 f24070p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ im6 f24071q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ kb6 f24072r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm6(rm6 rm6Var, kb6 kb6Var, sm6 sm6Var, im6 im6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24069o = rm6Var;
        this.f24072r = kb6Var;
        this.f24070p = sm6Var;
        this.f24071q = im6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24067m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((nm6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f24067m) {
            case 0:
                return new nm6(this.f24069o, this.f24072r, this.f24070p, this.f24071q, nn1Var);
            default:
                return new nm6(this.f24069o, this.f24070p, this.f24071q, this.f24072r, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f24067m;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f24068n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                rm6 rm6Var = this.f24069o;
                C0389kg c0389kg = rm6Var.f30750b;
                im6 im6Var = this.f24071q;
                sm6 sm6Var = this.f24070p;
                kb6 kb6Var = this.f24072r;
                mm6 mm6Var = new mm6(rm6Var, sm6Var, im6Var, kb6Var, null);
                this.f24068n = true;
                Object objMo25g = c0389kg.mo25g(kb6Var, mm6Var, this);
                return objMo25g == ap1Var ? ap1Var : objMo25g;
            default:
                boolean z2 = this.f24068n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f24068n = true;
                    Object objM9322c = this.f24069o.m9322c(this.f24070p, this.f24071q, this.f24072r, this);
                    return objM9322c == ap1Var ? ap1Var : objM9322c;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm6(rm6 rm6Var, sm6 sm6Var, im6 im6Var, kb6 kb6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24069o = rm6Var;
        this.f24070p = sm6Var;
        this.f24071q = im6Var;
        this.f24072r = kb6Var;
    }
}
