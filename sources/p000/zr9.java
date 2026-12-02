package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43834i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f43835j;

    public /* synthetic */ zr9(tx9 tx9Var, String str, byte b) {
        this.f43834i = b;
        this.f43835j = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43834i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f43835j;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/premium/gifts/inbox");
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            case 1:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str, 3, "https://beta.laneapi.com/user/search/history/items/", ho3Var.f13108a);
                break;
            case 2:
                ho3Var.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/tracks/", kb1.m6164f(3, String.valueOf(str)), "/stats", ho3Var.f13108a);
                break;
            case 3:
                ho3Var.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf(str)), "/order", ho3Var.f13108a);
                ho3Var.f13110c.m5282S0("Content-Type", "application/json");
                break;
            case 4:
                ho3Var.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/sessions");
                cf3 cf3Var = ho3Var.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/user/status");
                cf3 cf3Var2 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var2.m5282S0("Authorization", str);
                }
                break;
        }
        return dc9Var;
    }
}
