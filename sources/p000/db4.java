package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final db4 f5802a;
    private static final g48 descriptor;

    static {
        db4 db4Var = new db4();
        f5802a = db4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneArtistItem", db4Var, 16);
        ps6Var.m8493l("name", true);
        ps6Var.m8493l("id", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("description", true);
        ps6Var.m8493l("verified", true);
        ps6Var.m8493l("avatarUrl", true);
        ps6Var.m8493l("headerUrl", true);
        ps6Var.m8493l("biography", true);
        ps6Var.m8493l("monthlyListeners", true);
        ps6Var.m8493l("topTracks", true);
        ps6Var.m8493l("recentTracks", true);
        ps6Var.m8493l("albums", true);
        ps6Var.m8493l("relatedArtists", true);
        ps6Var.m8493l("lastUpdated", true);
        ps6Var.m8493l("custom", true);
        ps6Var.m8493l("playlists", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = fb4.f9149r;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, ny0.f24549a, hl8Var, hl8Var, hl8Var, ru4Var, kf4VarArr[9].getValue(), q30.f28281b, kf4VarArr[11].getValue(), kf4VarArr[12].getValue(), ru4Var, fy5.m3837z(ab4.f460a), kf4VarArr[15].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = fb4.f9149r;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        List list = null;
        cb4 cb4Var = null;
        List list2 = null;
        List list3 = null;
        boolean z = true;
        List list4 = null;
        kx5 kx5Var = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        boolean zMo2679y = false;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        String strMo2668n7 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strMo2668n = strMo2668n;
                    z = false;
                    strMo2668n = strMo2668n;
                    break;
                case 0:
                    i |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    z = z;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    z = z;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    z = z;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    z = z;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    z = z;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n7 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    z = z;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 8);
                    i |= 256;
                    z = z;
                    break;
                case 9:
                    list4 = (List) yi1VarMo2661c.mo2672r(g48Var, 9, (a74) kf4VarArr[9].getValue(), list4);
                    i |= 512;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    kx5Var = (kx5) yi1VarMo2661c.mo2672r(g48Var, 10, q30.f28281b, kx5Var);
                    i |= 1024;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 11:
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 11, (a74) kf4VarArr[11].getValue(), list3);
                    i |= 2048;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 12:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 12, (a74) kf4VarArr[12].getValue(), list2);
                    i |= 4096;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 13:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 13);
                    i |= 8192;
                    z = z;
                    break;
                case 14:
                    cb4Var = (cb4) yi1VarMo2661c.mo2678x(g48Var, 14, ab4.f460a, cb4Var);
                    i |= 16384;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 15:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 15, (a74) kf4VarArr[15].getValue(), list);
                    i |= 32768;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new fb4(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, zMo2679y, strMo2668n5, strMo2668n6, strMo2668n7, jMo2657D, list4, kx5Var, list3, list2, jMo2657D2, cb4Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148  */
    /* JADX WARN: Code duplicated, block: B:73:0x014c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x015b  */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        List list;
        List list2;
        List list3;
        fb4 fb4Var = (fb4) obj;
        fb4Var.getClass();
        List list4 = fb4Var.f9165p;
        cb4 cb4Var = fb4Var.f9164o;
        long j = fb4Var.f9163n;
        List list5 = fb4Var.f9162m;
        List list6 = fb4Var.f9161l;
        kx5 kx5Var = fb4Var.f9160k;
        List list7 = fb4Var.f9159j;
        long j2 = fb4Var.f9158i;
        String str = fb4Var.f9157h;
        String str2 = fb4Var.f9156g;
        String str3 = fb4Var.f9155f;
        boolean z = fb4Var.f9154e;
        String str4 = fb4Var.f9153d;
        String str5 = fb4Var.f9152c;
        String str6 = fb4Var.f9151b;
        String str7 = fb4Var.f9150a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = fb4.f9149r;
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
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 4, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 5, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "")) {
            zi1VarMo148c.mo170y(g48Var, 6, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, "")) {
            zi1VarMo148c.mo170y(g48Var, 7, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 8, j2);
        }
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list7, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 9, (a74) kf4VarArr[9].getValue(), list7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(kx5Var, new kx5(wn2Var, 0L, 1, 50, 0))) {
            zi1VarMo148c.mo161p(g48Var, 10, q30.f28281b, kx5Var);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            list = list6;
            if (!z14.m12812k(list, wn2Var)) {
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                list2 = list5;
                if (!z14.m12812k(list2, wn2Var)) {
                }
                if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
                    zi1VarMo148c.mo155j(g48Var, 13, j);
                }
                if (zi1VarMo148c.mo151f(g48Var) || cb4Var != null) {
                    zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
                }
                if (zi1VarMo148c.mo151f(g48Var)) {
                    list3 = list4;
                    if (!z14.m12812k(list3, wn2Var)) {
                    }
                    zi1VarMo148c.mo146a(g48Var);
                }
                list3 = list4;
                zi1VarMo148c.mo161p(g48Var, 15, (a74) kf4VarArr[15].getValue(), list3);
                zi1VarMo148c.mo146a(g48Var);
            }
            list2 = list5;
            zi1VarMo148c.mo161p(g48Var, 12, (a74) kf4VarArr[12].getValue(), list2);
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo155j(g48Var, 13, j);
            } else {
                zi1VarMo148c.mo155j(g48Var, 13, j);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
            } else {
                zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                list3 = list4;
                if (!z14.m12812k(list3, wn2Var)) {
                }
                zi1VarMo148c.mo146a(g48Var);
            }
            list3 = list4;
            zi1VarMo148c.mo161p(g48Var, 15, (a74) kf4VarArr[15].getValue(), list3);
            zi1VarMo148c.mo146a(g48Var);
        }
        list = list6;
        zi1VarMo148c.mo161p(g48Var, 11, (a74) kf4VarArr[11].getValue(), list);
        if (zi1VarMo148c.mo151f(g48Var)) {
            list2 = list5;
            if (!z14.m12812k(list2, wn2Var)) {
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo155j(g48Var, 13, j);
            } else {
                zi1VarMo148c.mo155j(g48Var, 13, j);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
            } else {
                zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                list3 = list4;
                if (!z14.m12812k(list3, wn2Var)) {
                }
                zi1VarMo148c.mo146a(g48Var);
            }
            list3 = list4;
            zi1VarMo148c.mo161p(g48Var, 15, (a74) kf4VarArr[15].getValue(), list3);
            zi1VarMo148c.mo146a(g48Var);
        }
        list2 = list5;
        zi1VarMo148c.mo161p(g48Var, 12, (a74) kf4VarArr[12].getValue(), list2);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo155j(g48Var, 13, j);
        } else {
            zi1VarMo148c.mo155j(g48Var, 13, j);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
        } else {
            zi1VarMo148c.mo134B(g48Var, 14, ab4.f460a, cb4Var);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            list3 = list4;
            if (!z14.m12812k(list3, wn2Var)) {
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        list3 = list4;
        zi1VarMo148c.mo161p(g48Var, 15, (a74) kf4VarArr[15].getValue(), list3);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
