package p000;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h65 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12244i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n65 f12245j;

    public /* synthetic */ h65(n65 n65Var, byte b) {
        this.f12244i = b;
        this.f12245j = n65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f12244i;
        n65 n65Var = this.f12245j;
        switch (b) {
            case 0:
                yz1 yz1Var = n65Var.f23360w;
                if (yz1Var != null) {
                    yz1Var.f42539a.m7822l(n65Var.f23348k, false);
                    return;
                }
                return;
            case 1:
                synchronized (n65Var.f23338a) {
                    if (n65Var.f23362y) {
                        return;
                    }
                    final a68 a68VarM6311b1 = n65Var.f23357t.m6311b1();
                    if (!n65Var.f23340c.hasMessages(1) && j15.m5448d(a68VarM6311b1, n65Var.f23356s.f5994c)) {
                        oa1 oa1Var = n65Var.f23344g.f28501e;
                        ms3 ms3VarM7924w = oa1Var.m7924w();
                        for (int i = 0; i < ms3VarM7924w.size(); i++) {
                            final o55 o55Var = (o55) ms3VarM7924w.get(i);
                            oa1Var.m7909a0();
                            final boolean zM7894K = oa1Var.m7894K(o55Var, 16);
                            final boolean zM7894K2 = oa1Var.m7894K(o55Var, 17);
                            n65Var.m7427d(o55Var, new m65() { // from class: f65
                                @Override // p000.m65
                                /* JADX INFO: renamed from: d */
                                public final void mo2862d(n55 n55Var, int i2) {
                                    n55Var.mo2512m(i2, a68VarM6311b1, zM7894K, zM7894K2, o55Var.f24851c);
                                }
                            });
                        }
                        try {
                            n65Var.f23345h.f12312k.mo2512m(0, a68VarM6311b1, true, true, 0);
                        } catch (RemoteException e) {
                            C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        break;
                    }
                    n65Var.m7443v();
                    return;
                }
            default:
                n65Var.m7443v();
                return;
        }
    }
}
