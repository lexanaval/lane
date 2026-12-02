package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s87 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31795i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f31796j;

    public /* synthetic */ s87(tx9 tx9Var, String str, byte b) {
        this.f31795i = b;
        this.f31796j = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        u54 u54Var;
        byte b = this.f31795i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f31796j;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7100r(o38Var, str);
                return dc9Var;
            case 1:
                ci7 ci7Var = (ci7) obj;
                ci7Var.getClass();
                return ci7.m1746b(ci7Var, false, null, null, this.f31796j, null, 23);
            case 2:
                ci7 ci7Var2 = (ci7) obj;
                ci7Var2.getClass();
                return ci7.m1746b(ci7Var2, false, null, this.f31796j, null, null, 27);
            case 3:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, str);
                return dc9Var;
            case 4:
                m38.m7089g((o38) obj, str);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str2 = (String) obj;
                str2.getClass();
                l54 l54Var = a76.f312a;
                str.getClass();
                String string = nl8.m7639L0(str2).toString();
                if (string.length() <= 0 || nl8.m7630C0(string, '{')) {
                    try {
                        b54 b54VarM2765e = a76.f312a.m2765e(string);
                        u54Var = b54VarM2765e instanceof u54 ? (u54) b54VarM2765e : null;
                        break;
                    } catch (m48 unused) {
                    }
                    if (u54Var == null) {
                        return new t66(null);
                    }
                    try {
                        l54 l54Var2 = a76.f312a;
                        l54Var2.getClass();
                        n66 n66Var = (n66) l54Var2.m2761a(n66.Companion.serializer(), u54Var);
                        boolean z = n66Var.f23365b;
                        String str3 = n66Var.f23364a;
                        if (z && !nl8.m7654p0(str3) && !str3.equals(str)) {
                            return new s66(str3);
                        }
                    } catch (m48 unused2) {
                    }
                }
                return r66.f30052a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, str);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var4 = (o38) obj;
                m38.m7094l(o38Var4, str);
                n38 n38Var = l38.f19091u;
                z64 z64Var = m38.f20786a[11];
                Float fValueOf = Float.valueOf(0.0f);
                n38Var.getClass();
                o38Var4.mo1515a(n38Var, fValueOf);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str4 = (String) obj;
                str4.getClass();
                if (nl8.m7654p0(str4)) {
                    return str4.length() >= str.length() ? str4 : str;
                }
                return str.concat(str4);
            case 9:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7094l(o38Var5, str);
                return dc9Var;
            case 10:
                t39 t39Var = (t39) obj;
                t39Var.getClass();
                return Boolean.valueOf(t39Var.f33310a.equals(str));
            case 11:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, str);
                return dc9Var;
            case 12:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7089g(o38Var7, str);
                return dc9Var;
            case 13:
                Map.Entry entry = (Map.Entry) obj;
                return Boolean.valueOf(z14.m12812k(entry.getKey(), str) || ((hf9) entry.getValue()).f12731a.f6079k);
            case 14:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, str);
                return dc9Var;
            case 15:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/notifications/read-all");
                cf3 cf3Var = ho3Var.f13110c;
                cf3Var.m5282S0("Authorization", str);
                cf3Var.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 16:
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var2.f13108a, "https://beta.laneapi.com/users/me/recommendation-settings");
                cf3 cf3Var2 = ho3Var2.f13110c;
                if (str != null) {
                    cf3Var2.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 17:
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var3.f13108a, "https://beta.laneapi.com/users/search");
                if (str != null) {
                    k15.m5961r(ho3Var3, "q", str);
                }
                return dc9Var;
            case 18:
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("DELETE");
                wv8.m11691j(str, 3, "https://beta.laneapi.com/user/presence/sessions/", ho3Var4.f13108a);
                return dc9Var;
            case 19:
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/user/check-user-name");
                if (str != null) {
                    k15.m5961r(ho3Var5, "username", str);
                }
                return dc9Var;
            case 20:
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str, 3, "https://beta.laneapi.com/auth/", ho3Var6.f13108a);
                return dc9Var;
            case 21:
                ho3 ho3Var7 = (ho3) obj;
                ho3Var7.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var7.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var7.f13108a, "https://beta.laneapi.com/users/me/recommendation-exclusions");
                cf3 cf3Var3 = ho3Var7.f13110c;
                if (str != null) {
                    cf3Var3.m5282S0("Authorization", str);
                }
                return dc9Var;
            case 22:
                ho3 ho3Var8 = (ho3) obj;
                ho3Var8.getClass();
                rn3 rn3Var8 = rn3.f30808b;
                ho3Var8.f13109b = iz1.m5339G("GET");
                wv8.m11692k("https://beta.laneapi.com/users/", kb1.m6164f(3, String.valueOf(str)), "/presence", ho3Var8.f13108a);
                return dc9Var;
            case 23:
                ho3 ho3Var9 = (ho3) obj;
                ho3Var9.getClass();
                rn3 rn3Var9 = rn3.f30808b;
                ho3Var9.f13109b = iz1.m5339G("GET");
                wv8.m11691j(str, 3, "https://beta.laneapi.com/v1/shares/", ho3Var9.f13108a);
                return dc9Var;
            case 24:
                ho3 ho3Var10 = (ho3) obj;
                ho3Var10.getClass();
                rn3 rn3Var10 = rn3.f30808b;
                ho3Var10.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var10.f13108a, "https://beta.laneapi.com/winter/greetings");
                ho3Var10.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 25:
                ho3 ho3Var11 = (ho3) obj;
                ho3Var11.getClass();
                rn3 rn3Var11 = rn3.f30808b;
                ho3Var11.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var11.f13108a, "https://beta.laneapi.com/winter/greetings");
                ho3Var11.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 26:
                ho3 ho3Var12 = (ho3) obj;
                ho3Var12.getClass();
                rn3 rn3Var12 = rn3.f30808b;
                ho3Var12.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var12.f13108a, "https://beta.laneapi.com/platforms/v2/hints");
                if (str != null) {
                    k15.m5961r(ho3Var12, "q", str);
                }
                return dc9Var;
            case 27:
                ho3 ho3Var13 = (ho3) obj;
                ho3Var13.getClass();
                rn3 rn3Var13 = rn3.f30808b;
                ho3Var13.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var13.f13108a, "https://beta.laneapi.com/notifications/unread-count");
                ho3Var13.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            case 28:
                ho3 ho3Var14 = (ho3) obj;
                ho3Var14.getClass();
                rn3 rn3Var14 = rn3.f30808b;
                ho3Var14.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var14.f13108a, "https://beta.laneapi.com/users/me/appearance");
                ho3Var14.f13110c.m5282S0("Authorization", str);
                return dc9Var;
            default:
                ho3 ho3Var15 = (ho3) obj;
                ho3Var15.getClass();
                rn3 rn3Var15 = rn3.f30808b;
                ho3Var15.f13109b = iz1.m5339G("DELETE");
                db9.m2295b(ho3Var15.f13108a, "https://beta.laneapi.com/users/me/sessions/others");
                cf3 cf3Var4 = ho3Var15.f13110c;
                if (str != null) {
                    cf3Var4.m5282S0("Authorization", str);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ s87(String str, byte b) {
        this.f31795i = b;
        this.f31796j = str;
    }
}
