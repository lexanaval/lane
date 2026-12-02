package p000;

import android.os.Looper;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fq9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9827i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f9828j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9829k;

    public /* synthetic */ fq9(Object obj, tx9 tx9Var, String str, byte b) {
        this.f9827i = b;
        this.f9828j = obj;
        this.f9829k = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f9827i;
        lo5 lo5Var = lo5.f20136a;
        r99 r99VarM3568c = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f9829k;
        Object obj3 = this.f9828j;
        switch (b) {
            case 0:
                hq9 hq9Var = (hq9) obj3;
                bh1 bh1Var = (bh1) obj2;
                ri1 ri1Var = (ri1) obj;
                if (!hq9Var.f13232k) {
                    mn4 mn4VarM9288d = ri1Var.m9288d();
                    View view = ri1Var.f30516a;
                    qn4 qn4VarMo1185g = mn4VarM9288d.mo1185g();
                    hq9Var.f13234m = bh1Var;
                    if (hq9Var.f13233l != null) {
                        if (qn4VarMo1185g.f29073h.compareTo(en4.f8025k) >= 0) {
                            hq9Var.f13231j.m4540A(new bh1(-1723985096, true, new rw6(hq9Var, ri1Var, bh1Var, (byte) 12)));
                        }
                    } else if (!z14.m12812k(Looper.myLooper(), view.getHandler().getLooper())) {
                        view.post(new e79(hq9Var, qn4VarMo1185g, (byte) 2));
                    } else {
                        hq9Var.f13233l = qn4VarMo1185g;
                        qn4VarMo1185g.m8800a(hq9Var);
                    }
                }
                break;
            case 1:
                ((k36) obj).m6007f((l36) obj3, 0, 0, ((hr9) obj2).f13265w);
                break;
            case 2:
                tl2 tl2Var = (tl2) obj3;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("PATCH");
                wv8.m11691j((String) obj2, 3, "https://beta.laneapi.com/playlists/", ho3Var.f13108a);
                if (tl2Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = tl2Var;
                }
                p91 p91VarM3566a = fk7.m3566a(tl2.class);
                try {
                    r99VarM3568c = fk7.m3568c(tl2.class);
                    break;
                } catch (Throwable unused) {
                }
                wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
                ho3Var.f13110c.m5282S0("Content-Type", "application/json");
                break;
            case 3:
                km2 km2Var = (km2) obj3;
                String str = (String) obj2;
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var2.f13108a, "https://beta.laneapi.com/user/edit");
                if (km2Var == null) {
                    ho3Var2.f13111d = lo5Var;
                } else {
                    ho3Var2.f13111d = km2Var;
                }
                p91 p91VarM3566a2 = fk7.m3566a(km2.class);
                try {
                    r99VarM3568c = fk7.m3568c(km2.class);
                    break;
                } catch (Throwable unused2) {
                }
                wv8.m11688g(p91VarM3566a2, r99VarM3568c, ho3Var2);
                cf3 cf3Var = ho3Var2.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                cf3Var.m5282S0("Content-Type", "application/json");
                break;
            case 4:
                z39 z39Var = (z39) obj3;
                String str2 = (String) obj2;
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var3.f13108a, "https://beta.laneapi.com/user/tracks");
                if (str2 != null) {
                    k15.m5961r(ho3Var3, "prefetch", str2);
                }
                if (z39Var == null) {
                    ho3Var3.f13111d = lo5Var;
                } else {
                    ho3Var3.f13111d = z39Var;
                }
                p91 p91VarM3566a3 = fk7.m3566a(z39.class);
                try {
                    r99VarM3568c = fk7.m3568c(z39.class);
                    break;
                } catch (Throwable unused3) {
                }
                wv8.m11688g(p91VarM3566a3, r99VarM3568c, ho3Var3);
                ho3Var3.f13110c.m5282S0("Content-Type", "application/json");
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ld5 ld5Var = (ld5) obj3;
                String str3 = (String) obj2;
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var4.f13108a, "https://beta.laneapi.com/user/upload/photo");
                if (ld5Var == null) {
                    ho3Var4.f13111d = lo5Var;
                    p91 p91VarM3566a4 = fk7.m3566a(ld5.class);
                    try {
                        r99VarM3568c = fk7.m3568c(ld5.class);
                        break;
                    } catch (Throwable unused4) {
                    }
                    wv8.m11688g(p91VarM3566a4, r99VarM3568c, ho3Var4);
                } else {
                    ho3Var4.f13111d = ld5Var;
                    ho3Var4.m4635a(null);
                }
                cf3 cf3Var2 = ho3Var4.f13110c;
                if (str3 != null) {
                    cf3Var2.m5282S0("Authorization", str3);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                bn8 bn8Var = (bn8) obj3;
                String str4 = (String) obj2;
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/onboarding/finish");
                if (bn8Var == null) {
                    ho3Var5.f13111d = lo5Var;
                } else {
                    ho3Var5.f13111d = bn8Var;
                }
                p91 p91VarM3566a5 = fk7.m3566a(bn8.class);
                try {
                    r99VarM3568c = fk7.m3568c(bn8.class);
                    break;
                } catch (Throwable unused5) {
                }
                wv8.m11688g(p91VarM3566a5, r99VarM3568c, ho3Var5);
                cf3 cf3Var3 = ho3Var5.f13110c;
                if (str4 != null) {
                    cf3Var3.m5282S0("Authorization", str4);
                }
                cf3Var3.m5282S0("Content-Type", "application/json");
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                wr6 wr6Var = (wr6) obj3;
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("PATCH");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf((String) obj2)), "/tracks", ho3Var6.f13108a);
                if (wr6Var == null) {
                    ho3Var6.f13111d = lo5Var;
                } else {
                    ho3Var6.f13111d = wr6Var;
                }
                p91 p91VarM3566a6 = fk7.m3566a(wr6.class);
                try {
                    r99VarM3568c = fk7.m3568c(wr6.class);
                    break;
                } catch (Throwable unused6) {
                }
                wv8.m11688g(p91VarM3566a6, r99VarM3568c, ho3Var6);
                ho3Var6.f13110c.m5282S0("Content-Type", "application/json");
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                iz7 iz7Var = (iz7) obj3;
                String str5 = (String) obj2;
                ho3 ho3Var7 = (ho3) obj;
                ho3Var7.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var7.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var7.f13108a, "https://beta.laneapi.com/platforms/search/click");
                if (iz7Var == null) {
                    ho3Var7.f13111d = lo5Var;
                } else {
                    ho3Var7.f13111d = iz7Var;
                }
                p91 p91VarM3566a7 = fk7.m3566a(iz7.class);
                try {
                    r99VarM3568c = fk7.m3568c(iz7.class);
                    break;
                } catch (Throwable unused7) {
                }
                wv8.m11688g(p91VarM3566a7, r99VarM3568c, ho3Var7);
                cf3 cf3Var4 = ho3Var7.f13110c;
                if (str5 != null) {
                    cf3Var4.m5282S0("Authorization", str5);
                }
                cf3Var4.m5282S0("Content-Type", "application/json");
                break;
            case 9:
                C0305i5 c0305i5 = (C0305i5) obj3;
                String str6 = (String) obj2;
                ho3 ho3Var8 = (ho3) obj;
                ho3Var8.getClass();
                rn3 rn3Var8 = rn3.f30808b;
                ho3Var8.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var8.f13108a, "https://beta.laneapi.com/users/me/activity/events");
                if (c0305i5 == null) {
                    ho3Var8.f13111d = lo5Var;
                } else {
                    ho3Var8.f13111d = c0305i5;
                }
                p91 p91VarM3566a8 = fk7.m3566a(C0305i5.class);
                try {
                    r99VarM3568c = fk7.m3568c(C0305i5.class);
                    break;
                } catch (Throwable unused8) {
                }
                wv8.m11688g(p91VarM3566a8, r99VarM3568c, ho3Var8);
                cf3 cf3Var5 = ho3Var8.f13110c;
                if (str6 != null) {
                    cf3Var5.m5282S0("Authorization", str6);
                }
                cf3Var5.m5282S0("Content-Type", "application/json");
                break;
            case 10:
                mk7 mk7Var = (mk7) obj3;
                String str7 = (String) obj2;
                ho3 ho3Var9 = (ho3) obj;
                ho3Var9.getClass();
                rn3 rn3Var9 = rn3.f30808b;
                ho3Var9.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var9.f13108a, "https://beta.laneapi.com/auth/refresh/recover");
                if (mk7Var == null) {
                    ho3Var9.f13111d = lo5Var;
                } else {
                    ho3Var9.f13111d = mk7Var;
                }
                p91 p91VarM3566a9 = fk7.m3566a(mk7.class);
                try {
                    r99VarM3568c = fk7.m3568c(mk7.class);
                    break;
                } catch (Throwable unused9) {
                }
                wv8.m11688g(p91VarM3566a9, r99VarM3568c, ho3Var9);
                cf3 cf3Var6 = ho3Var9.f13110c;
                cf3Var6.m5282S0("LDI", str7);
                cf3Var6.m5282S0("Content-Type", "application/json");
                break;
            case 11:
                sk7 sk7Var = (sk7) obj3;
                String str8 = (String) obj2;
                ho3 ho3Var10 = (ho3) obj;
                ho3Var10.getClass();
                rn3 rn3Var10 = rn3.f30808b;
                ho3Var10.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var10.f13108a, "https://beta.laneapi.com/auth/refresh");
                if (sk7Var == null) {
                    ho3Var10.f13111d = lo5Var;
                } else {
                    ho3Var10.f13111d = sk7Var;
                }
                p91 p91VarM3566a10 = fk7.m3566a(sk7.class);
                try {
                    r99VarM3568c = fk7.m3568c(sk7.class);
                    break;
                } catch (Throwable unused10) {
                }
                wv8.m11688g(p91VarM3566a10, r99VarM3568c, ho3Var10);
                cf3 cf3Var7 = ho3Var10.f13110c;
                if (str8 != null) {
                    cf3Var7.m5282S0("LDI", str8);
                }
                cf3Var7.m5282S0("Content-Type", "application/json");
                break;
            case 12:
                xq1 xq1Var = (xq1) obj3;
                String str9 = (String) obj2;
                ho3 ho3Var11 = (ho3) obj;
                ho3Var11.getClass();
                rn3 rn3Var11 = rn3.f30808b;
                ho3Var11.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var11.f13108a, "https://beta.laneapi.com/comment/track");
                if (xq1Var == null) {
                    ho3Var11.f13111d = lo5Var;
                } else {
                    ho3Var11.f13111d = xq1Var;
                }
                p91 p91VarM3566a11 = fk7.m3566a(xq1.class);
                try {
                    r99VarM3568c = fk7.m3568c(xq1.class);
                    break;
                } catch (Throwable unused11) {
                }
                wv8.m11688g(p91VarM3566a11, r99VarM3568c, ho3Var11);
                cf3 cf3Var8 = ho3Var11.f13110c;
                if (str9 != null) {
                    cf3Var8.m5282S0("Authorization", str9);
                }
                cf3Var8.m5282S0("Content-Type", "application/json");
                break;
            case 13:
                q68 q68Var = (q68) obj3;
                String str10 = (String) obj2;
                ho3 ho3Var12 = (ho3) obj;
                ho3Var12.getClass();
                rn3 rn3Var12 = rn3.f30808b;
                ho3Var12.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var12.f13108a, "https://beta.laneapi.com/user/status");
                if (q68Var == null) {
                    ho3Var12.f13111d = lo5Var;
                } else {
                    ho3Var12.f13111d = q68Var;
                }
                p91 p91VarM3566a12 = fk7.m3566a(q68.class);
                try {
                    r99VarM3568c = fk7.m3568c(q68.class);
                    break;
                } catch (Throwable unused12) {
                }
                wv8.m11688g(p91VarM3566a12, r99VarM3568c, ho3Var12);
                cf3 cf3Var9 = ho3Var12.f13110c;
                if (str10 != null) {
                    cf3Var9.m5282S0("Authorization", str10);
                }
                cf3Var9.m5282S0("Content-Type", "application/json");
                break;
            default:
                nd9 nd9Var = (nd9) obj3;
                String str11 = (String) obj2;
                ho3 ho3Var13 = (ho3) obj;
                ho3Var13.getClass();
                rn3 rn3Var13 = rn3.f30808b;
                ho3Var13.f13109b = iz1.m5339G("PATCH");
                db9.m2295b(ho3Var13.f13108a, "https://beta.laneapi.com/users/me/recommendation-settings");
                if (nd9Var == null) {
                    ho3Var13.f13111d = lo5Var;
                } else {
                    ho3Var13.f13111d = nd9Var;
                }
                p91 p91VarM3566a13 = fk7.m3566a(nd9.class);
                try {
                    r99VarM3568c = fk7.m3568c(nd9.class);
                    break;
                } catch (Throwable unused13) {
                }
                wv8.m11688g(p91VarM3566a13, r99VarM3568c, ho3Var13);
                cf3 cf3Var10 = ho3Var13.f13110c;
                if (str11 != null) {
                    cf3Var10.m5282S0("Authorization", str11);
                }
                cf3Var10.m5282S0("Content-Type", "application/json");
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ fq9(Object obj, Object obj2, byte b) {
        this.f9827i = b;
        this.f9828j = obj;
        this.f9829k = obj2;
    }
}
