package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uc4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final uc4 f35411a;
    private static final g48 descriptor;

    static {
        uc4 uc4Var = new uc4();
        f35411a = uc4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LanePlaylistItem", uc4Var, 13);
        ps6Var.m8493l("playlistId", true);
        ps6Var.m8493l("playlistImageUrl", true);
        ps6Var.m8493l("playlistName", true);
        ps6Var.m8493l("playlistDescription", true);
        ps6Var.m8493l("playlistTracksIds", true);
        ps6Var.m8493l("playlistTracks", true);
        ps6Var.m8493l("creatorLid", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("tracksCount", true);
        ps6Var.m8493l("visibility", true);
        ps6Var.m8493l("lastPrefetchTime", true);
        ps6Var.m8493l("userInfo", true);
        ps6Var.m8493l("collaboratorIds", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = wc4.f38512o;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, kf4VarArr[4].getValue(), kf4VarArr[5].getValue(), hl8Var, hl8Var, v04.f36362a, hl8Var, ru4.f31152a, fy5.m3837z(pe9.f27205a), kf4VarArr[12].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = wc4.f38512o;
        Object obj = null;
        List list = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        List list2 = null;
        List list3 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        String strMo2668n7 = null;
        long jMo2657D = 0;
        int i = 0;
        int iMo2673s = 0;
        boolean z = true;
        re9 re9Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 5, (a74) kf4VarArr[5].getValue(), list3);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    strMo2668n7 = yi1VarMo2661c.mo2668n(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    re9Var = (re9) yi1VarMo2661c.mo2678x(g48Var, 11, pe9.f27205a, re9Var);
                    i |= 2048;
                    break;
                case 12:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 12, (a74) kf4VarArr[12].getValue(), list);
                    i |= 4096;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new wc4(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, list2, list3, strMo2668n5, strMo2668n6, iMo2673s, strMo2668n7, jMo2657D, re9Var, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        List list;
        wc4 wc4Var = (wc4) obj;
        wc4Var.getClass();
        List list2 = wc4Var.f38525m;
        re9 re9Var = wc4Var.f38524l;
        long j = wc4Var.f38523k;
        String str = wc4Var.f38522j;
        int i = wc4Var.f38521i;
        String str2 = wc4Var.f38520h;
        String str3 = wc4Var.f38519g;
        List list3 = wc4Var.f38518f;
        List list4 = wc4Var.f38517e;
        String str4 = wc4Var.f38516d;
        String str5 = wc4Var.f38515c;
        String str6 = wc4Var.f38514b;
        String str7 = wc4Var.f38513a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = wc4.f38512o;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str7, "")) {
            zi1VarMo148c.mo170y(g48Var, 0, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str6, "")) {
            zi1VarMo148c.mo170y(g48Var, 1, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "")) {
            zi1VarMo148c.mo170y(g48Var, 2, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 3, str4);
        }
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list4, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), list4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list3, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 5, (a74) kf4VarArr[5].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 6, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "")) {
            zi1VarMo148c.mo170y(g48Var, 7, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != 0) {
            zi1VarMo148c.mo169x(8, i, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, "public")) {
            zi1VarMo148c.mo170y(g48Var, 9, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 10, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || re9Var != 0) {
            zi1VarMo148c.mo134B(g48Var, 11, pe9.f27205a, re9Var);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            list = list2;
            if (!z14.m12812k(list, wn2Var)) {
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        list = list2;
        zi1VarMo148c.mo161p(g48Var, 12, (a74) kf4VarArr[12].getValue(), list);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
