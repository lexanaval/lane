package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ip2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f14995j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ tp2 f14996k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ks2 f14997l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip2(tp2 tp2Var, ks2 ks2Var, byte b) {
        super(1);
        this.f14995j = b;
        this.f14996k = tp2Var;
        this.f14997l = ks2Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        ev2 ev2Var;
        ev2 ev2Var2;
        byte b = this.f14995j;
        ks2 ks2Var = this.f14997l;
        ep2 ep2Var = ep2.f8161k;
        tp2 tp2Var = this.f14996k;
        ep2 ep2Var2 = ep2.f8160j;
        ep2 ep2Var3 = ep2.f8159i;
        switch (b) {
            case 0:
                w79 w79Var = (w79) obj;
                if (w79Var.mo10597c(ep2Var3, ep2Var2)) {
                    zs2 zs2Var = tp2Var.f34483a.f369a;
                    return (zs2Var == null || (ev2Var2 = zs2Var.f43856b) == null) ? op2.f26035b : ev2Var2;
                }
                if (!w79Var.mo10597c(ep2Var2, ep2Var)) {
                    return op2.f26035b;
                }
                zs2 zs2Var2 = ks2Var.f18531a.f369a;
                return (zs2Var2 == null || (ev2Var = zs2Var2.f43856b) == null) ? op2.f26035b : ev2Var;
            default:
                w79 w79Var2 = (w79) obj;
                if (w79Var2.mo10597c(ep2Var3, ep2Var2)) {
                    ex7 ex7Var = tp2Var.f34483a.f372d;
                    return ex7Var != null ? ex7Var.f8575c : op2.f26035b;
                }
                if (!w79Var2.mo10597c(ep2Var2, ep2Var)) {
                    return op2.f26035b;
                }
                ex7 ex7Var2 = ks2Var.f18531a.f372d;
                return ex7Var2 != null ? ex7Var2.f8575c : op2.f26035b;
        }
    }
}
