package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rp1 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final rp1 f30912a;
    private static final g48 descriptor;

    static {
        rp1 rp1Var = new rp1();
        f30912a = rp1Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.CreatePlaylist", rp1Var, 6);
        ps6Var.m8493l("playlistImageUrl", true);
        ps6Var.m8493l("playlistName", true);
        ps6Var.m8493l("playlistDescription", true);
        ps6Var.m8493l("playlistTracks", true);
        ps6Var.m8493l("creatorLid", false);
        ps6Var.m8493l("allowCollaboratorInvites", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = tp1.f34475g;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, kf4VarArr[3].getValue(), hl8Var, ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = tp1.f34475g;
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        List list = null;
        String strMo2668n4 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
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
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new tp1(i, strMo2668n, strMo2668n2, strMo2668n3, list, strMo2668n4, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        tp1 tp1Var = (tp1) obj;
        tp1Var.getClass();
        List list = tp1Var.f34479d;
        String str = tp1Var.f34478c;
        String str2 = tp1Var.f34477b;
        String str3 = tp1Var.f34476a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = tp1.f34475g;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 0, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "")) {
            zi1VarMo148c.mo170y(g48Var, 1, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, "")) {
            zi1VarMo148c.mo170y(g48Var, 2, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
        }
        String str4 = tp1Var.f34480e;
        boolean z = tp1Var.f34481f;
        zi1VarMo148c.mo170y(g48Var, 4, str4);
        if (zi1VarMo148c.mo151f(g48Var) || !z) {
            zi1VarMo148c.mo159n(g48Var, 5, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
