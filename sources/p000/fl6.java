package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fl6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9565i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f9566j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f9567k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9568l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f9569m;

    public /* synthetic */ fl6(tx9 tx9Var, String str, int i, int i2, String str2) {
        this.f9565i = (byte) 4;
        this.f9566j = str;
        this.f9568l = i;
        this.f9569m = i2;
        this.f9567k = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        as6 as6Var;
        byte b = this.f9565i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f9567k;
        int i = this.f9569m;
        int i2 = this.f9568l;
        String str2 = this.f9566j;
        switch (b) {
            case 0:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("\n        SELECT trackPayload FROM playlist_track_page_item\n        WHERE userId = ? AND playlistId = ?\n            AND page = ? AND pageSize = ?\n        ORDER BY position\n    ");
                try {
                    qu7VarMo2194W.mo2572x(1, str2);
                    qu7VarMo2194W.mo2572x(2, str);
                    qu7VarMo2194W.mo2569d(3, i2);
                    qu7VarMo2194W.mo2569d(4, i);
                    ArrayList arrayList = new ArrayList();
                    while (qu7VarMo2194W.mo2568U()) {
                        arrayList.add(qu7VarMo2194W.mo2567G(0));
                    }
                    qu7VarMo2194W.close();
                    return arrayList;
                } catch (Throwable th) {
                    qu7VarMo2194W.close();
                    throw th;
                }
            case 1:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("DELETE FROM playlist_track_page_item WHERE userId = ? AND playlistId = ? AND page = ? AND pageSize = ?");
                try {
                    qu7VarMo2194W2.mo2572x(1, str2);
                    qu7VarMo2194W2.mo2572x(2, str);
                    qu7VarMo2194W2.mo2569d(3, i2);
                    qu7VarMo2194W2.mo2569d(4, i);
                    qu7VarMo2194W2.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W2.close();
                }
            case 2:
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                qu7 qu7VarMo2194W3 = ku7Var3.mo2194W("SELECT * FROM playlist_track_page WHERE userId = ? AND playlistId = ? AND page = ? AND pageSize = ?");
                try {
                    qu7VarMo2194W3.mo2572x(1, str2);
                    qu7VarMo2194W3.mo2572x(2, str);
                    qu7VarMo2194W3.mo2569d(3, i2);
                    qu7VarMo2194W3.mo2569d(4, i);
                    int iM8856o = qp4.m8856o(qu7VarMo2194W3, "userId");
                    int iM8856o2 = qp4.m8856o(qu7VarMo2194W3, "playlistId");
                    int iM8856o3 = qp4.m8856o(qu7VarMo2194W3, "page");
                    int iM8856o4 = qp4.m8856o(qu7VarMo2194W3, "pageSize");
                    int iM8856o5 = qp4.m8856o(qu7VarMo2194W3, "responsePage");
                    int iM8856o6 = qp4.m8856o(qu7VarMo2194W3, "responsePageSize");
                    int iM8856o7 = qp4.m8856o(qu7VarMo2194W3, "totalItems");
                    int iM8856o8 = qp4.m8856o(qu7VarMo2194W3, "totalPages");
                    int iM8856o9 = qp4.m8856o(qu7VarMo2194W3, "itemCount");
                    if (qu7VarMo2194W3.mo2568U()) {
                        as6Var = new as6(qu7VarMo2194W3.mo2567G(iM8856o), qu7VarMo2194W3.mo2567G(iM8856o2), (int) qu7VarMo2194W3.getLong(iM8856o3), (int) qu7VarMo2194W3.getLong(iM8856o4), (int) qu7VarMo2194W3.getLong(iM8856o5), (int) qu7VarMo2194W3.getLong(iM8856o6), qu7VarMo2194W3.getLong(iM8856o7), (int) qu7VarMo2194W3.getLong(iM8856o8), (int) qu7VarMo2194W3.getLong(iM8856o9));
                        break;
                    } else {
                        as6Var = null;
                    }
                    return as6Var;
                } finally {
                    qu7VarMo2194W3.close();
                }
            case 3:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/playlist/", kb1.m6164f(3, String.valueOf(str2)), "/tracks/search", ho3Var.f13108a);
                if (str != null) {
                    k15.m5961r(ho3Var, "q", str);
                }
                k15.m5961r(ho3Var, "page", String.valueOf(i2));
                k15.m5961r(ho3Var, "pageSize", String.valueOf(i));
                return dc9Var;
            default:
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var2.f13108a, "https://beta.laneapi.com/playlist/" + kb1.m6164f(3, String.valueOf(str2)) + "/tracks");
                k15.m5961r(ho3Var2, "page", String.valueOf(i2));
                k15.m5961r(ho3Var2, "pageSize", String.valueOf(i));
                if (str != null) {
                    k15.m5961r(ho3Var2, "sort", str);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ fl6(tx9 tx9Var, String str, String str2, int i, int i2) {
        this.f9565i = (byte) 3;
        this.f9566j = str;
        this.f9567k = str2;
        this.f9568l = i;
        this.f9569m = i2;
    }

    public /* synthetic */ fl6(String str, String str2, int i, int i2, byte b) {
        this.f9565i = b;
        this.f9566j = str;
        this.f9567k = str2;
        this.f9568l = i;
        this.f9569m = i2;
    }
}
