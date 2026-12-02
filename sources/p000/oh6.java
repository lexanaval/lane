package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oh6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f25392m;

    /* JADX INFO: renamed from: n */
    public boolean f25393n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f25394o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ sh6 f25395p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f25396q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh6(sh6 sh6Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f25392m = b;
        this.f25395p = sh6Var;
        this.f25396q = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f25392m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((oh6) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f25392m;
        String str = this.f25396q;
        sh6 sh6Var = this.f25395p;
        switch (b) {
            case 0:
                oh6 oh6Var = new oh6(sh6Var, str, nn1Var, (byte) 0);
                oh6Var.f25394o = obj;
                return oh6Var;
            case 1:
                oh6 oh6Var2 = new oh6(sh6Var, str, nn1Var, (byte) 1);
                oh6Var2.f25394o = obj;
                return oh6Var2;
            case 2:
                oh6 oh6Var3 = new oh6(sh6Var, str, nn1Var, (byte) 2);
                oh6Var3.f25394o = obj;
                return oh6Var3;
            case 3:
                oh6 oh6Var4 = new oh6(sh6Var, str, nn1Var, (byte) 3);
                oh6Var4.f25394o = obj;
                return oh6Var4;
            default:
                oh6 oh6Var5 = new oh6(sh6Var, str, nn1Var, (byte) 4);
                oh6Var5.f25394o = obj;
                return oh6Var5;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f25392m;
        String str = this.f25396q;
        sh6 sh6Var = this.f25395p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str2 = (String) this.f25394o;
                boolean z = this.f25393n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = sh6Var.f32300a;
                this.f25394o = null;
                this.f25393n = true;
                Object objM10518f = tx9Var.m10518f(str, str2, this);
                return objM10518f == ap1Var ? ap1Var : objM10518f;
            case 1:
                String str3 = (String) this.f25394o;
                boolean z2 = this.f25393n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = sh6Var.f32300a;
                this.f25394o = null;
                this.f25393n = true;
                Object objM10569w0 = tx9Var2.m10569w0(str, str3, this);
                return objM10569w0 == ap1Var ? ap1Var : objM10569w0;
            case 2:
                String str4 = (String) this.f25394o;
                boolean z3 = this.f25393n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var3 = sh6Var.f32300a;
                this.f25394o = null;
                this.f25393n = true;
                Object objM10544o = tx9Var3.m10544o(str, str4, this);
                return objM10544o == ap1Var ? ap1Var : objM10544o;
            case 3:
                String str5 = (String) this.f25394o;
                boolean z4 = this.f25393n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                sh6 sh6Var2 = this.f25395p;
                g84 g84Var = sh6Var2.f32302c;
                C0649rg c0649rg = new C0649rg(sh6Var2, this.f25396q, str5, null, (byte) 12);
                this.f25394o = null;
                this.f25393n = true;
                Object objM3704a = AbstractC0221fw.m3704a(g84Var, c0649rg, this);
                return objM3704a == ap1Var ? ap1Var : objM3704a;
            default:
                String str6 = (String) this.f25394o;
                boolean z5 = this.f25393n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var4 = sh6Var.f32300a;
                this.f25394o = null;
                this.f25393n = true;
                Object objM10557s0 = tx9Var4.m10557s0(str, str6, this);
                return objM10557s0 == ap1Var ? ap1Var : objM10557s0;
        }
    }
}
