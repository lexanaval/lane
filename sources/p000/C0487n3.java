package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: renamed from: n3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0487n3 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0487n3 f23161a;
    private static final g48 descriptor;

    static {
        C0487n3 c0487n3 = new C0487n3();
        f23161a = c0487n3;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AccountDto", c0487n3, 23);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("deviceIds", false);
        ps6Var.m8493l("userPlaylists", false);
        ps6Var.m8493l("searchHistory", false);
        ps6Var.m8493l("telegramId", true);
        ps6Var.m8493l("email", true);
        ps6Var.m8493l("premiumExpiresIn", true);
        ps6Var.m8493l("headerUrl", true);
        ps6Var.m8493l("fcmToken", true);
        ps6Var.m8493l("timezone", true);
        ps6Var.m8493l("interfaceLanguage", true);
        ps6Var.m8493l("countryCode", true);
        ps6Var.m8493l("statusTrackId", true);
        ps6Var.m8493l("statusText", true);
        ps6Var.m8493l("monobankCardToken", true);
        ps6Var.m8493l("isAutoRenewalActive", true);
        ps6Var.m8493l("lastAutoRenewAttempt", true);
        ps6Var.m8493l("privacySettings", true);
        ps6Var.m8493l("verified", true);
        ps6Var.m8493l("premiumSubscription", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = C0561p3.f26705y;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, kf4VarArr[4].getValue(), kf4VarArr[5].getValue(), kf4VarArr[6].getValue(), ru4Var, hl8Var, ru4Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), ny0Var, fy5.m3837z(ru4Var), ye9.f41781a, ny0Var, fy5.m3837z(f07.f8669a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        int i;
        int i2;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0561p3.f26705y;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        List list = null;
        String str6 = null;
        int i3 = 0;
        Long l = null;
        af9 af9Var = null;
        h07 h07Var = null;
        String strMo2668n = null;
        List list2 = null;
        List list3 = null;
        String strMo2668n2 = null;
        boolean z = true;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        String strMo2668n7 = null;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    str = str;
                    z = false;
                    list2 = list2;
                    str = str;
                    break;
                case 0:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i3 |= 1;
                    list2 = list2;
                    strMo2668n = strMo2668n;
                    str = str;
                    break;
                case 1:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i3 |= 2;
                    strMo2668n = strMo2668n;
                    str = str;
                    break;
                case 2:
                    strMo2668n7 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i3 |= 4;
                    strMo2668n = strMo2668n;
                    str = str;
                    break;
                case 3:
                    str = str;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i3 |= 8;
                    str = str;
                    break;
                case 4:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), list2);
                    i3 |= 16;
                    strMo2668n = strMo2668n;
                    str = str;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 5, (a74) kf4VarArr[5].getValue(), list3);
                    i3 |= 32;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 6, (a74) kf4VarArr[6].getValue(), list);
                    i3 |= 64;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n = strMo2668n;
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i3 |= 128;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n = strMo2668n;
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 8);
                    i3 |= 256;
                    strMo2668n = strMo2668n;
                    break;
                case 9:
                    strMo2668n = strMo2668n;
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i3 |= 512;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    str6 = (String) yi1VarMo2661c.mo2678x(g48Var, 10, hl8.f12990a, str6);
                    i3 |= 1024;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 11:
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 11, hl8.f12990a, str4);
                    i3 |= 2048;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 12:
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str3);
                    i3 |= 4096;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 13:
                    strMo2668n = strMo2668n;
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 13);
                    i3 |= 8192;
                    strMo2668n = strMo2668n;
                    break;
                case 14:
                    strMo2668n = strMo2668n;
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 14);
                    i3 |= 16384;
                    strMo2668n = strMo2668n;
                    break;
                case 15:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 15, hl8.f12990a, str2);
                    i = 32768;
                    i3 |= i;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 16:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 16, hl8.f12990a, str);
                    i = 65536;
                    i3 |= i;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 17:
                    str5 = (String) yi1VarMo2661c.mo2678x(g48Var, 17, hl8.f12990a, str5);
                    i = 131072;
                    i3 |= i;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 18:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 18);
                    i2 = 262144;
                    i3 |= i2;
                    strMo2668n = strMo2668n;
                    break;
                case 19:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 19, ru4.f31152a, l);
                    i = 524288;
                    i3 |= i;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 20:
                    af9Var = (af9) yi1VarMo2661c.mo2672r(g48Var, 20, ye9.f41781a, af9Var);
                    i = 1048576;
                    i3 |= i;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                case 21:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 21);
                    i2 = 2097152;
                    i3 |= i2;
                    strMo2668n = strMo2668n;
                    break;
                case 22:
                    h07Var = (h07) yi1VarMo2661c.mo2678x(g48Var, 22, f07.f8669a, h07Var);
                    i = 4194304;
                    i3 |= i;
                    strMo2668n = strMo2668n;
                    list2 = list2;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0561p3(i3, strMo2668n3, strMo2668n6, strMo2668n7, strMo2668n, list2, list3, list, jMo2657D, strMo2668n2, jMo2657D2, str6, str4, str3, strMo2668n4, strMo2668n5, str2, str, str5, zMo2679y, l, af9Var, zMo2679y2, h07Var);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0195  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        boolean z;
        af9 af9Var;
        C0561p3 c0561p3 = (C0561p3) obj;
        c0561p3.getClass();
        h07 h07Var = c0561p3.f26728w;
        boolean z2 = c0561p3.f26727v;
        af9 af9Var2 = c0561p3.f26726u;
        Long l = c0561p3.f26725t;
        boolean z3 = c0561p3.f26724s;
        String str = c0561p3.f26723r;
        String str2 = c0561p3.f26722q;
        String str3 = c0561p3.f26721p;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = C0561p3.f26705y;
        String str4 = c0561p3.f26706a;
        String str5 = c0561p3.f26720o;
        String str6 = c0561p3.f26719n;
        String str7 = c0561p3.f26718m;
        String str8 = c0561p3.f26717l;
        String str9 = c0561p3.f26716k;
        long j = c0561p3.f26715j;
        String str10 = c0561p3.f26714i;
        long j2 = c0561p3.f26713h;
        zi1VarMo148c.mo170y(g48Var, 0, str4);
        zi1VarMo148c.mo170y(g48Var, 1, c0561p3.f26707b);
        zi1VarMo148c.mo170y(g48Var, 2, c0561p3.f26708c);
        zi1VarMo148c.mo170y(g48Var, 3, c0561p3.f26709d);
        zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), c0561p3.f26710e);
        zi1VarMo148c.mo161p(g48Var, 5, (a74) kf4VarArr[5].getValue(), c0561p3.f26711f);
        zi1VarMo148c.mo161p(g48Var, 6, (a74) kf4VarArr[6].getValue(), c0561p3.f26712g);
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 7, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str10, "")) {
            zi1VarMo148c.mo170y(g48Var, 8, str10);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 9, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str9 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, hl8.f12990a, str9);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str8 != null) {
            zi1VarMo148c.mo134B(g48Var, 11, hl8.f12990a, str8);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str7 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str6, "en")) {
            zi1VarMo148c.mo170y(g48Var, 13, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "XX")) {
            zi1VarMo148c.mo170y(g48Var, 14, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 15, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 16, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 17, hl8.f12990a, str);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            z = z3;
            if (!z) {
            }
            if (zi1VarMo148c.mo151f(g48Var) || l != null) {
                zi1VarMo148c.mo134B(g48Var, 19, ru4.f31152a, l);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                af9Var = af9Var2;
                if (!z14.m12812k(af9Var, new af9())) {
                }
                if (zi1VarMo148c.mo151f(g48Var) || z2) {
                    zi1VarMo148c.mo159n(g48Var, 21, z2);
                }
                if (zi1VarMo148c.mo151f(g48Var) || h07Var != null) {
                    zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
                }
                zi1VarMo148c.mo146a(g48Var);
            }
            af9Var = af9Var2;
            zi1VarMo148c.mo161p(g48Var, 20, ye9.f41781a, af9Var);
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo159n(g48Var, 21, z2);
            } else {
                zi1VarMo148c.mo159n(g48Var, 21, z2);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
            } else {
                zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        z = z3;
        zi1VarMo148c.mo159n(g48Var, 18, z);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo134B(g48Var, 19, ru4.f31152a, l);
        } else {
            zi1VarMo148c.mo134B(g48Var, 19, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            af9Var = af9Var2;
            if (!z14.m12812k(af9Var, new af9())) {
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo159n(g48Var, 21, z2);
            } else {
                zi1VarMo148c.mo159n(g48Var, 21, z2);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
            } else {
                zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        af9Var = af9Var2;
        zi1VarMo148c.mo161p(g48Var, 20, ye9.f41781a, af9Var);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo159n(g48Var, 21, z2);
        } else {
            zi1VarMo148c.mo159n(g48Var, 21, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
        } else {
            zi1VarMo148c.mo134B(g48Var, 22, f07.f8669a, h07Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
