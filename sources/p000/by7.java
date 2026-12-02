package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class by7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f3451m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ zj7 f3452n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f3453o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by7(zj7 zj7Var, float f, nn1 nn1Var) {
        super(2, nn1Var);
        this.f3452n = zj7Var;
        this.f3453o = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        by7 by7Var = (by7) mo6u((nn1) obj2, (iy7) obj);
        dc9 dc9Var = dc9.f5870a;
        by7Var.mo7w(dc9Var);
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        by7 by7Var = new by7(this.f3452n, this.f3453o, nn1Var);
        by7Var.f3451m = obj;
        return by7Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        this.f3452n.f43474i = ((iy7) this.f3451m).mo4360a(this.f3453o);
        return dc9.f5870a;
    }
}
