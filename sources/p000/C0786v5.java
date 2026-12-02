package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: v5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0786v5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36591i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f36592j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f36593k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f36594l;

    public /* synthetic */ C0786v5(String str, String str2, List list) {
        this.f36593k = str;
        this.f36594l = str2;
        this.f36592j = list;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        cf3 cf3Var;
        byte b = this.f36591i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f36594l;
        String str2 = this.f36593k;
        List list = this.f36592j;
        switch (b) {
            case 0:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W(str2);
                try {
                    qu7VarMo2194W.mo2572x(1, str);
                    Iterator it = list.iterator();
                    int i = 2;
                    while (it.hasNext()) {
                        qu7VarMo2194W.mo2572x(i, (String) it.next());
                        i++;
                    }
                    qu7VarMo2194W.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W.close();
                }
            default:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf(str2)), "/tracks", ho3Var.f13108a);
                r99 r99VarM3569d = null;
                try {
                    if (list != null) {
                        if (list instanceof gv5) {
                            ho3Var.f13111d = list;
                            ho3Var.m4635a(null);
                        } else {
                            ho3Var.f13111d = list;
                        }
                        cf3Var = ho3Var.f13110c;
                        if (str != null) {
                            cf3Var.m5282S0("Authorization", str);
                        }
                        cf3Var.m5282S0("Content-Type", "application/json");
                        return dc9Var;
                    }
                    ho3Var.f13111d = lo5.f20136a;
                    d74 d74Var = d74.f5629c;
                    r99VarM3569d = fk7.m3569d(List.class, fy5.m3799I(fk7.m3568c(String.class)));
                    break;
                } catch (Throwable unused) {
                }
                p91 p91VarM3566a = fk7.m3566a(List.class);
                wv8.m11688g(p91VarM3566a, r99VarM3569d, ho3Var);
                cf3Var = ho3Var.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                cf3Var.m5282S0("Content-Type", "application/json");
                return dc9Var;
        }
    }

    public /* synthetic */ C0786v5(List list, tx9 tx9Var, String str, String str2) {
        this.f36592j = list;
        this.f36593k = str;
        this.f36594l = str2;
    }
}
