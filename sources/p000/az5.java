package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class az5 implements ge7, cu6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f1877a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1878b;

    public /* synthetic */ az5(Object obj, byte b) {
        this.f1877a = b;
        this.f1878b = obj;
    }

    @Override // p000.cu6
    /* JADX INFO: renamed from: c */
    public final Object mo716c(String str, y73 y73Var, pn1 pn1Var) {
        byte b = this.f1877a;
        Object obj = this.f1878b;
        switch (b) {
            case 0:
                return ((ez5) obj).mo716c(str, y73Var, pn1Var);
            default:
                return ((ju6) obj).mo716c(str, y73Var, pn1Var);
        }
    }

    @Override // p000.ge7
    /* JADX INFO: renamed from: d */
    public final ku7 mo717d() {
        byte b = this.f1877a;
        Object obj = this.f1878b;
        switch (b) {
            case 0:
                return ((ez5) obj).f8624b;
            default:
                return ((ju6) obj).f16794b;
        }
    }
}
