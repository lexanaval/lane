package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zq6 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f43766m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ int f43767n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f43768o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ fr6 f43769p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f43770q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ zj6 f43771r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq6(fr6 fr6Var, String str, zj6 zj6Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f43769p = fr6Var;
        this.f43770q = str;
        this.f43771r = zj6Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = this.f43770q;
        zj6 zj6Var = this.f43771r;
        zq6 zq6Var = new zq6(this.f43769p, str, zj6Var, (nn1) obj3);
        zq6Var.f43767n = iIntValue;
        zq6Var.f43768o = iIntValue2;
        return zq6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i = this.f43767n;
        int i2 = this.f43768o;
        boolean z = this.f43766m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        q83 q83Var = this.f43769p.f9880k;
        Integer num = new Integer(i);
        Integer num2 = new Integer(i2);
        zj6 zj6Var = this.f43771r;
        String str = zj6Var.f43470g;
        es6 es6Var = zj6Var.f43472i;
        this.f43767n = i;
        this.f43768o = i2;
        this.f43766m = true;
        Object objMo1172s = q83Var.mo1172s(this.f43770q, num, num2, str, es6Var, this);
        ap1 ap1Var = ap1.f1423i;
        return objMo1172s == ap1Var ? ap1Var : objMo1172s;
    }
}
