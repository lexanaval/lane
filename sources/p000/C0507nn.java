package p000;

/* JADX INFO: renamed from: nn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0507nn implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24077i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f24078j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f24079k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f24080l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f24081m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f24082n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f24083o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0507nn(tx9 tx9Var, String str, int i, int i2, he1 he1Var, String str2, ho3 ho3Var) {
        this.f24077i = (byte) 3;
        this.f24080l = str;
        this.f24078j = i;
        this.f24079k = i2;
        this.f24081m = he1Var;
        this.f24082n = str2;
        this.f24083o = ho3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24077i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f24083o;
        Object obj4 = this.f24082n;
        Object obj5 = this.f24081m;
        int i = this.f24078j;
        Object obj6 = this.f24080l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0841wn.m11589a((qu6) obj6, (w73) obj5, (ru6) obj4, (bh1) obj3, (k93) obj, i15.m4828F(i | 1), this.f24079k);
                break;
            case 1:
                ((Integer) obj2).getClass();
                C0823w5.m11364a((y73) obj6, (ob5) obj5, (y73) obj4, (y73) obj3, (k93) obj, i15.m4828F(i | 1), this.f24079k);
                break;
            case 2:
                ((Integer) obj2).getClass();
                du4.m2543c((nk6) obj6, (w73) obj5, (y73) obj4, (jo5) obj3, (k93) obj, i15.m4828F(i | 1), this.f24079k);
                break;
            default:
                he1 he1Var = (he1) obj5;
                String str = (String) obj4;
                ho3 ho3Var = (ho3) obj3;
                ab9 ab9Var = (ab9) obj;
                ab9Var.getClass();
                ((ab9) obj2).getClass();
                db9.m2295b(ab9Var, "https://beta.laneapi.com/track/" + kb1.m6164f(3, String.valueOf((String) obj6)) + "/comments");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) this.f24079k));
                if (he1Var != null) {
                    k15.m5961r(ho3Var, "sortBy", String.valueOf(he1Var));
                }
                if (str != null) {
                    k15.m5961r(ho3Var, "highlightCommentId", str);
                }
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0507nn(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, byte b) {
        this.f24077i = b;
        this.f24080l = obj;
        this.f24081m = obj2;
        this.f24082n = obj3;
        this.f24083o = obj4;
        this.f24078j = i;
        this.f24079k = i2;
    }
}
