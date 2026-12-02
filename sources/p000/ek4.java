package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ek4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ek4 f7876a;
    private static final g48 descriptor;

    static {
        ek4 ek4Var = new ek4();
        f7876a = ek4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LibraryCollectionCapabilities", ek4Var, 9);
        ps6Var.m8493l("canAddTracks", false);
        ps6Var.m8493l("canRemoveTracks", false);
        ps6Var.m8493l("canReorder", false);
        ps6Var.m8493l("canEditMetadata", false);
        ps6Var.m8493l("canDelete", false);
        ps6Var.m8493l("canShare", false);
        ps6Var.m8493l("canChangeVisibility", false);
        ps6Var.m8493l("canManageCollaborators", false);
        ps6Var.m8493l("canInviteCollaborators", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, ny0Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        boolean zMo2679y3 = false;
        boolean zMo2679y4 = false;
        boolean zMo2679y5 = false;
        boolean zMo2679y6 = false;
        boolean zMo2679y7 = false;
        boolean zMo2679y8 = false;
        boolean zMo2679y9 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zMo2679y4 = yi1VarMo2661c.mo2679y(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zMo2679y5 = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    zMo2679y6 = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zMo2679y7 = yi1VarMo2661c.mo2679y(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    zMo2679y8 = yi1VarMo2661c.mo2679y(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    zMo2679y9 = yi1VarMo2661c.mo2679y(g48Var, 8);
                    i |= 256;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gk4(i, zMo2679y, zMo2679y2, zMo2679y3, zMo2679y4, zMo2679y5, zMo2679y6, zMo2679y7, zMo2679y8, zMo2679y9);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gk4 gk4Var = (gk4) obj;
        gk4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        boolean z = gk4Var.f11323a;
        boolean z2 = gk4Var.f11331i;
        zi1VarMo148c.mo159n(g48Var, 0, z);
        zi1VarMo148c.mo159n(g48Var, 1, gk4Var.f11324b);
        zi1VarMo148c.mo159n(g48Var, 2, gk4Var.f11325c);
        zi1VarMo148c.mo159n(g48Var, 3, gk4Var.f11326d);
        zi1VarMo148c.mo159n(g48Var, 4, gk4Var.f11327e);
        zi1VarMo148c.mo159n(g48Var, 5, gk4Var.f11328f);
        zi1VarMo148c.mo159n(g48Var, 6, gk4Var.f11329g);
        zi1VarMo148c.mo159n(g48Var, 7, gk4Var.f11330h);
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 8, z2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
