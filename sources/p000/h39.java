package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h39 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final h39 f12127a;
    private static final g48 descriptor;

    static {
        h39 h39Var = new h39();
        f12127a = h39Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.TrackData", h39Var, 13);
        ps6Var.m8493l("songId", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("title", true);
        ps6Var.m8493l("artistsDisplayedName", true);
        ps6Var.m8493l("coverUrl", true);
        ps6Var.m8493l("duration", true);
        ps6Var.m8493l("genre", true);
        ps6Var.m8493l("spData", true);
        ps6Var.m8493l("scData", true);
        ps6Var.m8493l("dzData", true);
        ps6Var.m8493l("tgData", true);
        ps6Var.m8493l("artistAvatars", true);
        ps6Var.m8493l("coverUrlHighQuality", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = j39.f15650o;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, of8.f25323a, ve8.f36986a, vz1.f37844a, br8.f3187a, kf4VarArr[11].getValue(), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = j39.f15650o;
        List list = null;
        dr8 dr8Var = null;
        xz1 xz1Var = null;
        xe8 xe8Var = null;
        String str = null;
        qf8 qf8Var = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        String strMo2668n7 = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strMo2668n2 = strMo2668n2;
                    z = false;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 0:
                    strMo2668n2 = strMo2668n2;
                    i |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    strMo2668n2 = strMo2668n2;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    strMo2668n = strMo2668n;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    strMo2668n = strMo2668n;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    strMo2668n = strMo2668n;
                    break;
                case 4:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n7 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    qf8Var = (qf8) yi1VarMo2661c.mo2672r(g48Var, 7, of8.f25323a, qf8Var);
                    i |= 128;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    xe8Var = (xe8) yi1VarMo2661c.mo2672r(g48Var, 8, ve8.f36986a, xe8Var);
                    i |= 256;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 9:
                    xz1Var = (xz1) yi1VarMo2661c.mo2672r(g48Var, 9, vz1.f37844a, xz1Var);
                    i |= 512;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 10:
                    dr8Var = (dr8) yi1VarMo2661c.mo2672r(g48Var, 10, br8.f3187a, dr8Var);
                    i |= 1024;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 11:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 11, (a74) kf4VarArr[11].getValue(), list);
                    i |= 2048;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 12:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str);
                    i |= 4096;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new j39(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, strMo2668n6, strMo2668n7, qf8Var, xe8Var, xz1Var, dr8Var, list, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        j39 j39Var = (j39) obj;
        j39Var.getClass();
        String str = j39Var.f15663m;
        List list = j39Var.f15662l;
        dr8 dr8Var = j39Var.f15661k;
        xz1 xz1Var = j39Var.f15660j;
        xe8 xe8Var = j39Var.f15659i;
        qf8 qf8Var = j39Var.f15658h;
        String str2 = j39Var.f15657g;
        String str3 = j39Var.f15656f;
        String str4 = j39Var.f15655e;
        String str5 = j39Var.f15654d;
        String str6 = j39Var.f15653c;
        String str7 = j39Var.f15652b;
        String str8 = j39Var.f15651a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = j39.f15650o;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str8, "")) {
            zi1VarMo148c.mo170y(g48Var, 0, str8);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str7, "")) {
            zi1VarMo148c.mo170y(g48Var, 1, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str6, "")) {
            zi1VarMo148c.mo170y(g48Var, 2, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "")) {
            zi1VarMo148c.mo170y(g48Var, 3, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 4, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 5, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "")) {
            zi1VarMo148c.mo170y(g48Var, 6, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(qf8Var, new qf8(3, null))) {
            zi1VarMo148c.mo161p(g48Var, 7, of8.f25323a, qf8Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(xe8Var, new xe8())) {
            zi1VarMo148c.mo161p(g48Var, 8, ve8.f36986a, xe8Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(xz1Var, new xz1())) {
            zi1VarMo148c.mo161p(g48Var, 9, vz1.f37844a, xz1Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(dr8Var, new dr8())) {
            zi1VarMo148c.mo161p(g48Var, 10, br8.f3187a, dr8Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 11, (a74) kf4VarArr[11].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != 0) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
