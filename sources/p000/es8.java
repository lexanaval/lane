package p000;

import android.content.ClipDescription;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class es8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8347i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f8348j;

    public /* synthetic */ es8(Object obj, byte b) {
        this.f8347i = b;
        this.f8348j = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f8347i;
        boolean z = false;
        lo5 lo5Var = lo5.f20136a;
        r99 r99VarM3568c = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f8348j;
        switch (b) {
            case 0:
                j17 j17Var = (j17) obj2;
                m89 m89Var = (m89) obj;
                if (m89Var instanceof C0604q9) {
                    j17Var.mo37c(((C0604q9) m89Var).f28528w);
                    return Boolean.TRUE;
                }
                fr2.m3619r("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 1:
                at8 at8Var = (at8) obj2;
                be4 be4Var = (be4) obj;
                uj7 uj7Var = (uj7) at8Var.f1648C.f27989y.getValue();
                if (uj7Var == null) {
                    uj7Var = uj7.f35798e;
                }
                be4 be4VarM10816e = at8Var.f1646A.m10816e();
                if (be4VarM10816e != null) {
                    return ni0.m7565o0(uj7Var, be4VarM10816e, be4Var);
                }
                vy3.m11160d("Required value was null.");
                fr2.m3617p();
                return null;
            case 2:
                ClipDescription clipDescription = ((lb2) obj).f19492a.getClipDescription();
                Iterable<u85> iterable = (Iterable) ((ft8) obj2).mo240b();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (u85 u85Var : iterable) {
                        if (z14.m12812k(u85Var, u85.f35277c) || (clipDescription != null && clipDescription.hasMimeType(u85Var.f35278a))) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                ru8 ru8Var = (ru8) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                gy5 gy5Var = ru8Var.f31163a;
                float fM4324h = gy5Var.m4324h() + fFloatValue;
                gy5 gy5Var2 = ru8Var.f31164b;
                if (fM4324h > gy5Var2.m4324h()) {
                    fFloatValue = gy5Var2.m4324h() - gy5Var.m4324h();
                } else if (fM4324h < 0.0f) {
                    fFloatValue = -gy5Var.m4324h();
                }
                gy5Var.m4325i(gy5Var.m4324h() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 4:
                xw8 xw8Var = (xw8) obj2;
                C0662rt c0662rt = (C0662rt) obj;
                InterfaceC0550ot interfaceC0550ot = (InterfaceC0550ot) c0662rt.f31100a;
                if (interfaceC0550ot instanceof to4) {
                    to4 to4Var = (to4) interfaceC0550ot;
                    if (to4Var.f34442b == null) {
                        return C0662rt.m9417a(c0662rt, new to4(to4Var.f34441a, xw8Var), 0, 0, 14);
                    }
                }
                if (!(interfaceC0550ot instanceof so4)) {
                    return c0662rt;
                }
                so4 so4Var = (so4) interfaceC0550ot;
                return so4Var.f32633b == null ? C0662rt.m9417a(c0662rt, new so4(so4Var.f32632a, xw8Var), 0, 0, 14) : c0662rt;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21894t7, ((pd4) obj2).f27139b));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                w29 w29Var = (w29) obj2;
                return pd4.m8383a((pd4) obj, w29Var.f38056b, 0L, w29Var.f38055a, 65375);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                str.getClass();
                return (e57) ((Map) ((l57) obj2).f19164j.f32186i.getValue()).get(str);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return u39.m10602a((u39) obj, ((Boolean) ((pq7) obj2).f27693a).booleanValue(), false, false, true, null, 4);
            case 9:
                e99 e99Var = (e99) obj2;
                q91 q91Var = (q91) obj;
                q91Var.getClass();
                q91Var.m8686a("first", e99Var.f7364a.mo24e());
                q91Var.m8686a("second", e99Var.f7365b.mo24e());
                q91Var.m8686a("third", e99Var.f7366c.mo24e());
                return dc9Var;
            case 10:
                yp0 yp0Var = (yp0) obj2;
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, ho0.m4634g(yp0Var.f42176b.f25974b));
                mc4 mc4Var = mc4.f21613b5;
                vp0 vp0Var = yp0Var.f42175a;
                m38.m7100r(o38Var2, jd4.m5641b(mc4Var, Integer.valueOf(vp0Var.f37395c), Integer.valueOf(vp0Var.f37396d)));
                return dc9Var;
            case 11:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7147Z0(md2Var, (C0951zm) obj2, bc1.m1005c(0.026f, bc1.f2451e), 0.0f, null, 60);
                return dc9Var;
            case 12:
                tp1 tp1Var = (tp1) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/playlists");
                if (tp1Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = tp1Var;
                }
                p91 p91VarM3566a = fk7.m3566a(tp1.class);
                try {
                    r99VarM3568c = fk7.m3568c(tp1.class);
                    break;
                } catch (Throwable unused) {
                }
                wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
                ho3Var.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 13:
                kd9 kd9Var = (kd9) obj2;
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var2.f13108a, "https://beta.laneapi.com/user/settings/privacy");
                if (kd9Var == null) {
                    ho3Var2.f13111d = lo5Var;
                } else {
                    ho3Var2.f13111d = kd9Var;
                }
                p91 p91VarM3566a2 = fk7.m3566a(kd9.class);
                try {
                    r99VarM3568c = fk7.m3568c(kd9.class);
                    break;
                } catch (Throwable unused2) {
                }
                wv8.m11688g(p91VarM3566a2, r99VarM3568c, ho3Var2);
                ho3Var2.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 14:
                u54 u54Var = (u54) obj2;
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var3.f13108a, "https://beta.laneapi.com/payments/sessions");
                if (u54Var == null) {
                    ho3Var3.f13111d = lo5Var;
                } else {
                    ho3Var3.f13111d = u54Var;
                }
                p91 p91VarM3566a3 = fk7.m3566a(u54.class);
                try {
                    r99VarM3568c = fk7.m3568c(u54.class);
                    break;
                } catch (Throwable unused3) {
                }
                wv8.m11688g(p91VarM3566a3, r99VarM3568c, ho3Var3);
                ho3Var3.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 15:
                rq1 rq1Var = (rq1) obj2;
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var4.f13108a, "https://beta.laneapi.com/shares");
                if (rq1Var == null) {
                    ho3Var4.f13111d = lo5Var;
                } else {
                    ho3Var4.f13111d = rq1Var;
                }
                p91 p91VarM3566a4 = fk7.m3566a(rq1.class);
                try {
                    r99VarM3568c = fk7.m3568c(rq1.class);
                    break;
                } catch (Throwable unused4) {
                }
                wv8.m11688g(p91VarM3566a4, r99VarM3568c, ho3Var4);
                ho3Var4.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 16:
                xf3 xf3Var = (xf3) obj2;
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/user/search/history/items/bump");
                if (xf3Var == null) {
                    ho3Var5.f13111d = lo5Var;
                } else {
                    ho3Var5.f13111d = xf3Var;
                }
                p91 p91VarM3566a5 = fk7.m3566a(xf3.class);
                try {
                    r99VarM3568c = fk7.m3568c(xf3.class);
                    break;
                } catch (Throwable unused5) {
                }
                wv8.m11688g(p91VarM3566a5, r99VarM3568c, ho3Var5);
                ho3Var5.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 17:
                hd9 hd9Var = (hd9) obj2;
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var6.f13108a, "https://beta.laneapi.com/user/presence");
                if (hd9Var == null) {
                    ho3Var6.f13111d = lo5Var;
                } else {
                    ho3Var6.f13111d = hd9Var;
                }
                p91 p91VarM3566a6 = fk7.m3566a(hd9.class);
                try {
                    r99VarM3568c = fk7.m3568c(hd9.class);
                    break;
                } catch (Throwable unused6) {
                }
                wv8.m11688g(p91VarM3566a6, r99VarM3568c, ho3Var6);
                ho3Var6.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 18:
                e17 e17Var = (e17) obj2;
                ho3 ho3Var7 = (ho3) obj;
                ho3Var7.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var7.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var7.f13108a, "https://beta.laneapi.com/user/presence/heartbeat");
                if (e17Var == null) {
                    ho3Var7.f13111d = lo5Var;
                } else {
                    ho3Var7.f13111d = e17Var;
                }
                p91 p91VarM3566a7 = fk7.m3566a(e17.class);
                try {
                    r99VarM3568c = fk7.m3568c(e17.class);
                    break;
                } catch (Throwable unused7) {
                }
                wv8.m11688g(p91VarM3566a7, r99VarM3568c, ho3Var7);
                ho3Var7.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 19:
                ed9 ed9Var = (ed9) obj2;
                ho3 ho3Var8 = (ho3) obj;
                ho3Var8.getClass();
                rn3 rn3Var8 = rn3.f30808b;
                ho3Var8.f13109b = iz1.m5339G("PUT");
                db9.m2295b(ho3Var8.f13108a, "https://beta.laneapi.com/users/me/client-context");
                if (ed9Var == null) {
                    ho3Var8.f13111d = lo5Var;
                } else {
                    ho3Var8.f13111d = ed9Var;
                }
                p91 p91VarM3566a8 = fk7.m3566a(ed9.class);
                try {
                    r99VarM3568c = fk7.m3568c(ed9.class);
                    break;
                } catch (Throwable unused8) {
                }
                wv8.m11688g(p91VarM3566a8, r99VarM3568c, ho3Var8);
                ho3Var8.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
            default:
                zb0 zb0Var = (zb0) obj2;
                ho3 ho3Var9 = (ho3) obj;
                ho3Var9.getClass();
                rn3 rn3Var9 = rn3.f30808b;
                ho3Var9.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var9.f13108a, "https://beta.laneapi.com/auth/login");
                if (zb0Var == null) {
                    ho3Var9.f13111d = lo5Var;
                } else {
                    ho3Var9.f13111d = zb0Var;
                }
                p91 p91VarM3566a9 = fk7.m3566a(zb0.class);
                try {
                    r99VarM3568c = fk7.m3568c(zb0.class);
                    break;
                } catch (Throwable unused9) {
                }
                wv8.m11688g(p91VarM3566a9, r99VarM3568c, ho3Var9);
                ho3Var9.f13110c.m5282S0("Content-Type", "application/json");
                return dc9Var;
        }
    }

    public /* synthetic */ es8(Object obj, Object obj2, byte b) {
        this.f8347i = b;
        this.f8348j = obj;
    }
}
