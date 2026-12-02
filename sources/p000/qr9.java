package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29272i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f29273j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f29274k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f29275l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f29276m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qr9(tx9 tx9Var, int i, int i2, String str, String str2, byte b) {
        this.f29272i = b;
        this.f29274k = i;
        this.f29275l = i2;
        this.f29273j = str;
        this.f29276m = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f29272i;
        String str = this.f29276m;
        String str2 = this.f29273j;
        byte b2 = this.f29275l;
        int i = this.f29274k;
        dc9 dc9Var = dc9.f5870a;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/user/following");
                if (str2 != null) {
                    k15.m5961r(ho3Var, "laneId", str2);
                }
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                cf3 cf3Var = ho3Var.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                break;
            case 1:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/user/followers");
                if (str2 != null) {
                    k15.m5961r(ho3Var, "laneId", str2);
                }
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                cf3 cf3Var2 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var2.m5282S0("Authorization", str);
                }
                break;
            case 2:
                ho3Var.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/artist/" + kb1.m6164f(3, String.valueOf(str2)) + "/candles");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                cf3 cf3Var3 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var3.m5282S0("Authorization", str);
                }
                break;
            case 3:
                ho3Var.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/imports/" + kb1.m6164f(3, String.valueOf(str2)) + "/result");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            case 4:
                ho3Var.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/comment/" + kb1.m6164f(3, String.valueOf(str2)) + "/replies");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                cf3 cf3Var4 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var4.m5282S0("Authorization", str);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ho3Var.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/notifications");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                if (str2 != null) {
                    k15.m5961r(ho3Var, "filter", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/user/friends");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                if (str2 != null) {
                    k15.m5961r(ho3Var, "q", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qr9(tx9 tx9Var, String str, int i, int i2, String str2, byte b) {
        this.f29272i = b;
        this.f29273j = str;
        this.f29274k = i;
        this.f29275l = i2;
        this.f29276m = str2;
    }
}
