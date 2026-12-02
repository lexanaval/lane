package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39175i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f39176j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f39177k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f39178l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wr9(tx9 tx9Var, int i, String str, String str2, byte b) {
        this.f39175i = b;
        this.f39176j = i;
        this.f39177k = str;
        this.f39178l = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f39175i;
        String str = this.f39178l;
        String str2 = this.f39177k;
        byte b2 = this.f39176j;
        dc9 dc9Var = dc9.f5870a;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/badge-awards");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                if (str2 != null) {
                    k15.m5961r(ho3Var, "cursor", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            case 1:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/badges/collections");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                if (str2 != null) {
                    k15.m5961r(ho3Var, "cursor", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/badges");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                if (str2 != null) {
                    k15.m5961r(ho3Var, "cursor", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
        }
        return dc9Var;
    }
}
