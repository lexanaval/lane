package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34581i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ u54 f34582j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f34583k;

    public /* synthetic */ tr9(u54 u54Var, tx9 tx9Var, String str, byte b) {
        this.f34581i = b;
        this.f34582j = u54Var;
        this.f34583k = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f34581i;
        dc9 dc9Var = dc9.f5870a;
        lo5 lo5Var = lo5.f20136a;
        r99 r99VarM3568c = null;
        String str = this.f34583k;
        u54 u54Var = this.f34582j;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/subscription/cancel-auto-renewal");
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
                cf3Var.m5282S0("Authorization", str);
                cf3Var.m5282S0("Content-Type", "application/json");
                break;
            case 1:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("PATCH");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/winter/wishes/me");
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
            case 2:
                ho3Var.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/subscription/payment-sessions");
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
                cf3Var3.m5282S0("Authorization", str);
                cf3Var3.m5282S0("Content-Type", "application/json");
                break;
            case 3:
                ho3Var.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/imports");
                if (u54Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = u54Var;
                }
                p91 p91VarM3566a4 = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused4) {
                }
                wv8.m11688g(p91VarM3566a4, r99VarM3568c, ho3Var);
                cf3 cf3Var4 = ho3Var.f13110c;
                cf3Var4.m5282S0("Authorization", str);
                cf3Var4.m5282S0("Content-Type", "application/json");
                break;
            case 4:
                ho3Var.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/payments/gift-sessions");
                if (u54Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = u54Var;
                }
                p91 p91VarM3566a5 = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused5) {
                }
                wv8.m11688g(p91VarM3566a5, r99VarM3568c, ho3Var);
                cf3 cf3Var5 = ho3Var.f13110c;
                cf3Var5.m5282S0("Authorization", str);
                cf3Var5.m5282S0("Content-Type", "application/json");
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("PUT");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/appearance");
                if (u54Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = u54Var;
                }
                p91 p91VarM3566a6 = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused6) {
                }
                wv8.m11688g(p91VarM3566a6, r99VarM3568c, ho3Var);
                cf3 cf3Var6 = ho3Var.f13110c;
                cf3Var6.m5282S0("Authorization", str);
                cf3Var6.m5282S0("Content-Type", "application/json");
                break;
        }
        return dc9Var;
    }
}
