package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k26 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f17178m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ l26 f17179n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ s26 f17180o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f17181p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f17182q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26(l26 l26Var, s26 s26Var, long j, long j2, nn1 nn1Var) {
        super(1, nn1Var);
        this.f17179n = l26Var;
        this.f17180o = s26Var;
        this.f17181p = j;
        this.f17182q = j2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((k26) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new k26(this.f17179n, this.f17180o, this.f17181p, this.f17182q, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f17178m;
        if (!z) {
            yy4.m12769w(obj);
            this.f17178m = true;
            l26 l26Var = this.f17179n;
            l26Var.getClass();
            Object objM6507b = l26.m6507b(l26Var, this.f17180o, this.f17181p, this.f17182q, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM6507b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}
