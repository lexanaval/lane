package p000;

import com.skiy.lane.player.NativeLaneMediaSessionService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b55 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2108i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f2109j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2110k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2111l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f2112m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f2113n;

    public /* synthetic */ b55(g55 g55Var, q55 q55Var, b0a b0aVar, boolean z, c61 c61Var) {
        this.f2110k = g55Var;
        this.f2111l = q55Var;
        this.f2112m = b0aVar;
        this.f2109j = z;
        this.f2113n = c61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f2108i;
        Object obj = this.f2113n;
        Object obj2 = this.f2112m;
        Object obj3 = this.f2111l;
        Object obj4 = this.f2110k;
        switch (b) {
            case 0:
                c61 c61Var = (c61) obj;
                try {
                    ((g55) obj4).m3938f((q55) obj3, (b0a) obj2, this.f2109j);
                    c61Var.f3755d = true;
                    e61 e61Var = c61Var.f3753b;
                    if (e61Var == null || !e61Var.f7185j.m10000j(null)) {
                        return;
                    }
                    c61Var.f3752a = null;
                    c61Var.f3753b = null;
                    c61Var.f3754c = null;
                    return;
                } catch (IllegalStateException e) {
                    c61Var.f3755d = true;
                    e61 e61Var2 = c61Var.f3753b;
                    if (e61Var2 == null || !e61Var2.f7185j.m10001k(e)) {
                        return;
                    }
                    c61Var.f3752a = null;
                    c61Var.f3753b = null;
                    c61Var.f3754c = null;
                    return;
                }
            default:
                n75 n75Var = (n75) obj4;
                xp3 xp3Var = (xp3) obj3;
                i75 i75Var = (i75) obj2;
                nk1 nk1Var = (nk1) obj;
                boolean z = this.f2109j;
                n75Var.f23388f.remove(xp3Var);
                try {
                    try {
                        o75 o75Var = (o75) n75Var.f23386d.get();
                        if (o75Var != null) {
                            int i = nk1Var.f23975a;
                            int i2 = nk1Var.f23976b;
                            o55 o55Var = new o55(i75Var, i, i2, z, new j85(xp3Var, i2), nk1Var.f23979e);
                            q55 q55Var = ((NativeLaneMediaSessionService) o75Var).f4883x;
                            if (q55Var != null) {
                                o75Var.m7815a(q55Var);
                                q55Var.f28379a.f23344g.m8684k(xp3Var, o55Var);
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        C0863x8.m11954b0("MSessionService", "Failed to add a session to session service", e2);
                    }
                    s05.m9514m(xp3Var);
                    return;
                } catch (Throwable th) {
                    s05.m9514m(xp3Var);
                    throw th;
                }
        }
    }

    public /* synthetic */ b55(n75 n75Var, xp3 xp3Var, i75 i75Var, nk1 nk1Var, boolean z) {
        this.f2110k = n75Var;
        this.f2111l = xp3Var;
        this.f2112m = i75Var;
        this.f2113n = nk1Var;
        this.f2109j = z;
    }
}
