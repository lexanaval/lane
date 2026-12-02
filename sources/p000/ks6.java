package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ks6 extends zo8 implements q83 {

    /* JADX INFO: renamed from: m */
    public boolean f18536m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f18537n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f18538o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ boolean f18539p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ String f18540q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ es6 f18541r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ wo6 f18542s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks6(wo6 wo6Var, nn1 nn1Var) {
        super(6, nn1Var);
        this.f18542s = wo6Var;
    }

    @Override // p000.q83
    /* JADX INFO: renamed from: s */
    public final Object mo1172s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ks6 ks6Var = new ks6(this.f18542s, (nn1) serializable);
        ks6Var.f18537n = (String) obj;
        ks6Var.f18538o = iIntValue;
        ks6Var.f18539p = zBooleanValue;
        ks6Var.f18540q = (String) obj4;
        ks6Var.f18541r = (es6) obj5;
        return ks6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f18537n;
        int i = this.f18538o;
        boolean z = this.f18539p;
        String str2 = this.f18540q;
        es6 es6Var = this.f18541r;
        boolean z2 = this.f18536m;
        if (z2) {
            if (z2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f18537n = null;
        this.f18540q = null;
        this.f18541r = null;
        this.f18538o = i;
        this.f18539p = z;
        this.f18536m = true;
        Object objM11625u = wo6.m11625u(this.f18542s, str, i, 20, z, str2, es6Var, this, 64);
        ap1 ap1Var = ap1.f1423i;
        return objM11625u == ap1Var ? ap1Var : objM11625u;
    }
}
