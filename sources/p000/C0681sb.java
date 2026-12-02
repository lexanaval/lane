package p000;

/* JADX INFO: renamed from: sb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0681sb extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f32044m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0866xb f32045n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f32046o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f32047p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f32048q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0681sb(C0866xb c0866xb, String str, int i, int i2, nn1 nn1Var) {
        super(1, nn1Var);
        this.f32045n = c0866xb;
        this.f32046o = str;
        this.f32047p = i;
        this.f32048q = i2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((C0681sb) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new C0681sb(this.f32045n, this.f32046o, this.f32047p, this.f32048q, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f32044m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        tx9 tx9Var = this.f32045n.f40034a;
        this.f32044m = true;
        Object objM10459J = tx9Var.m10459J(this.f32047p, this.f32048q, this, this.f32046o);
        ap1 ap1Var = ap1.f1423i;
        return objM10459J == ap1Var ? ap1Var : objM10459J;
    }
}
