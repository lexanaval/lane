package p000;

/* JADX INFO: renamed from: af */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0016af extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public boolean f669m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f670n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f671o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ boolean f672p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0866xb f673q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0016af(C0866xb c0866xb, nn1 nn1Var) {
        super(4, nn1Var);
        this.f673q = c0866xb;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        C0016af c0016af = new C0016af(this.f673q, (nn1) obj4);
        c0016af.f670n = (String) obj;
        c0016af.f671o = iIntValue;
        c0016af.f672p = zBooleanValue;
        return c0016af.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f670n;
        int i = this.f671o;
        boolean z = this.f672p;
        boolean z2 = this.f669m;
        if (z2) {
            if (z2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f670n = null;
        this.f671o = i;
        this.f672p = z;
        this.f669m = true;
        Object objM12011c = C0866xb.m12011c(this.f673q, str, i, 0, z, this, 4);
        ap1 ap1Var = ap1.f1423i;
        return objM12011c == ap1Var ? ap1Var : objM12011c;
    }
}
