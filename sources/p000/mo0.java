package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mo0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final mo0 f22540a;
    private static final g48 descriptor;

    static {
        mo0 mo0Var = new mo0();
        f22540a = mo0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeDropCard", mo0Var, 14);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("description", false);
        ps6Var.m8493l("dropKind", false);
        ps6Var.m8493l("subject", false);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("supply", false);
        ps6Var.m8493l("mintedCount", false);
        ps6Var.m8493l("transferPolicy", false);
        ps6Var.m8493l("asset", false);
        ps6Var.m8493l("poster", false);
        ps6Var.m8493l("signal", true);
        ps6Var.m8493l("collectionId", true);
        ps6Var.m8493l("framePreviewImage", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = oo0.f25972o;
        hl8 hl8Var = hl8.f12990a;
        ku0 ku0Var = ku0.f18592a;
        v04 v04Var = v04.f36362a;
        aj0 aj0Var = aj0.f877a;
        return new a74[]{hl8Var, ku0Var, ku0Var, hl8Var, hu0.f13321a, hl8Var, v04Var, v04Var, hl8Var, gj0.f11201a, aj0Var, kf4VarArr[11].getValue(), fy5.m3837z(hl8Var), fy5.m3837z(aj0Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = oo0.f25972o;
        cj0 cj0Var = null;
        String str = null;
        fu0 fu0Var = null;
        cj0 cj0Var2 = null;
        boolean z = true;
        ij0 ij0Var = null;
        int i = 0;
        String strMo2668n = null;
        mu0 mu0Var = null;
        mu0 mu0Var2 = null;
        String strMo2668n2 = null;
        ju0 ju0Var = null;
        String strMo2668n3 = null;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        String strMo2668n4 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    i |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    z = z;
                    break;
                case 1:
                    mu0Var = (mu0) yi1VarMo2661c.mo2672r(g48Var, 1, ku0.f18592a, mu0Var);
                    i |= 2;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 2:
                    mu0Var2 = (mu0) yi1VarMo2661c.mo2672r(g48Var, 2, ku0.f18592a, mu0Var2);
                    i |= 4;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 3:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    ju0Var = (ju0) yi1VarMo2661c.mo2672r(g48Var, 4, hu0.f13321a, ju0Var);
                    i |= 16;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    z = z;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 6);
                    i |= 64;
                    z = z;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 7);
                    i |= 128;
                    z = z;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 8);
                    i |= 256;
                    z = z;
                    break;
                case 9:
                    ij0Var = (ij0) yi1VarMo2661c.mo2672r(g48Var, 9, gj0.f11201a, ij0Var);
                    i |= 512;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    cj0Var2 = (cj0) yi1VarMo2661c.mo2672r(g48Var, 10, aj0.f877a, cj0Var2);
                    i |= 1024;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 11:
                    fu0Var = (fu0) yi1VarMo2661c.mo2672r(g48Var, 11, (a74) kf4VarArr[11].getValue(), fu0Var);
                    i |= 2048;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 12:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str);
                    i |= 4096;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 13:
                    cj0Var = (cj0) yi1VarMo2661c.mo2678x(g48Var, 13, aj0.f877a, cj0Var);
                    i |= 8192;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new oo0(i, strMo2668n, mu0Var, mu0Var2, strMo2668n2, ju0Var, strMo2668n3, iMo2673s, iMo2673s2, strMo2668n4, ij0Var, cj0Var2, fu0Var, str, cj0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        oo0 oo0Var = (oo0) obj;
        oo0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = oo0.f25972o;
        String str = oo0Var.f25973a;
        cj0 cj0Var = oo0Var.f25986n;
        String str2 = oo0Var.f25985m;
        fu0 fu0Var = oo0Var.f25984l;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        ku0 ku0Var = ku0.f18592a;
        zi1VarMo148c.mo161p(g48Var, 1, ku0Var, oo0Var.f25974b);
        zi1VarMo148c.mo161p(g48Var, 2, ku0Var, oo0Var.f25975c);
        zi1VarMo148c.mo170y(g48Var, 3, oo0Var.f25976d);
        zi1VarMo148c.mo161p(g48Var, 4, hu0.f13321a, oo0Var.f25977e);
        zi1VarMo148c.mo170y(g48Var, 5, oo0Var.f25978f);
        zi1VarMo148c.mo169x(6, oo0Var.f25979g, g48Var);
        zi1VarMo148c.mo169x(7, oo0Var.f25980h, g48Var);
        zi1VarMo148c.mo170y(g48Var, 8, oo0Var.f25981i);
        zi1VarMo148c.mo161p(g48Var, 9, gj0.f11201a, oo0Var.f25982j);
        aj0 aj0Var = aj0.f877a;
        zi1VarMo148c.mo161p(g48Var, 10, aj0Var, oo0Var.f25983k);
        if (zi1VarMo148c.mo151f(g48Var) || fu0Var != fu0.f9998j) {
            zi1VarMo148c.mo161p(g48Var, 11, (a74) kf4VarArr[11].getValue(), fu0Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || cj0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 13, aj0Var, cj0Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
