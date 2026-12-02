package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hk4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final hk4 f12951a;
    private static final g48 descriptor;

    static {
        hk4 hk4Var = new hk4();
        f12951a = hk4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LibraryCollectionItem", hk4Var, 17);
        ps6Var.m8493l("playlistId", true);
        ps6Var.m8493l("playlistImageUrl", true);
        ps6Var.m8493l("playlistName", true);
        ps6Var.m8493l("playlistDescription", true);
        ps6Var.m8493l("playlistTracksIds", true);
        ps6Var.m8493l("playlistTracks", true);
        ps6Var.m8493l("creatorLid", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("tracksCount", true);
        ps6Var.m8493l("tracksVersion", true);
        ps6Var.m8493l("visibility", true);
        ps6Var.m8493l("lastPrefetchTime", true);
        ps6Var.m8493l("userInfo", true);
        ps6Var.m8493l("collaboratorIds", true);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("capabilities", false);
        ps6Var.m8493l("allowCollaboratorInvites", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = jk4.f16350s;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{fy5.m3837z(hl8Var), hl8Var, hl8Var, hl8Var, kf4VarArr[4].getValue(), fy5.m3837z((a74) kf4VarArr[5].getValue()), hl8Var, hl8Var, v04.f36362a, ru4Var, hl8Var, ru4Var, fy5.m3837z(pe9.f27205a), kf4VarArr[13].getValue(), kf4VarArr[14].getValue(), ek4.f7876a, ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        kf4[] kf4VarArr;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr2 = jk4.f16350s;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        gk4 gk4Var = null;
        lk4 lk4Var = null;
        boolean z = true;
        re9 re9Var = null;
        List list = null;
        int i = 0;
        String str = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        List list2 = null;
        List list3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        int iMo2673s = 0;
        String strMo2668n6 = null;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    kf4VarArr = kf4VarArr2;
                    z = false;
                    break;
                case 0:
                    kf4VarArr = kf4VarArr2;
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 0, hl8.f12990a, str);
                    i |= 1;
                    break;
                case 1:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    kf4VarArr = kf4VarArr2;
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    kf4VarArr = kf4VarArr2;
                    list3 = (List) yi1VarMo2661c.mo2678x(g48Var, 5, (a74) kf4VarArr[5].getValue(), list3);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    kf4VarArr = kf4VarArr2;
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 11);
                    i |= 2048;
                    break;
                case 12:
                    kf4VarArr = kf4VarArr2;
                    re9Var = (re9) yi1VarMo2661c.mo2678x(g48Var, 12, pe9.f27205a, re9Var);
                    i |= 4096;
                    break;
                case 13:
                    kf4VarArr = kf4VarArr2;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 13, (a74) kf4VarArr[13].getValue(), list);
                    i |= 8192;
                    break;
                case 14:
                    kf4VarArr = kf4VarArr2;
                    lk4Var = (lk4) yi1VarMo2661c.mo2672r(g48Var, 14, (a74) kf4VarArr[14].getValue(), lk4Var);
                    i |= 16384;
                    break;
                case 15:
                    kf4VarArr = kf4VarArr2;
                    gk4Var = (gk4) yi1VarMo2661c.mo2672r(g48Var, 15, ek4.f7876a, gk4Var);
                    i |= 32768;
                    break;
                case 16:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 16);
                    i |= 65536;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            kf4VarArr2 = kf4VarArr;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new jk4(i, str, strMo2668n, strMo2668n2, strMo2668n3, list2, list3, strMo2668n4, strMo2668n5, iMo2673s, jMo2657D, strMo2668n6, jMo2657D2, re9Var, list, lk4Var, gk4Var, zMo2679y);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    /* JADX WARN: Code duplicated, block: B:75:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x016a  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        String str;
        List list;
        boolean z;
        jk4 jk4Var = (jk4) obj;
        jk4Var.getClass();
        List list2 = jk4Var.f16364n;
        re9 re9Var = jk4Var.f16363m;
        long j = jk4Var.f16362l;
        String str2 = jk4Var.f16361k;
        long j2 = jk4Var.f16360j;
        int i = jk4Var.f16359i;
        String str3 = jk4Var.f16358h;
        String str4 = jk4Var.f16357g;
        List list3 = jk4Var.f16356f;
        List list4 = jk4Var.f16355e;
        String str5 = jk4Var.f16354d;
        String str6 = jk4Var.f16353c;
        String str7 = jk4Var.f16352b;
        String str8 = jk4Var.f16351a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = jk4.f16350s;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str8, "")) {
            zi1VarMo148c.mo134B(g48Var, 0, hl8.f12990a, str8);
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
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list4, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), list4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list3, wn2Var)) {
            zi1VarMo148c.mo134B(g48Var, 5, (a74) kf4VarArr[5].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 6, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 7, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != 0) {
            zi1VarMo148c.mo169x(8, i, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 9, j2);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            str = str2;
            if (!z14.m12812k(str, "public")) {
            }
            if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
                zi1VarMo148c.mo155j(g48Var, 11, j);
            }
            if (zi1VarMo148c.mo151f(g48Var) || re9Var != null) {
                zi1VarMo148c.mo134B(g48Var, 12, pe9.f27205a, re9Var);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                list = list2;
                if (!z14.m12812k(list, wn2Var)) {
                }
                a74 a74Var = (a74) kf4VarArr[14].getValue();
                lk4 lk4Var = jk4Var.f16365o;
                z = jk4Var.f16367q;
                zi1VarMo148c.mo161p(g48Var, 14, a74Var, lk4Var);
                zi1VarMo148c.mo161p(g48Var, 15, ek4.f7876a, jk4Var.f16366p);
                if (zi1VarMo148c.mo151f(g48Var) || z) {
                    zi1VarMo148c.mo159n(g48Var, 16, z);
                }
                zi1VarMo148c.mo146a(g48Var);
            }
            list = list2;
            zi1VarMo148c.mo161p(g48Var, 13, (a74) kf4VarArr[13].getValue(), list);
            a74 a74Var2 = (a74) kf4VarArr[14].getValue();
            lk4 lk4Var2 = jk4Var.f16365o;
            z = jk4Var.f16367q;
            zi1VarMo148c.mo161p(g48Var, 14, a74Var2, lk4Var2);
            zi1VarMo148c.mo161p(g48Var, 15, ek4.f7876a, jk4Var.f16366p);
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo159n(g48Var, 16, z);
            } else {
                zi1VarMo148c.mo159n(g48Var, 16, z);
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        str = str2;
        zi1VarMo148c.mo170y(g48Var, 10, str);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo155j(g48Var, 11, j);
        } else {
            zi1VarMo148c.mo155j(g48Var, 11, j);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo134B(g48Var, 12, pe9.f27205a, re9Var);
        } else {
            zi1VarMo148c.mo134B(g48Var, 12, pe9.f27205a, re9Var);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            list = list2;
            if (!z14.m12812k(list, wn2Var)) {
            }
            a74 a74Var3 = (a74) kf4VarArr[14].getValue();
            lk4 lk4Var3 = jk4Var.f16365o;
            z = jk4Var.f16367q;
            zi1VarMo148c.mo161p(g48Var, 14, a74Var3, lk4Var3);
            zi1VarMo148c.mo161p(g48Var, 15, ek4.f7876a, jk4Var.f16366p);
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo159n(g48Var, 16, z);
            } else {
                zi1VarMo148c.mo159n(g48Var, 16, z);
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        list = list2;
        zi1VarMo148c.mo161p(g48Var, 13, (a74) kf4VarArr[13].getValue(), list);
        a74 a74Var4 = (a74) kf4VarArr[14].getValue();
        lk4 lk4Var4 = jk4Var.f16365o;
        z = jk4Var.f16367q;
        zi1VarMo148c.mo161p(g48Var, 14, a74Var4, lk4Var4);
        zi1VarMo148c.mo161p(g48Var, 15, ek4.f7876a, jk4Var.f16366p);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo159n(g48Var, 16, z);
        } else {
            zi1VarMo148c.mo159n(g48Var, 16, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
