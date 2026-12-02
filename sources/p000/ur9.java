package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ur9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36060i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ u54 f36061j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f36062k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f36063l;

    public /* synthetic */ ur9(u54 u54Var, tx9 tx9Var, String str, String str2, byte b) {
        this.f36060i = b;
        this.f36061j = u54Var;
        this.f36062k = str;
        this.f36063l = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f36060i;
        dc9 dc9Var = dc9.f5870a;
        lo5 lo5Var = lo5.f20136a;
        r99 r99VarM3568c = null;
        String str = this.f36063l;
        String str2 = this.f36062k;
        u54 u54Var = this.f36061j;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/winter/wishes");
                if (u54Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = u54Var;
                }
                p91 p91VarM3566a = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused) {
                }
                wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
                cf3 cf3Var = ho3Var.f13110c;
                cf3Var.m5282S0("Idempotency-Key", str2);
                cf3Var.m5282S0("Authorization", str);
                cf3Var.m5282S0("Content-Type", "application/json");
                break;
            case 1:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/users/me/imports/", kb1.m6164f(3, String.valueOf(str2)), "/apply", ho3Var.f13108a);
                if (u54Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = u54Var;
                }
                p91 p91VarM3566a2 = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused2) {
                }
                wv8.m11688g(p91VarM3566a2, r99VarM3568c, ho3Var);
                cf3 cf3Var2 = ho3Var.f13110c;
                cf3Var2.m5282S0("Authorization", str);
                cf3Var2.m5282S0("Content-Type", "application/json");
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/comment/", kb1.m6164f(3, String.valueOf(str2)), "/report", ho3Var.f13108a);
                if (u54Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = u54Var;
                }
                p91 p91VarM3566a3 = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused3) {
                }
                wv8.m11688g(p91VarM3566a3, r99VarM3568c, ho3Var);
                cf3 cf3Var3 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var3.m5282S0("Authorization", str);
                }
                cf3Var3.m5282S0("Content-Type", "application/json");
                break;
        }
        return dc9Var;
    }
}
