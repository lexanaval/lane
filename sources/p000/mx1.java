package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mx1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22922m = 1;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f22923n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f22924o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f22925p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f22926q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f22927r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f22928s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f22929t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx1(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6, ef5 ef5Var7, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22923n = ef5Var;
        this.f22924o = ef5Var2;
        this.f22925p = ef5Var3;
        this.f22926q = ef5Var4;
        this.f22927r = ef5Var5;
        this.f22928s = ef5Var6;
        this.f22929t = ef5Var7;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22922m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((mx1) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                break;
            case 1:
                ((mx1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                break;
            default:
                ((mx1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f22922m;
        Object obj2 = this.f22929t;
        Object obj3 = this.f22928s;
        Object obj4 = this.f22926q;
        Object obj5 = this.f22925p;
        Object obj6 = this.f22924o;
        Object obj7 = this.f22927r;
        switch (b) {
            case 0:
                mx1 mx1Var = new mx1((qo1) obj6, (w73) obj5, (nx1) obj4, (String) obj7, (String) obj3, (String) obj2, nn1Var);
                mx1Var.f22923n = obj;
                return mx1Var;
            case 1:
                return new mx1((ef5) this.f22923n, (ef5) obj6, (ef5) obj5, (ef5) obj4, (ef5) obj7, (ef5) obj3, (ef5) obj2, nn1Var);
            default:
                return new mx1((String) obj7, (e42) this.f22923n, (ce4) obj6, (ef5) obj5, (ef5) obj4, (ef5) obj3, (ef5) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f22922m;
        Object obj2 = this.f22929t;
        Object obj3 = this.f22928s;
        Object obj4 = this.f22927r;
        Object obj5 = this.f22925p;
        Object obj6 = this.f22924o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                te5 te5Var = (te5) this.f22923n;
                yy4.m12769w(obj);
                if (b04.m742F((qo1) obj6) && ((Boolean) ((w73) obj5).mo240b()).booleanValue()) {
                    te5Var.getClass();
                    te5Var.m10262f(nx1.m7769a((String) obj4, (String) obj3), (String) obj2);
                }
                break;
            case 1:
                yy4.m12769w(obj);
                ((ef5) this.f22923n).setValue(null);
                fy4.m3749f((ef5) obj6, false);
                fy4.m3751g((ef5) obj5, false);
                fy4.m3753h((ef5) this.f22926q, false);
                ((ef5) obj4).setValue(null);
                fy4.m3757j((ef5) obj3, false);
                ((ef5) obj2).setValue(null);
                break;
            default:
                yy4.m12769w(obj);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx1(qo1 qo1Var, w73 w73Var, nx1 nx1Var, String str, String str2, String str3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22924o = qo1Var;
        this.f22925p = w73Var;
        this.f22926q = nx1Var;
        this.f22927r = str;
        this.f22928s = str2;
        this.f22929t = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx1(String str, e42 e42Var, ce4 ce4Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22927r = str;
        this.f22923n = e42Var;
        this.f22924o = ce4Var;
        this.f22925p = ef5Var;
        this.f22926q = ef5Var2;
        this.f22928s = ef5Var3;
        this.f22929t = ef5Var4;
    }
}
