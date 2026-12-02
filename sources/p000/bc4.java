package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bc4 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f2462m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ cc4 f2463n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f2464o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f2465p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f2466q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc4(cc4 cc4Var, String str, int i, String str2, nn1 nn1Var) {
        super(1, nn1Var);
        this.f2463n = cc4Var;
        this.f2464o = str;
        this.f2465p = i;
        this.f2466q = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((bc4) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new bc4(this.f2463n, this.f2464o, this.f2465p, this.f2466q, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f2462m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        tx9 tx9Var = this.f2463n.f4066a;
        String strM11686e = wv8.m11686e("Bearer ", this.f2466q);
        this.f2462m = true;
        Object objM10563u0 = tx9Var.m10563u0(this.f2465p, 50, this, this.f2464o, strM11686e);
        ap1 ap1Var = ap1.f1423i;
        return objM10563u0 == ap1Var ? ap1Var : objM10563u0;
    }
}
