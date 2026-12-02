package p000;

import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final qh2 f28806a;
    private static final g48 descriptor;

    static {
        qh2 qh2Var = new qh2();
        f28806a = qh2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoSnapshot", qh2Var, 18);
        ps6Var.m8493l("schemaVersion", false);
        ps6Var.m8493l("snapshotId", false);
        ps6Var.m8493l("revision", false);
        ps6Var.m8493l("year", false);
        ps6Var.m8493l("provenance", false);
        ps6Var.m8493l("coverage", false);
        ps6Var.m8493l("totalListeningSeconds", true);
        ps6Var.m8493l("totalPlays", true);
        ps6Var.m8493l("uniqueTracks", true);
        ps6Var.m8493l("artists", true);
        ps6Var.m8493l("albums", true);
        ps6Var.m8493l("topTracks", true);
        ps6Var.m8493l("topArtistIds", true);
        ps6Var.m8493l("monthlyArtists", true);
        ps6Var.m8493l("discoveries", true);
        ps6Var.m8493l("priorHistoryComplete", true);
        ps6Var.m8493l("memory", true);
        ps6Var.m8493l("disabledChapters", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = sh2.f32270s;
        v04 v04Var = v04.f36362a;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{v04Var, hl8Var, hl8Var, v04Var, hl8Var, rf2.f30402a, fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), kf4VarArr[9].getValue(), kf4VarArr[10].getValue(), kf4VarArr[11].getValue(), kf4VarArr[12].getValue(), kf4VarArr[13].getValue(), kf4VarArr[14].getValue(), ny0.f24549a, fy5.m3837z(sg2.f32238a), kf4VarArr[17].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        int i;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = sh2.f32270s;
        List list = null;
        List list2 = null;
        List list3 = null;
        Long l = null;
        List list4 = null;
        Long l2 = null;
        int i2 = 0;
        List list5 = null;
        List list6 = null;
        ug2 ug2Var = null;
        Set set = null;
        String strMo2668n = null;
        tf2 tf2Var = null;
        Long l3 = null;
        boolean z = true;
        int iMo2673s = 0;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        int iMo2673s2 = 0;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    list = list;
                    z = false;
                    tf2Var = tf2Var;
                    list = list;
                    break;
                case 0:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                    i2 |= 1;
                    tf2Var = tf2Var;
                    strMo2668n = strMo2668n;
                    list = list;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i2 |= 2;
                    strMo2668n = strMo2668n;
                    list = list;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i2 |= 4;
                    strMo2668n = strMo2668n;
                    list = list;
                    break;
                case 3:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i2 |= 8;
                    strMo2668n = strMo2668n;
                    list = list;
                    break;
                case 4:
                    list = list;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i2 |= 16;
                    list = list;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    tf2Var = (tf2) yi1VarMo2661c.mo2672r(g48Var, 5, rf2.f30402a, tf2Var);
                    i2 |= 32;
                    strMo2668n = strMo2668n;
                    list = list;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    l3 = (Long) yi1VarMo2661c.mo2678x(g48Var, 6, ru4.f31152a, l3);
                    i2 |= 64;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 7, ru4.f31152a, l2);
                    i2 |= 128;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 8, ru4.f31152a, l);
                    i2 |= 256;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 9:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 9, (a74) kf4VarArr[9].getValue(), list3);
                    i2 |= 512;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 10:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 10, (a74) kf4VarArr[10].getValue(), list2);
                    i2 |= 1024;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 11:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 11, (a74) kf4VarArr[11].getValue(), list);
                    i2 |= 2048;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 12:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    list4 = (List) yi1VarMo2661c.mo2672r(g48Var, 12, (a74) kf4VarArr[12].getValue(), list4);
                    i2 |= 4096;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 13:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    list5 = (List) yi1VarMo2661c.mo2672r(g48Var, 13, (a74) kf4VarArr[13].getValue(), list5);
                    i2 |= 8192;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 14:
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    list6 = (List) yi1VarMo2661c.mo2672r(g48Var, 14, (a74) kf4VarArr[14].getValue(), list6);
                    i2 |= 16384;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 15:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 15);
                    i2 |= 32768;
                    strMo2668n = strMo2668n;
                    break;
                case 16:
                    ug2Var = (ug2) yi1VarMo2661c.mo2678x(g48Var, 16, sg2.f32238a, ug2Var);
                    i = 65536;
                    i2 |= i;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                case 17:
                    set = (Set) yi1VarMo2661c.mo2672r(g48Var, 17, (a74) kf4VarArr[17].getValue(), set);
                    i = 131072;
                    i2 |= i;
                    strMo2668n = strMo2668n;
                    tf2Var = tf2Var;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        Set set2 = set;
        return new sh2(i2, iMo2673s, strMo2668n2, strMo2668n3, iMo2673s2, strMo2668n, tf2Var, l3, l2, l, list3, list2, list, list4, list5, list6, zMo2679y, ug2Var, set2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        Set set;
        sh2 sh2Var = (sh2) obj;
        sh2Var.getClass();
        Set set2 = sh2Var.f32288r;
        ug2 ug2Var = sh2Var.f32287q;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = sh2.f32270s;
        int i = sh2Var.f32271a;
        boolean z = sh2Var.f32286p;
        List list = sh2Var.f32285o;
        List list2 = sh2Var.f32284n;
        List list3 = sh2Var.f32283m;
        List list4 = sh2Var.f32282l;
        List list5 = sh2Var.f32281k;
        List list6 = sh2Var.f32280j;
        Long l = sh2Var.f32279i;
        Long l2 = sh2Var.f32278h;
        Long l3 = sh2Var.f32277g;
        zi1VarMo148c.mo169x(0, i, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, sh2Var.f32272b);
        zi1VarMo148c.mo170y(g48Var, 2, sh2Var.f32273c);
        zi1VarMo148c.mo169x(3, sh2Var.f32274d, g48Var);
        zi1VarMo148c.mo170y(g48Var, 4, sh2Var.f32275e);
        zi1VarMo148c.mo161p(g48Var, 5, rf2.f30402a, sh2Var.f32276f);
        if (zi1VarMo148c.mo151f(g48Var) || l3 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, ru4.f31152a, l3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 8, ru4.f31152a, l);
        }
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list6, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 9, (a74) kf4VarArr[9].getValue(), list6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list5, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 10, (a74) kf4VarArr[10].getValue(), list5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list4, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 11, (a74) kf4VarArr[11].getValue(), list4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list3, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 12, (a74) kf4VarArr[12].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list2, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 13, (a74) kf4VarArr[13].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 14, (a74) kf4VarArr[14].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 15, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ug2Var != null) {
            zi1VarMo148c.mo134B(g48Var, 16, sg2.f32238a, ug2Var);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            set = set2;
            if (!z14.m12812k(set, co2.f4694i)) {
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        set = set2;
        zi1VarMo148c.mo161p(g48Var, 17, (a74) kf4VarArr[17].getValue(), set);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
