package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kv8 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18617i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pv8 f18618j;

    public /* synthetic */ kv8(pv8 pv8Var, byte b) {
        this.f18617i = b;
        this.f18618j = pv8Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        xf8 xf8Var;
        byte b = this.f18617i;
        pv8 pv8Var = this.f18618j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                pv8Var.m8558w(false);
                pv8Var.m8559x(px8.f28111i);
                break;
            default:
                if (((uj7) obj) == null) {
                    ls8 ls8Var = pv8Var.f27968d.f8673a;
                    if (ls8Var != null && (xf8Var = ls8Var.f20341C) != null) {
                        xf8Var.mo895i(null);
                        ls8Var.f20341C = null;
                    }
                } else {
                    pv8Var.f27968d.m3230a();
                }
                break;
        }
        return dc9Var;
    }
}
