package p000;

import java.util.List;

/* JADX INFO: renamed from: we */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0832we implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0832we f38602a;
    private static final g48 descriptor;

    static {
        C0832we c0832we = new C0832we();
        f38602a = c0832we;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AlbumTrackPage", c0832we, 5);
        ps6Var.m8493l("items", false);
        ps6Var.m8493l("totalItems", false);
        ps6Var.m8493l("page", false);
        ps6Var.m8493l("pageSize", false);
        ps6Var.m8493l("totalPages", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        v04 v04Var = v04.f36362a;
        return new a74[]{C0906ye.f41725f[0].getValue(), ru4.f31152a, v04Var, v04Var, v04Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0906ye.f41725f;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        List list = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0906ye(i, list, jMo2657D, iMo2673s, iMo2673s2, iMo2673s3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0906ye c0906ye = (C0906ye) obj;
        c0906ye.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) C0906ye.f41725f[0].getValue(), c0906ye.f41726a);
        zi1VarMo148c.mo155j(g48Var, 1, c0906ye.f41727b);
        zi1VarMo148c.mo169x(2, c0906ye.f41728c, g48Var);
        zi1VarMo148c.mo169x(3, c0906ye.f41729d, g48Var);
        zi1VarMo148c.mo169x(4, c0906ye.f41730e, g48Var);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
