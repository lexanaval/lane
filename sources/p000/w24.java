package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w24 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f38029m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ y24 f38030n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f38031o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f38032p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w24(y24 y24Var, long j, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38030n = y24Var;
        this.f38031o = j;
        this.f38032p = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((w24) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new w24(this.f38030n, this.f38031o, this.f38032p, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f38029m;
        if (!z) {
            yy4.m12769w(obj);
            this.f38029m = true;
            Object objM11865s = C0860x5.m11865s(300L, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM11865s == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        long j = this.f38031o;
        y24 y24Var = this.f38030n;
        if (y24Var.m12399a(j) && this.f38032p == y24Var.f41206p) {
            y24Var.m12406h(1);
        }
        return dc9.f5870a;
    }
}
