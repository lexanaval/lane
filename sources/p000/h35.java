package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h35 implements xp4, z35, tl1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12114i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f12115j;

    public /* synthetic */ h35(int i, w58 w58Var, Bundle bundle, Bundle bundle2) {
        this.f12114i = (byte) 1;
        this.f12115j = i;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        if (!r35Var.m9178p() || r35Var.f29903l.get(this.f12115j) == null) {
            return;
        }
        px7.m8567c();
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        byte b = this.f12114i;
        int i = this.f12115j;
        kh6 kh6Var = (kh6) obj;
        switch (b) {
            case 2:
                kh6Var.mo1058b0(i);
                break;
            case 3:
                kh6Var.mo1016C(i);
                break;
            case 4:
                kh6Var.mo1081n0(i);
                break;
            default:
                kh6Var.mo1031J0(i);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        ((zb6) obj).mo1459b(this.f12115j);
    }

    public /* synthetic */ h35(int i, byte b) {
        this.f12114i = b;
        this.f12115j = i;
    }
}
