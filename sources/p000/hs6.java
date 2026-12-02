package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hs6 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13278i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ms6 f13279j;

    public /* synthetic */ hs6(ms6 ms6Var, byte b) {
        this.f13278i = b;
        this.f13279j = ms6Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f13278i;
        es6 es6Var = null;
        dc9 dc9Var = dc9.f5870a;
        ms6 ms6Var = this.f13279j;
        switch (b) {
            case 0:
                fr6 fr6Var = ms6Var.f22710c;
                fr6Var.m3626a();
                fr6Var.m3627b();
                fr6Var.m3628c();
                String str = fr6Var.f9885p;
                String str2 = fr6Var.f9886q;
                xf8 xf8Var = fr6Var.f9862F;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                fr6Var.f9862F = null;
                fr6Var.f9881l.m7181m(null, new fs6(es6Var, 268435455));
                if (str != null) {
                    fr6Var.m3633h(str, str2, true);
                }
                ms6Var.f22713f.m2937e();
                ms6Var.f22711d.m11084g(null, co2.f4694i, true);
                break;
            case 1:
                fs6 fs6Var = (fs6) obj;
                ms6Var.f22713f.m2939g(fs6Var.f9923a, ms6Var.f22715h, fs6Var.f9922B);
                ms6Var.m7328w(fs6Var);
                break;
            default:
                ((Number) obj).longValue();
                ei6 ei6Var = ms6Var.f22713f;
                ei6Var.m2937e();
                ei6Var.f7778n = true;
                ei6Var.f7779o = null;
                ei6Var.m2935b();
                ei6Var.m2938f();
                break;
        }
        return dc9Var;
    }
}
