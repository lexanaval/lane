package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j73 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15806i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ u73 f15807j;

    public /* synthetic */ j73(u73 u73Var, byte b) {
        this.f15806i = b;
        this.f15807j = u73Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f15806i;
        dc9 dc9Var = dc9.f5870a;
        u73 u73Var = this.f15807j;
        switch (b) {
            case 0:
                x63 x63Var = u73Var.f35235g;
                x63Var.m11910j(null);
                x63Var.f39822x.clear();
                x63Var.f39811m = null;
                x63Var.f39819u = false;
                sa6 sa6Var = (sa6) x63Var.f39800b.f32186i.getValue();
                x63Var.m11903c(sa6Var.m9709c(), sa6Var.f32015i, true);
                u73Var.f35236h.m301e();
                vf6 vf6Var = u73Var.f35239k;
                if (!vf6Var.f37001h) {
                    vf6Var.m11016c();
                }
                u73Var.m10647w();
                break;
            case 1:
                u73Var.f35236h.m301e();
                u73Var.m10647w();
                break;
            default:
                u73Var.m10647w();
                break;
        }
        return dc9Var;
    }
}
