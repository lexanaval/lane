package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k51 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final k51 f17318a;
    private static final g48 descriptor;

    static {
        k51 k51Var = new k51();
        f17318a = k51Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.CachedPlaylistStreamsResponse", k51Var, 3);
        ps6Var.m8493l("playlistId", false);
        ps6Var.m8493l("streams", false);
        ps6Var.m8493l("ttlSeconds", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, m51.f20889d[1].getValue(), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = m51.f20889d;
        int i = 0;
        String strMo2668n = null;
        Map map = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                map = (Map) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), map);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new m51(i, strMo2668n, map, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        m51 m51Var = (m51) obj;
        m51Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = m51.f20889d;
        zi1VarMo148c.mo170y(g48Var, 0, m51Var.f20890a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), m51Var.f20891b);
        zi1VarMo148c.mo155j(g48Var, 2, m51Var.f20892c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
