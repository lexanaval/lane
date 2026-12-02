package p000;

/* JADX INFO: renamed from: u5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0749u5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35105i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f35106j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f35107k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f35108l;

    public /* synthetic */ C0749u5(tx9 tx9Var, String str, String str2, String str3, byte b) {
        this.f35105i = b;
        this.f35106j = str;
        this.f35107k = str2;
        this.f35108l = str3;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        byte b = this.f35105i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f35108l;
        String str2 = this.f35107k;
        String str3 = this.f35106j;
        switch (b) {
            case 0:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("UPDATE activity_event SET payload = ? WHERE ownerKey = ? AND eventId = ?");
                try {
                    qu7VarMo2194W.mo2572x(1, str3);
                    qu7VarMo2194W.mo2572x(2, str2);
                    qu7VarMo2194W.mo2572x(3, str);
                    qu7VarMo2194W.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W.close();
                }
            case 1:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("DELETE FROM playlist_download_manifest WHERE owner = ? AND collectionType = 'playlist' AND platform = ? AND playlistId = ?");
                try {
                    qu7VarMo2194W2.mo2572x(1, str3);
                    qu7VarMo2194W2.mo2572x(2, str2);
                    qu7VarMo2194W2.mo2572x(3, str);
                    qu7VarMo2194W2.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W2.close();
                }
            case 2:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str3, 3, "https://beta.laneapi.com/playlist/", ho3Var.f13108a);
                if (str2 != null) {
                    k15.m5961r(ho3Var, "platform", str2);
                }
                if (str != null) {
                    k15.m5961r(ho3Var, "sort", str);
                }
                return dc9Var;
            case 3:
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var2.f13108a, "https://beta.laneapi.com/platforms/recommendations");
                if (str3 != null) {
                    k15.m5961r(ho3Var2, "platform", str3);
                }
                if (str2 != null) {
                    k15.m5961r(ho3Var2, "trackId", str2);
                }
                cf3 cf3Var = ho3Var2.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 4:
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var3.f13108a, tc5.m10170m("https://beta.laneapi.com/tracks/", kb1.m6164f(3, String.valueOf(str3)), "/effects/", kb1.m6164f(3, String.valueOf(str2)), "/streams"));
                cf3 cf3Var2 = ho3Var3.f13110c;
                if (str != null) {
                    cf3Var2.m5282S0("Authorization", str);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var4.f13108a, "https://beta.laneapi.com/users/me/recommendation-exclusions/" + kb1.m6164f(3, String.valueOf(str3)) + "/" + kb1.m6164f(3, String.valueOf(str2)));
                cf3 cf3Var3 = ho3Var4.f13110c;
                if (str != null) {
                    cf3Var3.m5282S0("Authorization", str);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/resources/preload");
                cf3 cf3Var4 = ho3Var5.f13110c;
                if (str3 != null) {
                    cf3Var4.m5282S0("Authorization", str3);
                }
                if (str2 != null) {
                    cf3Var4.m5282S0("If-None-Match", str2);
                }
                if (str != null) {
                    cf3Var4.m5282S0("X-Theme", str);
                }
                cf3Var4.m5282S0("Cache-Control", "no-cache");
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var6.f13108a, "https://beta.laneapi.com/winter/wishes");
                if (str3 != null) {
                    k15.m5961r(ho3Var6, "sort", str3);
                }
                if (str2 != null) {
                    k15.m5961r(ho3Var6, "cursor", str2);
                }
                ho3Var6.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ho3 ho3Var7 = (ho3) obj;
                ho3Var7.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var7.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str3, 3, "https://beta.laneapi.com/users/me/push-devices/", ho3Var7.f13108a);
                cf3 cf3Var5 = ho3Var7.f13110c;
                cf3Var5.m5282S0("Authorization", str2);
                if (str != null) {
                    cf3Var5.m5282S0("LDI", str);
                }
                return dc9Var;
            case 9:
                ho3 ho3Var8 = (ho3) obj;
                ho3Var8.getClass();
                rn3 rn3Var8 = rn3.f30808b;
                ho3Var8.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var8.f13108a, "https://beta.laneapi.com/users/me/library/pins/" + kb1.m6164f(3, String.valueOf(str3)) + "/" + kb1.m6164f(3, String.valueOf(str2)));
                cf3 cf3Var6 = ho3Var8.f13110c;
                if (str != null) {
                    cf3Var6.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 10:
                ho3 ho3Var9 = (ho3) obj;
                ho3Var9.getClass();
                rn3 rn3Var9 = rn3.f30808b;
                ho3Var9.f13109b = iz1.m5339G("PUT");
                db9.m2295b(ho3Var9.f13108a, "https://beta.laneapi.com/users/me/library/pins/" + kb1.m6164f(3, String.valueOf(str3)) + "/" + kb1.m6164f(3, String.valueOf(str2)));
                cf3 cf3Var7 = ho3Var9.f13110c;
                if (str != null) {
                    cf3Var7.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 11:
                ho3 ho3Var10 = (ho3) obj;
                ho3Var10.getClass();
                rn3 rn3Var10 = rn3.f30808b;
                ho3Var10.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var10.f13108a, "https://beta.laneapi.com/users/" + kb1.m6164f(3, String.valueOf(str3)) + "/badges/" + kb1.m6164f(3, String.valueOf(str2)));
                ho3Var10.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 12:
                ho3 ho3Var11 = (ho3) obj;
                ho3Var11.getClass();
                rn3 rn3Var11 = rn3.f30808b;
                ho3Var11.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var11.f13108a, "https://beta.laneapi.com/playlists/" + kb1.m6164f(3, String.valueOf(str3)) + "/tracks/" + kb1.m6164f(3, String.valueOf(str2)));
                cf3 cf3Var8 = ho3Var11.f13110c;
                if (str != null) {
                    cf3Var8.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 13:
                ho3 ho3Var12 = (ho3) obj;
                ho3Var12.getClass();
                rn3 rn3Var12 = rn3.f30808b;
                ho3Var12.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var12.f13108a, "https://beta.laneapi.com/users/me/recommendation-feedback/" + kb1.m6164f(3, String.valueOf(str3)) + "/" + kb1.m6164f(3, String.valueOf(str2)));
                cf3 cf3Var9 = ho3Var12.f13110c;
                if (str != null) {
                    cf3Var9.m5282S0("Authorization", str);
                }
                return dc9Var;
            default:
                ho3 ho3Var13 = (ho3) obj;
                ho3Var13.getClass();
                rn3 rn3Var13 = rn3.f30808b;
                ho3Var13.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var13.f13108a, "https://beta.laneapi.com/playlists/" + kb1.m6164f(3, String.valueOf(str3)) + "/collaborators/" + kb1.m6164f(3, String.valueOf(str2)));
                ho3Var13.f13110c.m5282S0("Authorization", str);
                return dc9Var;
        }
    }

    public /* synthetic */ C0749u5(String str, String str2, String str3, byte b) {
        this.f35105i = b;
        this.f35106j = str;
        this.f35107k = str2;
        this.f35108l = str3;
    }
}
