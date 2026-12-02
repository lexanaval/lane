package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: yw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0924yw implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42444i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f42445j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f42446k;

    public /* synthetic */ C0924yw(String str, C0185ex c0185ex, String str2) {
        this.f42444i = (byte) 0;
        this.f42445j = str;
        this.f42446k = str2;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0445  */
    /* JADX WARN: Code duplicated, block: B:144:0x0447 A[PHI: r2
  0x0447: PHI (r2v4 boolean) = (r2v1 boolean), (r2v1 boolean), (r2v1 boolean), (r2v5 boolean), (r2v5 boolean), (r2v5 boolean) binds: [B:138:0x0433, B:140:0x0439, B:142:0x0443, B:114:0x03cd, B:116:0x03d5, B:121:0x03e5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        boolean z;
        boolean z2;
        kl6 kl6Var;
        byte b = this.f42444i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f42446k;
        String str2 = this.f42445j;
        switch (b) {
            case 0:
                z = false;
                iy6 iy6Var = (iy6) obj;
                if (z14.m12812k(iy6Var.f15372a, str2) && C0185ex.m3199c(iy6Var, str) && z14.m12812k(iy6Var.f15377f, "claimed")) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            case 1:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("DELETE FROM personal_wave_session WHERE ownerKey = ? AND requestId = ?");
                try {
                    qu7VarMo2194W.mo2572x(1, str2);
                    qu7VarMo2194W.mo2572x(2, str);
                    qu7VarMo2194W.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W.close();
                }
            case 2:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("DELETE FROM playback_session WHERE ownerKey = ? AND queueId = ?");
                try {
                    qu7VarMo2194W2.mo2572x(1, str2);
                    qu7VarMo2194W2.mo2572x(2, str);
                    qu7VarMo2194W2.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W2.close();
                }
            case 3:
                z = false;
                fj6 fj6Var = (fj6) obj;
                fj6Var.getClass();
                jk4 jk4Var = fj6Var.f9515a;
                if (fj6Var.f9517c == null && z14.m12812k(jk4Var.f16351a, str2) && (str == null || nl8.m7654p0(str) || ul8.m10755S(jk4Var.f16358h, str, true))) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            case 4:
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                qu7 qu7VarMo2194W3 = ku7Var3.mo2194W("SELECT * FROM playlist_metadata WHERE userId = ? AND playlistId = ?");
                try {
                    qu7VarMo2194W3.mo2572x(1, str2);
                    qu7VarMo2194W3.mo2572x(2, str);
                    int iM8856o = qp4.m8856o(qu7VarMo2194W3, "userId");
                    int iM8856o2 = qp4.m8856o(qu7VarMo2194W3, "playlistId");
                    int iM8856o3 = qp4.m8856o(qu7VarMo2194W3, "payload");
                    if (qu7VarMo2194W3.mo2568U()) {
                        kl6Var = new kl6(qu7VarMo2194W3.mo2567G(iM8856o), qu7VarMo2194W3.mo2567G(iM8856o2), qu7VarMo2194W3.mo2567G(iM8856o3));
                        break;
                    } else {
                        kl6Var = null;
                    }
                    return kl6Var;
                } finally {
                    qu7VarMo2194W3.close();
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ku7 ku7Var4 = (ku7) obj;
                ku7Var4.getClass();
                qu7 qu7VarMo2194W4 = ku7Var4.mo2194W("DELETE FROM playlist_track_page WHERE userId = ? AND playlistId = ?");
                try {
                    qu7VarMo2194W4.mo2572x(1, str2);
                    qu7VarMo2194W4.mo2572x(2, str);
                    qu7VarMo2194W4.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W4.close();
                }
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ku7 ku7Var5 = (ku7) obj;
                ku7Var5.getClass();
                qu7 qu7VarMo2194W5 = ku7Var5.mo2194W("DELETE FROM playlist_metadata WHERE userId = ? AND playlistId = ?");
                try {
                    qu7VarMo2194W5.mo2572x(1, str2);
                    qu7VarMo2194W5.mo2572x(2, str);
                    qu7VarMo2194W5.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W5.close();
                }
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ku7 ku7Var6 = (ku7) obj;
                ku7Var6.getClass();
                qu7 qu7VarMo2194W6 = ku7Var6.mo2194W("\n        SELECT ((CASE WHEN page > 0 THEN page - 1 ELSE 0 END) * pageSize + position) AS absolutePosition,\n            trackPayload AS payload\n        FROM playlist_track_page_item\n        WHERE userId = ? AND playlistId = ?\n        ORDER BY absolutePosition, pageSize DESC, page, position\n    ");
                try {
                    qu7VarMo2194W6.mo2572x(1, str2);
                    qu7VarMo2194W6.mo2572x(2, str);
                    ArrayList arrayList = new ArrayList();
                    while (qu7VarMo2194W6.mo2568U()) {
                        arrayList.add(new a84(qu7VarMo2194W6.getLong(0), qu7VarMo2194W6.mo2567G(1)));
                    }
                    qu7VarMo2194W6.close();
                    return arrayList;
                } catch (Throwable th) {
                    qu7VarMo2194W6.close();
                    throw th;
                }
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/playlist-invites/", ho3Var.f13108a);
                ho3Var.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 9:
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf(str2)), "/invite-links", ho3Var2.f13108a);
                ho3Var2.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 10:
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/artist/", kb1.m6164f(3, String.valueOf(str2)), "/candle", ho3Var3.f13108a);
                cf3 cf3Var = ho3Var3.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 11:
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/track/", kb1.m6164f(3, String.valueOf(str2)), "/lyrics", ho3Var4.f13108a);
                ho3Var4.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 12:
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/users/me/push-capabilities");
                cf3 cf3Var2 = ho3Var5.f13110c;
                cf3Var2.m5282S0("Authorization", str2);
                if (str != null) {
                    cf3Var2.m5282S0("LDI", str);
                }
                return dc9Var;
            case 13:
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/premium/gifts/", kb1.m6164f(3, String.valueOf(str2)), "/claim", ho3Var6.f13108a);
                ho3Var6.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 14:
                ho3 ho3Var7 = (ho3) obj;
                ho3Var7.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var7.f13109b = iz1.m5339G("PUT");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/recommendation-exclusions/artist/", ho3Var7.f13108a);
                cf3 cf3Var3 = ho3Var7.f13110c;
                if (str != null) {
                    cf3Var3.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 15:
                ho3 ho3Var8 = (ho3) obj;
                ho3Var8.getClass();
                rn3 rn3Var8 = rn3.f30808b;
                ho3Var8.f13109b = iz1.m5339G("PUT");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/recommendation-exclusions/track/", ho3Var8.f13108a);
                cf3 cf3Var4 = ho3Var8.f13110c;
                if (str != null) {
                    cf3Var4.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 16:
                ho3 ho3Var9 = (ho3) obj;
                ho3Var9.getClass();
                rn3 rn3Var9 = rn3.f30808b;
                ho3Var9.f13109b = iz1.m5339G("PUT");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/following/artists/", ho3Var9.f13108a);
                cf3 cf3Var5 = ho3Var9.f13110c;
                if (str != null) {
                    cf3Var5.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 17:
                ho3 ho3Var10 = (ho3) obj;
                ho3Var10.getClass();
                rn3 rn3Var10 = rn3.f30808b;
                ho3Var10.f13109b = iz1.m5339G("DELETE");
                wv8.m11692k("https://beta.laneapi.com/artist/", kb1.m6164f(3, String.valueOf(str2)), "/candle", ho3Var10.f13108a);
                cf3 cf3Var6 = ho3Var10.f13110c;
                if (str != null) {
                    cf3Var6.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 18:
                ho3 ho3Var11 = (ho3) obj;
                ho3Var11.getClass();
                rn3 rn3Var11 = rn3.f30808b;
                ho3Var11.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/following/artists/", ho3Var11.f13108a);
                cf3 cf3Var7 = ho3Var11.f13110c;
                if (str != null) {
                    cf3Var7.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 19:
                ho3 ho3Var12 = (ho3) obj;
                ho3Var12.getClass();
                rn3 rn3Var12 = rn3.f30808b;
                ho3Var12.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/comment/", ho3Var12.f13108a);
                cf3 cf3Var8 = ho3Var12.f13110c;
                if (str != null) {
                    cf3Var8.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 20:
                ho3 ho3Var13 = (ho3) obj;
                ho3Var13.getClass();
                rn3 rn3Var13 = rn3.f30808b;
                ho3Var13.f13109b = iz1.m5339G("DELETE");
                wv8.m11692k("https://beta.laneapi.com/comment/", kb1.m6164f(3, String.valueOf(str2)), "/like", ho3Var13.f13108a);
                cf3 cf3Var9 = ho3Var13.f13110c;
                if (str != null) {
                    cf3Var9.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 21:
                ho3 ho3Var14 = (ho3) obj;
                ho3Var14.getClass();
                rn3 rn3Var14 = rn3.f30808b;
                ho3Var14.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/comment/", kb1.m6164f(3, String.valueOf(str2)), "/like", ho3Var14.f13108a);
                cf3 cf3Var10 = ho3Var14.f13110c;
                if (str != null) {
                    cf3Var10.m5282S0("Authorization", str);
                }
                cf3Var10.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 22:
                ho3 ho3Var15 = (ho3) obj;
                ho3Var15.getClass();
                rn3 rn3Var15 = rn3.f30808b;
                ho3Var15.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var15.f13108a, "https://beta.laneapi.com/platforms/search");
                if (str2 != null) {
                    k15.m5961r(ho3Var15, "q", str2);
                }
                if (str != null) {
                    k15.m5961r(ho3Var15, "platform", str);
                }
                return dc9Var;
            case 23:
                ho3 ho3Var16 = (ho3) obj;
                ho3Var16.getClass();
                rn3 rn3Var16 = rn3.f30808b;
                ho3Var16.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var16.f13108a, "https://beta.laneapi.com/platforms/artist/search");
                if (str2 != null) {
                    k15.m5961r(ho3Var16, "artistId", str2);
                }
                if (str != null) {
                    k15.m5961r(ho3Var16, "q", str);
                }
                return dc9Var;
            case 24:
                ho3 ho3Var17 = (ho3) obj;
                ho3Var17.getClass();
                rn3 rn3Var17 = rn3.f30808b;
                ho3Var17.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/badges/collections/", ho3Var17.f13108a);
                ho3Var17.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 25:
                ho3 ho3Var18 = (ho3) obj;
                ho3Var18.getClass();
                rn3 rn3Var18 = rn3.f30808b;
                ho3Var18.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/users/", kb1.m6164f(3, String.valueOf(str2)), "/appearance", ho3Var18.f13108a);
                ho3Var18.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 26:
                ho3 ho3Var19 = (ho3) obj;
                ho3Var19.getClass();
                rn3 rn3Var19 = rn3.f30808b;
                ho3Var19.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/badges/", ho3Var19.f13108a);
                ho3Var19.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 27:
                ho3 ho3Var20 = (ho3) obj;
                ho3Var20.getClass();
                rn3 rn3Var20 = rn3.f30808b;
                ho3Var20.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/users/me/badge-awards/", kb1.m6164f(3, String.valueOf(str2)), "/ack", ho3Var20.f13108a);
                ho3Var20.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 28:
                ho3 ho3Var21 = (ho3) obj;
                ho3Var21.getClass();
                rn3 rn3Var21 = rn3.f30808b;
                ho3Var21.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/badges/drops/", ho3Var21.f13108a);
                ho3Var21.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            default:
                ho3 ho3Var22 = (ho3) obj;
                ho3Var22.getClass();
                rn3 rn3Var22 = rn3.f30808b;
                ho3Var22.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str2, 3, "https://beta.laneapi.com/users/me/imports/", ho3Var22.f13108a);
                ho3Var22.f13110c.m5282S0("Authorization", str);
                return dc9Var;
        }
    }

    public /* synthetic */ C0924yw(tx9 tx9Var, String str, String str2, byte b) {
        this.f42444i = b;
        this.f42445j = str;
        this.f42446k = str2;
    }

    public /* synthetic */ C0924yw(String str, String str2, byte b) {
        this.f42444i = b;
        this.f42445j = str;
        this.f42446k = str2;
    }
}
