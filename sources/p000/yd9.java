package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yd9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final yd9 f41724a;
    private static final g48 descriptor;

    static {
        yd9 yd9Var = new yd9();
        f41724a = yd9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.User", yd9Var, 15);
        ps6Var.m8493l("telegramId", true);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("email", true);
        ps6Var.m8493l("premiumExpiresIn", true);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("headerUrl", true);
        ps6Var.m8493l("userPlaylists", false);
        ps6Var.m8493l("deviceIds", false);
        ps6Var.m8493l("searchHistory", false);
        ps6Var.m8493l("countryCode", true);
        ps6Var.m8493l("isAutoRenewalActive", true);
        ps6Var.m8493l("statusText", true);
        ps6Var.m8493l("privacySettings", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ae9.f653p;
        ru4 ru4Var = ru4.f31152a;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{ru4Var, hl8Var, hl8Var, hl8Var, hl8Var, ru4Var, hl8Var, fy5.m3837z(hl8Var), kf4VarArr[8].getValue(), kf4VarArr[9].getValue(), kf4VarArr[10].getValue(), hl8Var, ny0.f24549a, fy5.m3837z(hl8Var), ye9.f41781a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        long jMo2657D;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ae9.f653p;
        long j = 0;
        long jMo2657D2 = 0;
        af9 af9Var = null;
        String str = null;
        List list = null;
        boolean z = true;
        String str2 = null;
        List list2 = null;
        List list3 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    jMo2657D = j;
                    z = false;
                    j = jMo2657D;
                    break;
                case 0:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                    i |= 1;
                    z = z;
                    j = jMo2657D;
                    break;
                case 1:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    z = z;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    z = z;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    z = z;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    z = z;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D = j;
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str2);
                    i |= 128;
                    z = z;
                    j = jMo2657D;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    jMo2657D = j;
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 8, (a74) kf4VarArr[8].getValue(), list3);
                    i |= 256;
                    z = z;
                    j = jMo2657D;
                    break;
                case 9:
                    jMo2657D = j;
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 9, (a74) kf4VarArr[9].getValue(), list2);
                    i |= 512;
                    z = z;
                    j = jMo2657D;
                    break;
                case 10:
                    jMo2657D = j;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 10, (a74) kf4VarArr[10].getValue(), list);
                    i |= 1024;
                    z = z;
                    j = jMo2657D;
                    break;
                case 11:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 11);
                    i |= 2048;
                    z = z;
                    break;
                case 12:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 12);
                    i |= 4096;
                    z = z;
                    break;
                case 13:
                    jMo2657D = j;
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 13, hl8.f12990a, str);
                    i |= 8192;
                    z = z;
                    j = jMo2657D;
                    break;
                case 14:
                    jMo2657D = j;
                    af9Var = (af9) yi1VarMo2661c.mo2672r(g48Var, 14, ye9.f41781a, af9Var);
                    i |= 16384;
                    z = z;
                    j = jMo2657D;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ae9(i, j, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, jMo2657D2, strMo2668n5, str2, list3, list2, list, strMo2668n6, zMo2679y, str, af9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ae9 ae9Var = (ae9) obj;
        ae9Var.getClass();
        long j = ae9Var.f654a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ae9.f653p;
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 0, j);
        }
        String str = ae9Var.f655b;
        af9 af9Var = ae9Var.f668o;
        String str2 = ae9Var.f667n;
        boolean z = ae9Var.f666m;
        String str3 = ae9Var.f665l;
        String str4 = ae9Var.f661h;
        long j2 = ae9Var.f659f;
        String str5 = ae9Var.f658e;
        zi1VarMo148c.mo170y(g48Var, 1, str);
        zi1VarMo148c.mo170y(g48Var, 2, ae9Var.f656c);
        zi1VarMo148c.mo170y(g48Var, 3, ae9Var.f657d);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "")) {
            zi1VarMo148c.mo170y(g48Var, 4, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 5, j2);
        }
        zi1VarMo148c.mo170y(g48Var, 6, ae9Var.f660g);
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str4);
        }
        zi1VarMo148c.mo161p(g48Var, 8, (a74) kf4VarArr[8].getValue(), ae9Var.f662i);
        zi1VarMo148c.mo161p(g48Var, 9, (a74) kf4VarArr[9].getValue(), ae9Var.f663j);
        zi1VarMo148c.mo161p(g48Var, 10, (a74) kf4VarArr[10].getValue(), ae9Var.f664k);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "XX")) {
            zi1VarMo148c.mo170y(g48Var, 11, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z) {
            zi1VarMo148c.mo159n(g48Var, 12, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 13, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(af9Var, new af9())) {
            zi1VarMo148c.mo161p(g48Var, 14, ye9.f41781a, af9Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
