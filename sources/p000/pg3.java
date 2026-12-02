package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pg3 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final pg3 f27247a;
    private static final g48 descriptor;

    static {
        pg3 pg3Var = new pg3();
        f27247a = pg3Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.HomeFeedCard", pg3Var, 16);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("imageUrl", true);
        ps6Var.m8493l("subtitle", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("authorName", true);
        ps6Var.m8493l("tracksCount", true);
        ps6Var.m8493l("variant", true);
        ps6Var.m8493l("releaseType", true);
        ps6Var.m8493l("source", true);
        ps6Var.m8493l("lastPlayedAt", true);
        ps6Var.m8493l("actionUrl", true);
        ps6Var.m8493l("backgroundColor", true);
        ps6Var.m8493l("buttonText", true);
        ps6Var.m8493l("tracking", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(v04.f36362a), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(sg3.f32239a), fy5.m3837z(ru4.f31152a), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(pi7.f27352a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Long l = null;
        ug3 ug3Var = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        int i = 0;
        String str4 = null;
        String str5 = null;
        ri7 ri7Var = null;
        String strMo2668n = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Integer num = null;
        boolean z = true;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    l = l;
                    z = false;
                    str6 = str6;
                    l = l;
                    break;
                case 0:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    str6 = str6;
                    strMo2668n = strMo2668n;
                    l = l;
                    break;
                case 1:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    strMo2668n = strMo2668n;
                    l = l;
                    break;
                case 2:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    strMo2668n = strMo2668n;
                    l = l;
                    break;
                case 3:
                    l = l;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    l = l;
                    break;
                case 4:
                    str6 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str6);
                    i |= 16;
                    strMo2668n = strMo2668n;
                    l = l;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str7 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str7);
                    i |= 32;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str8 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str8);
                    i |= 64;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 7, v04.f36362a, num);
                    i |= 128;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 8, hl8.f12990a, str3);
                    i |= 256;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 9:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 9, hl8.f12990a, str);
                    i |= 512;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 10:
                    ug3Var = (ug3) yi1VarMo2661c.mo2678x(g48Var, 10, sg3.f32239a, ug3Var);
                    i |= 1024;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 11:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 11, ru4.f31152a, l);
                    i |= 2048;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 12:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str2);
                    i |= 4096;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 13:
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 13, hl8.f12990a, str4);
                    i |= 8192;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 14:
                    str5 = (String) yi1VarMo2661c.mo2678x(g48Var, 14, hl8.f12990a, str5);
                    i |= 16384;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                case 15:
                    ri7Var = (ri7) yi1VarMo2661c.mo2678x(g48Var, 15, pi7.f27352a, ri7Var);
                    i |= 32768;
                    strMo2668n = strMo2668n;
                    str6 = str6;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new rg3(i, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n, str6, str7, str8, num, str3, str, ug3Var, l, str2, str4, str5, ri7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        rg3 rg3Var = (rg3) obj;
        rg3Var.getClass();
        ri7 ri7Var = rg3Var.f30449p;
        String str = rg3Var.f30448o;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str2 = rg3Var.f30434a;
        String str3 = rg3Var.f30447n;
        String str4 = rg3Var.f30446m;
        Long l = rg3Var.f30445l;
        ug3 ug3Var = rg3Var.f30444k;
        String str5 = rg3Var.f30443j;
        String str6 = rg3Var.f30442i;
        Integer num = rg3Var.f30441h;
        String str7 = rg3Var.f30440g;
        String str8 = rg3Var.f30439f;
        String str9 = rg3Var.f30438e;
        String str10 = rg3Var.f30437d;
        zi1VarMo148c.mo170y(g48Var, 0, str2);
        zi1VarMo148c.mo170y(g48Var, 1, rg3Var.f30435b);
        zi1VarMo148c.mo170y(g48Var, 2, rg3Var.f30436c);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str10, "")) {
            zi1VarMo148c.mo170y(g48Var, 3, str10);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str9 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str9);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str8 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str8);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str7 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 7, v04.f36362a, num);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str6 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, hl8.f12990a, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str5 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, hl8.f12990a, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ug3Var != null) {
            zi1VarMo148c.mo134B(g48Var, 10, sg3.f32239a, ug3Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 11, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 13, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 14, hl8.f12990a, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ri7Var != null) {
            zi1VarMo148c.mo134B(g48Var, 15, pi7.f27352a, ri7Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
