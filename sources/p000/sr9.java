package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32772i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f32773j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f32774k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f32775l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f32776m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sr9(tx9 tx9Var, int i, String str, String str2, String str3) {
        this.f32774k = i;
        this.f32773j = str;
        this.f32775l = str2;
        this.f32776m = str3;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32772i;
        String str = this.f32776m;
        String str2 = this.f32775l;
        byte b2 = this.f32774k;
        String str3 = this.f32773j;
        dc9 dc9Var = dc9.f5870a;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/feed/home");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                if (str3 != null) {
                    k15.m5961r(ho3Var, "cursor", str3);
                }
                cf3 cf3Var = ho3Var.f13110c;
                if (str2 != null) {
                    cf3Var.m5282S0("Authorization", str2);
                }
                if (str != null) {
                    cf3Var.m5282S0("TZ", str);
                }
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/" + kb1.m6164f(3, String.valueOf(str3)) + "/badges");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                if (str2 != null) {
                    k15.m5961r(ho3Var, "cursor", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sr9(tx9 tx9Var, String str, int i, String str2, String str3) {
        this.f32773j = str;
        this.f32774k = i;
        this.f32775l = str2;
        this.f32776m = str3;
    }
}
