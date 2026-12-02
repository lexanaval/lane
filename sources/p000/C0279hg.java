package p000;

/* JADX INFO: renamed from: hg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0279hg extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public boolean f12734m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ C0686sg f12735n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ i02 f12736o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f12737p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0723tg f12738q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ev2 f12739r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0279hg(C0723tg c0723tg, ev2 ev2Var, nn1 nn1Var) {
        super(4, nn1Var);
        this.f12738q = c0723tg;
        this.f12739r = ev2Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        C0279hg c0279hg = new C0279hg(this.f12738q, this.f12739r, (nn1) obj4);
        c0279hg.f12735n = (C0686sg) obj;
        c0279hg.f12736o = (i02) obj2;
        c0279hg.f12737p = obj3;
        return c0279hg.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f12734m;
        if (!z) {
            yy4.m12769w(obj);
            C0686sg c0686sg = this.f12735n;
            i02 i02Var = this.f12736o;
            Object obj2 = this.f12737p;
            C0723tg c0723tg = this.f12738q;
            float fM4324h = c0723tg.f33909g.m4324h();
            this.f12735n = null;
            this.f12736o = null;
            this.f12734m = true;
            Object objM4766X = hz0.m4766X(c0723tg, fM4324h, c0686sg, i02Var, obj2, this.f12739r, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM4766X == ap1Var) {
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
