package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40809i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f40810j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f40811k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f40812l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f40813m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f40814n;

    public /* synthetic */ xr9(tx9 tx9Var, String str, int i, String str2, String str3, String str4) {
        this.f40810j = str;
        this.f40811k = i;
        this.f40812l = str2;
        this.f40813m = str3;
        this.f40814n = str4;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f40809i;
        String str = this.f40814n;
        String str2 = this.f40813m;
        String str3 = this.f40812l;
        int i = this.f40811k;
        String str4 = this.f40810j;
        dc9 dc9Var = dc9.f5870a;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/badges/drops/", kb1.m6164f(3, String.valueOf(str4)), "/owners", ho3Var.f13108a);
                if (str3 != null) {
                    k15.m5961r(ho3Var, "query", str3);
                }
                if (str2 != null) {
                    k15.m5961r(ho3Var, "cursor", str2);
                }
                k15.m5961r(ho3Var, "limit", String.valueOf(i));
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/badges/collections/" + kb1.m6164f(3, String.valueOf(str4)) + "/drops");
                k15.m5961r(ho3Var, "limit", String.valueOf(i));
                if (str3 != null) {
                    k15.m5961r(ho3Var, "cursor", str3);
                }
                if (str2 != null) {
                    k15.m5961r(ho3Var, "signal", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ xr9(tx9 tx9Var, String str, String str2, String str3, int i, String str4) {
        this.f40810j = str;
        this.f40812l = str2;
        this.f40813m = str3;
        this.f40811k = i;
        this.f40814n = str4;
    }
}
