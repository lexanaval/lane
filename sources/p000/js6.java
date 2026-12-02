package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class js6 extends zo8 implements q83 {

    /* JADX INFO: renamed from: m */
    public boolean f16738m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f16739n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f16740o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ int f16741p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ String f16742q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ es6 f16743r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ wo6 f16744s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js6(wo6 wo6Var, nn1 nn1Var) {
        super(6, nn1Var);
        this.f16744s = wo6Var;
    }

    @Override // p000.q83
    /* JADX INFO: renamed from: s */
    public final Object mo1172s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        js6 js6Var = new js6(this.f16744s, (nn1) serializable);
        js6Var.f16739n = (String) obj;
        js6Var.f16740o = iIntValue;
        js6Var.f16741p = iIntValue2;
        js6Var.f16742q = (String) obj4;
        js6Var.f16743r = (es6) obj5;
        return js6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f16739n;
        int i = this.f16740o;
        int i2 = this.f16741p;
        String str2 = this.f16742q;
        es6 es6Var = this.f16743r;
        boolean z = this.f16738m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f16739n = null;
        this.f16742q = null;
        this.f16743r = null;
        this.f16740o = i;
        this.f16741p = i2;
        this.f16738m = true;
        Object objM11625u = wo6.m11625u(this.f16744s, str, i, i2, false, str2, es6Var, this, 8);
        ap1 ap1Var = ap1.f1423i;
        return objM11625u == ap1Var ? ap1Var : objM11625u;
    }
}
