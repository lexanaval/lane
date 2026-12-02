package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xa4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final xa4 f40014a;
    private static final g48 descriptor;

    static {
        xa4 xa4Var = new xa4();
        f40014a = xa4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneAlbumResponse", xa4Var, 14);
        ps6Var.m8493l("name", false);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("type", false);
        ps6Var.m8493l("coverUrl", false);
        ps6Var.m8493l("year", false);
        ps6Var.m8493l("artists", false);
        ps6Var.m8493l("artistsDisplayedName", false);
        ps6Var.m8493l("totalDurationSeconds", false);
        ps6Var.m8493l("totalDurationMinutes", false);
        ps6Var.m8493l("lastUpdated", false);
        ps6Var.m8493l("tracks", false);
        ps6Var.m8493l("relatedAlbums", false);
        ps6Var.m8493l("artistDetails", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = za4.f43071o;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, kf4VarArr[6].getValue(), hl8Var, ru4Var, ru4Var, ru4Var, C0832we.f38602a, kf4VarArr[12].getValue(), kf4VarArr[13].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        kf4[] kf4VarArr;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr2 = za4.f43071o;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        List list = null;
        List list2 = null;
        boolean z = true;
        List list3 = null;
        C0906ye c0906ye = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        String strMo2668n7 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    kf4VarArr = kf4VarArr2;
                    z = false;
                    break;
                case 0:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    kf4VarArr = kf4VarArr2;
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 6, (a74) kf4VarArr[6].getValue(), list3);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n7 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    kf4VarArr = kf4VarArr2;
                    c0906ye = (C0906ye) yi1VarMo2661c.mo2672r(g48Var, 11, C0832we.f38602a, c0906ye);
                    i |= 2048;
                    break;
                case 12:
                    kf4VarArr = kf4VarArr2;
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 12, (a74) kf4VarArr[12].getValue(), list2);
                    i |= 4096;
                    break;
                case 13:
                    kf4VarArr = kf4VarArr2;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 13, (a74) kf4VarArr2[13].getValue(), list);
                    i |= 8192;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            kf4VarArr2 = kf4VarArr;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new za4(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, strMo2668n6, list3, strMo2668n7, jMo2657D, jMo2657D2, jMo2657D3, c0906ye, list2, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        za4 za4Var = (za4) obj;
        za4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = za4.f43071o;
        String str = za4Var.f43072a;
        List list = za4Var.f43085n;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, za4Var.f43073b);
        zi1VarMo148c.mo170y(g48Var, 2, za4Var.f43074c);
        zi1VarMo148c.mo170y(g48Var, 3, za4Var.f43075d);
        zi1VarMo148c.mo170y(g48Var, 4, za4Var.f43076e);
        zi1VarMo148c.mo170y(g48Var, 5, za4Var.f43077f);
        zi1VarMo148c.mo161p(g48Var, 6, (a74) kf4VarArr[6].getValue(), za4Var.f43078g);
        zi1VarMo148c.mo170y(g48Var, 7, za4Var.f43079h);
        zi1VarMo148c.mo155j(g48Var, 8, za4Var.f43080i);
        zi1VarMo148c.mo155j(g48Var, 9, za4Var.f43081j);
        zi1VarMo148c.mo155j(g48Var, 10, za4Var.f43082k);
        zi1VarMo148c.mo161p(g48Var, 11, C0832we.f38602a, za4Var.f43083l);
        zi1VarMo148c.mo161p(g48Var, 12, (a74) kf4VarArr[12].getValue(), za4Var.f43084m);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 13, (a74) kf4VarArr[13].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
