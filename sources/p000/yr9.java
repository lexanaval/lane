package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42282i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f42283j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f42284k;

    public /* synthetic */ yr9(tx9 tx9Var, String str, String str2, byte b) {
        this.f42282i = b;
        this.f42283j = str;
        this.f42284k = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42282i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f42284k;
        String str2 = this.f42283j;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/playlists/", ho3Var.f13108a);
                cf3 cf3Var = ho3Var.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                break;
            case 1:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("PUT");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/following/albums/", ho3Var.f13108a);
                cf3 cf3Var2 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var2.m5282S0("Authorization", str);
                }
                break;
            case 2:
                ho3Var.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/notifications/", kb1.m6164f(3, String.valueOf(str2)), "/read", ho3Var.f13108a);
                cf3 cf3Var3 = ho3Var.f13110c;
                cf3Var3.m5282S0("Authorization", str);
                cf3Var3.m5282S0("Content-Type", "application/json");
                break;
            case 3:
                ho3Var.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/sessions/", ho3Var.f13108a);
                cf3 cf3Var4 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var4.m5282S0("Authorization", str);
                }
                break;
            case 4:
                ho3Var.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/following/albums/", ho3Var.f13108a);
                cf3 cf3Var5 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var5.m5282S0("Authorization", str);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ho3Var.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("PUT");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/following/users/", ho3Var.f13108a);
                cf3 cf3Var6 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var6.m5282S0("Authorization", str);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ho3Var.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/playlist-invite-links/", kb1.m6164f(3, String.valueOf(str2)), "/open", ho3Var.f13108a);
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ho3Var.getClass();
                rn3 rn3Var8 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/following/users/", ho3Var.f13108a);
                cf3 cf3Var7 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var7.m5282S0("Authorization", str);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ho3Var.getClass();
                rn3 rn3Var9 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf(str2)), "/invites", ho3Var.f13108a);
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            case 9:
                ho3Var.getClass();
                rn3 rn3Var10 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/", ho3Var.f13108a);
                cf3 cf3Var8 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var8.m5282S0("If-None-Match", str);
                }
                break;
            case 10:
                ho3Var.getClass();
                rn3 rn3Var11 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf(str2)), "/collaborators", ho3Var.f13108a);
                ho3Var.f13110c.m5282S0("Authorization", str);
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var12 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/playlists/", ho3Var.f13108a);
                cf3 cf3Var9 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var9.m5282S0("Authorization", str);
                }
                break;
        }
        return dc9Var;
    }
}
