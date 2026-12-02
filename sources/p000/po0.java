package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class po0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final po0 f27565a;
    private static final g48 descriptor;

    static {
        po0 po0Var = new po0();
        f27565a = po0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeDropDefinition", po0Var, 17);
        ps6Var.m8493l("editionKey", false);
        ps6Var.m8493l("issuer", false);
        ps6Var.m8493l("subject", false);
        ps6Var.m8493l("dropKind", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("description", false);
        ps6Var.m8493l("supply", false);
        ps6Var.m8493l("participationMode", false);
        ps6Var.m8493l("issuanceMode", false);
        ps6Var.m8493l("maxEarnedPerUser", false);
        ps6Var.m8493l("transferPolicy", false);
        ps6Var.m8493l("access", false);
        ps6Var.m8493l("issuanceEndsAt", true);
        ps6Var.m8493l("asset", true);
        ps6Var.m8493l("rules", true);
        ps6Var.m8493l("collectionId", true);
        ps6Var.m8493l("signal", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ro0.f30846r;
        hl8 hl8Var = hl8.f12990a;
        ku0 ku0Var = ku0.f18592a;
        v04 v04Var = v04.f36362a;
        return new a74[]{hl8Var, cq0.f4931a, hu0.f13321a, hl8Var, ku0Var, ku0Var, v04Var, hl8Var, hl8Var, v04Var, hl8Var, si0.f32333a, fy5.m3837z(hl8Var), fy5.m3837z(gj0.f11201a), fy5.m3837z(w54.f38233a), fy5.m3837z(hl8Var), kf4VarArr[16].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        int i;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ro0.f30846r;
        String str = null;
        u54 u54Var = null;
        ij0 ij0Var = null;
        String str2 = null;
        fu0 fu0Var = null;
        ui0 ui0Var = null;
        int i2 = 0;
        String strMo2668n = null;
        eq0 eq0Var = null;
        ju0 ju0Var = null;
        String strMo2668n2 = null;
        mu0 mu0Var = null;
        mu0 mu0Var2 = null;
        int iMo2673s = 0;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        int iMo2673s2 = 0;
        String strMo2668n5 = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    strMo2668n = strMo2668n;
                    break;
                case 0:
                    strMo2668n2 = strMo2668n2;
                    i2 |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    strMo2668n2 = strMo2668n2;
                    break;
                case 1:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    eq0Var = (eq0) yi1VarMo2661c.mo2672r(g48Var, 1, cq0.f4931a, eq0Var);
                    i2 |= 2;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 2:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    ju0Var = (ju0) yi1VarMo2661c.mo2672r(g48Var, 2, hu0.f13321a, ju0Var);
                    i2 |= 4;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 3:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i2 |= 8;
                    strMo2668n = strMo2668n;
                    break;
                case 4:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    mu0Var = (mu0) yi1VarMo2661c.mo2672r(g48Var, 4, ku0.f18592a, mu0Var);
                    i2 |= 16;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    mu0Var2 = (mu0) yi1VarMo2661c.mo2672r(g48Var, 5, ku0.f18592a, mu0Var2);
                    i2 |= 32;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 6);
                    i2 |= 64;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i2 |= 128;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 8);
                    i2 |= 256;
                    strMo2668n = strMo2668n;
                    break;
                case 9:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 9);
                    i2 |= 512;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 10);
                    i2 |= 1024;
                    strMo2668n = strMo2668n;
                    break;
                case 11:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    ui0Var = (ui0) yi1VarMo2661c.mo2672r(g48Var, 11, si0.f32333a, ui0Var);
                    i2 |= 2048;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 12:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str2);
                    i2 |= 4096;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 13:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    ij0Var = (ij0) yi1VarMo2661c.mo2678x(g48Var, 13, gj0.f11201a, ij0Var);
                    i2 |= 8192;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 14:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    u54Var = (u54) yi1VarMo2661c.mo2678x(g48Var, 14, w54.f38233a, u54Var);
                    i2 |= 16384;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 15:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 15, hl8.f12990a, str);
                    i = 32768;
                    i2 |= i;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 16:
                    fu0Var = (fu0) yi1VarMo2661c.mo2672r(g48Var, 16, (a74) kf4VarArr[16].getValue(), fu0Var);
                    i = 65536;
                    i2 |= i;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ro0(i2, strMo2668n, eq0Var, ju0Var, strMo2668n2, mu0Var, mu0Var2, iMo2673s, strMo2668n3, strMo2668n4, iMo2673s2, strMo2668n5, ui0Var, str2, ij0Var, u54Var, str, fu0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ro0 ro0Var = (ro0) obj;
        ro0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ro0.f30846r;
        String str = ro0Var.f30847a;
        fu0 fu0Var = ro0Var.f30863q;
        String str2 = ro0Var.f30862p;
        u54 u54Var = ro0Var.f30861o;
        ij0 ij0Var = ro0Var.f30860n;
        String str3 = ro0Var.f30859m;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo161p(g48Var, 1, cq0.f4931a, ro0Var.f30848b);
        zi1VarMo148c.mo161p(g48Var, 2, hu0.f13321a, ro0Var.f30849c);
        zi1VarMo148c.mo170y(g48Var, 3, ro0Var.f30850d);
        ku0 ku0Var = ku0.f18592a;
        zi1VarMo148c.mo161p(g48Var, 4, ku0Var, ro0Var.f30851e);
        zi1VarMo148c.mo161p(g48Var, 5, ku0Var, ro0Var.f30852f);
        zi1VarMo148c.mo169x(6, ro0Var.f30853g, g48Var);
        zi1VarMo148c.mo170y(g48Var, 7, ro0Var.f30854h);
        zi1VarMo148c.mo170y(g48Var, 8, ro0Var.f30855i);
        zi1VarMo148c.mo169x(9, ro0Var.f30856j, g48Var);
        zi1VarMo148c.mo170y(g48Var, 10, ro0Var.f30857k);
        zi1VarMo148c.mo161p(g48Var, 11, si0.f32333a, ro0Var.f30858l);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ij0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 13, gj0.f11201a, ij0Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || u54Var != null) {
            zi1VarMo148c.mo134B(g48Var, 14, w54.f38233a, u54Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 15, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || fu0Var != fu0.f9998j) {
            zi1VarMo148c.mo161p(g48Var, 16, (a74) kf4VarArr[16].getValue(), fu0Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
