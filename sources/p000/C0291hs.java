package p000;

/* JADX INFO: renamed from: hs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0291hs extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f13266j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0364js f13267k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0291hs(C0364js c0364js, byte b) {
        super(1);
        this.f13266j = b;
        this.f13267k = c0364js;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f13266j;
        dc9 dc9Var = dc9.f5870a;
        C0364js c0364js = this.f13267k;
        switch (b) {
            case 0:
                l36 l36Var = c0364js.f16718A;
                l36Var.getClass();
                long j = c0364js.f16720C;
                mx0 mx0Var = c0364js.f16726y.f18523b;
                int i = l36Var.f19043i;
                k36.m5997i((k36) obj, l36Var, mx0Var.mo5889a((((long) l36Var.f19044j) & 4294967295L) | (((long) i) << 32), j, ce4.f4130i));
                break;
            default:
                l36 l36Var2 = c0364js.f16727z;
                l36Var2.getClass();
                long j2 = c0364js.f16719B;
                mx0 mx0Var2 = c0364js.f16726y.f18523b;
                int i2 = l36Var2.f19043i;
                k36.m5997i((k36) obj, l36Var2, mx0Var2.mo5889a((((long) l36Var2.f19044j) & 4294967295L) | (((long) i2) << 32), j2, ce4.f4130i));
                break;
        }
        return dc9Var;
    }
}
