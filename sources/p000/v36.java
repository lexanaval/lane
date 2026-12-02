package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v36 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final v36 f36504a;
    private static final g48 descriptor;

    static {
        v36 v36Var = new v36();
        f36504a = v36Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlatformImportProgress", v36Var, 13);
        ps6Var.m8493l("importId", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("stage", false);
        ps6Var.m8493l("progressPercent", false);
        ps6Var.m8493l("processedTracks", false);
        ps6Var.m8493l("totalTracks", false);
        ps6Var.m8493l("importedTracks", false);
        ps6Var.m8493l("skippedTracks", false);
        ps6Var.m8493l("sequence", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("updatedAt", false);
        ps6Var.m8493l("errorCode", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        v04 v04Var = v04.f36362a;
        a74 a74VarM3837z = fy5.m3837z(v04Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, v04Var, v04Var, a74VarM3837z, v04Var, v04Var, ru4Var, ru4Var, ru4Var, a74VarM3837z2};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        int iMo2673s4 = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        Integer num = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        boolean z = true;
        String str = null;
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
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 6, v04.f36362a, num);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    iMo2673s4 = yi1VarMo2661c.mo2673s(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 11);
                    i |= 2048;
                    break;
                case 12:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str);
                    i |= 4096;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new x36(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, iMo2673s, iMo2673s2, num, iMo2673s3, iMo2673s4, jMo2657D, jMo2657D2, jMo2657D3, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        x36 x36Var = (x36) obj;
        x36Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = x36Var.f39672a;
        String str2 = x36Var.f39684m;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, x36Var.f39673b);
        zi1VarMo148c.mo170y(g48Var, 2, x36Var.f39674c);
        zi1VarMo148c.mo170y(g48Var, 3, x36Var.f39675d);
        zi1VarMo148c.mo169x(4, x36Var.f39676e, g48Var);
        zi1VarMo148c.mo169x(5, x36Var.f39677f, g48Var);
        zi1VarMo148c.mo134B(g48Var, 6, v04.f36362a, x36Var.f39678g);
        zi1VarMo148c.mo169x(7, x36Var.f39679h, g48Var);
        zi1VarMo148c.mo169x(8, x36Var.f39680i, g48Var);
        zi1VarMo148c.mo155j(g48Var, 9, x36Var.f39681j);
        zi1VarMo148c.mo155j(g48Var, 10, x36Var.f39682k);
        zi1VarMo148c.mo155j(g48Var, 11, x36Var.f39683l);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
