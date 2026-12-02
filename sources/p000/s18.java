package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s18 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f31433m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f31434n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f31435o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ v18 f31436p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ b89 f31437q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f31438r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s18(Object obj, Object obj2, v18 v18Var, b89 b89Var, float f, nn1 nn1Var) {
        super(1, nn1Var);
        this.f31434n = obj;
        this.f31435o = obj2;
        this.f31436p = v18Var;
        this.f31437q = b89Var;
        this.f31438r = f;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((s18) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new s18(this.f31434n, this.f31435o, this.f31436p, this.f31437q, this.f31438r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f31433m;
        if (!z) {
            yy4.m12769w(obj);
            r18 r18Var = new r18(this.f31434n, this.f31435o, this.f31436p, this.f31437q, this.f31438r, null);
            this.f31433m = true;
            Object objM5370t = iz1.m5370t(r18Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM5370t == ap1Var) {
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
