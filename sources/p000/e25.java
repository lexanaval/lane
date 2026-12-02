package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e25 extends dc1 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ p75 f7052n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e25(p75 p75Var) {
        super(p75Var);
        this.f7052n = p75Var;
    }

    @Override // p000.dc1
    /* JADX INFO: renamed from: n */
    public final i75 mo2317n() {
        p75 p75Var = this.f7052n;
        c25 c25Var = p75Var.f26912n;
        if (c25Var == null) {
            fr2.m3619r("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            return null;
        }
        if (c25Var != p75Var.f26909k) {
            return c25Var.f3567d;
        }
        d25 d25Var = (d25) this.f5823i;
        d25Var.getClass();
        return new i75(d25Var.getCurrentBrowserInfo());
    }
}
