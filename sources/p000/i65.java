package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i65 implements z83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13831i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ o55 f13832j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f13833k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ n65 f13834l;

    public i65(n65 n65Var, o55 o55Var, boolean z) {
        this.f13834l = n65Var;
        this.f13832j = o55Var;
        this.f13833k = z;
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        byte b = this.f13831i;
        n65 n65Var = this.f13834l;
        boolean z = this.f13833k;
        o55 o55Var = this.f13832j;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    byte b2 = 0;
                    boolean z2 = n65Var.f23357t.mo1079m0(16) && n65Var.f23357t.mo1074k() != null;
                    boolean z3 = n65Var.f23357t.mo1079m0(31) || n65Var.f23357t.mo1079m0(20);
                    o55 o55VarM7442u = n65Var.m7442u(o55Var);
                    wb6 wb6Var = new wb6();
                    wb6Var.f38472a.m11993a(1);
                    xb6 xb6VarM11452b = wb6Var.m11452b();
                    if (!z2) {
                        if (z3) {
                            n65Var.f23342e.getClass();
                            bs3 bs3VarM350s = AbstractC0021ak.m350s(new UnsupportedOperationException());
                            bs3VarM350s.mo2098a(new a93(bs3VarM350s, new i65(n65Var, o55VarM7442u, z, xb6VarM11452b), b2), new ExecutorC0060bj(n65Var, (byte) 4));
                        } else {
                            C0863x8.m11952a0("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    fh9.m3527b(n65Var.f23357t);
                    if (z) {
                        n65Var.m7439r(o55VarM7442u);
                    }
                }
                break;
            default:
                j15.m5438F(n65Var.f23357t, (p55) obj);
                fh9.m3527b(n65Var.f23357t);
                if (z) {
                    n65Var.m7439r(o55Var);
                }
                break;
        }
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        switch (this.f13831i) {
            case 0:
                C0863x8.m11927B("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    C0863x8.m11954b0("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    C0863x8.m11927B("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                n65 n65Var = this.f13834l;
                fh9.m3527b(n65Var.f23357t);
                if (this.f13833k) {
                    n65Var.m7439r(this.f13832j);
                }
                break;
        }
    }

    public i65(n65 n65Var, o55 o55Var, boolean z, xb6 xb6Var) {
        this.f13834l = n65Var;
        this.f13832j = o55Var;
        this.f13833k = z;
    }
}
