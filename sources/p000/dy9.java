package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dy9 implements ki0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ic3 f6907a;

    public dy9(ic3 ic3Var) {
        this.f6907a = ic3Var;
    }

    @Override // p000.ki0
    /* JADX INFO: renamed from: a */
    public final void mo2625a(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        gz9 gz9Var = this.f6907a.f14280m;
        gz9Var.sendMessage(gz9Var.obtainMessage(1, boolValueOf));
    }
}
