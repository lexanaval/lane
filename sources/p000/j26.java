package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j26 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15608i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f15609j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f15610k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f15611l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f15612m;

    public /* synthetic */ j26(tx9 tx9Var, String str, String str2, String str3, String str4, byte b) {
        this.f15608i = b;
        this.f15609j = str;
        this.f15610k = str2;
        this.f15611l = str3;
        this.f15612m = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        byte b = this.f15608i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f15612m;
        String str2 = this.f15611l;
        String str3 = this.f15610k;
        String str4 = this.f15609j;
        switch (b) {
            case 0:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("SELECT * FROM personal_wave_session WHERE ownerKey = ? AND sourceId = ? AND timezone = ? AND mode = ?");
                try {
                    qu7VarMo2194W.mo2572x(1, str4);
                    qu7VarMo2194W.mo2572x(2, str3);
                    qu7VarMo2194W.mo2572x(3, str2);
                    qu7VarMo2194W.mo2572x(4, str);
                    int iM8856o = qp4.m8856o(qu7VarMo2194W, "ownerKey");
                    int iM8856o2 = qp4.m8856o(qu7VarMo2194W, "sourceId");
                    int iM8856o3 = qp4.m8856o(qu7VarMo2194W, "timezone");
                    int iM8856o4 = qp4.m8856o(qu7VarMo2194W, "mode");
                    int iM8856o5 = qp4.m8856o(qu7VarMo2194W, "requestId");
                    int iM8856o6 = qp4.m8856o(qu7VarMo2194W, "expiresAt");
                    int iM8856o7 = qp4.m8856o(qu7VarMo2194W, "createdAt");
                    int iM8856o8 = qp4.m8856o(qu7VarMo2194W, "payload");
                    int iM8856o9 = qp4.m8856o(qu7VarMo2194W, "currentIndex");
                    int iM8856o10 = qp4.m8856o(qu7VarMo2194W, "positionMs");
                    int iM8856o11 = qp4.m8856o(qu7VarMo2194W, "durationMs");
                    int iM8856o12 = qp4.m8856o(qu7VarMo2194W, "ended");
                    Object s26Var = null;
                    if (qu7VarMo2194W.mo2568U()) {
                        s26Var = new s26(qu7VarMo2194W.mo2567G(iM8856o), qu7VarMo2194W.mo2567G(iM8856o2), qu7VarMo2194W.mo2567G(iM8856o3), qu7VarMo2194W.mo2567G(iM8856o4), qu7VarMo2194W.mo2567G(iM8856o5), qu7VarMo2194W.isNull(iM8856o6) ? null : Long.valueOf(qu7VarMo2194W.getLong(iM8856o6)), qu7VarMo2194W.getLong(iM8856o7), qu7VarMo2194W.mo2567G(iM8856o8), (int) qu7VarMo2194W.getLong(iM8856o9), qu7VarMo2194W.getLong(iM8856o10), qu7VarMo2194W.getLong(iM8856o11), ((int) qu7VarMo2194W.getLong(iM8856o12)) != 0);
                    }
                    return s26Var;
                } finally {
                    qu7VarMo2194W.close();
                }
            case 1:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("SELECT * FROM playlist_download_track WHERE owner = ? AND collectionType = ? AND collectionPlatform = ? AND playlistId = ? ORDER BY position");
                try {
                    qu7VarMo2194W2.mo2572x(1, str4);
                    qu7VarMo2194W2.mo2572x(2, str3);
                    qu7VarMo2194W2.mo2572x(3, str2);
                    qu7VarMo2194W2.mo2572x(4, str);
                    int iM8856o13 = qp4.m8856o(qu7VarMo2194W2, "owner");
                    int iM8856o14 = qp4.m8856o(qu7VarMo2194W2, "collectionPlatform");
                    int iM8856o15 = qp4.m8856o(qu7VarMo2194W2, "playlistId");
                    int iM8856o16 = qp4.m8856o(qu7VarMo2194W2, "platform");
                    int iM8856o17 = qp4.m8856o(qu7VarMo2194W2, "songId");
                    int iM8856o18 = qp4.m8856o(qu7VarMo2194W2, "position");
                    int iM8856o19 = qp4.m8856o(qu7VarMo2194W2, "payload");
                    int iM8856o20 = qp4.m8856o(qu7VarMo2194W2, "collectionType");
                    ArrayList arrayList = new ArrayList();
                    while (qu7VarMo2194W2.mo2568U()) {
                        arrayList.add(new sj6((int) qu7VarMo2194W2.getLong(iM8856o18), qu7VarMo2194W2.mo2567G(iM8856o13), qu7VarMo2194W2.mo2567G(iM8856o14), qu7VarMo2194W2.mo2567G(iM8856o15), qu7VarMo2194W2.mo2567G(iM8856o16), qu7VarMo2194W2.mo2567G(iM8856o17), qu7VarMo2194W2.mo2567G(iM8856o19), qu7VarMo2194W2.mo2567G(iM8856o20)));
                    }
                    qu7VarMo2194W2.close();
                    return arrayList;
                } catch (Throwable th) {
                    qu7VarMo2194W2.close();
                    throw th;
                }
            case 2:
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                qu7 qu7VarMo2194W3 = ku7Var3.mo2194W("DELETE FROM playlist_download_track WHERE owner = ? AND collectionType = ? AND collectionPlatform = ? AND playlistId = ?");
                try {
                    qu7VarMo2194W3.mo2572x(1, str4);
                    qu7VarMo2194W3.mo2572x(2, str3);
                    qu7VarMo2194W3.mo2572x(3, str2);
                    qu7VarMo2194W3.mo2572x(4, str);
                    qu7VarMo2194W3.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W3.close();
                }
            case 3:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str4, 3, "https://beta.laneapi.com/users/me/recommendation-waves/", ho3Var.f13108a);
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
                return dc9Var;
            default:
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/playlist/", kb1.m6164f(3, String.valueOf(str4)), "/cached-streams", ho3Var2.f13108a);
                if (str3 != null) {
                    k15.m5961r(ho3Var2, "quality", str3);
                }
                cf3 cf3Var2 = ho3Var2.f13110c;
                if (str2 != null) {
                    cf3Var2.m5282S0("Authorization", str2);
                }
                if (str != null) {
                    cf3Var2.m5282S0("X-Playback-Checkpoints", str);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ j26(String str, String str2, String str3, String str4, byte b) {
        this.f15608i = b;
        this.f15609j = str;
        this.f15610k = str2;
        this.f15611l = str3;
        this.f15612m = str4;
    }
}
