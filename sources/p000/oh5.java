package p000;

import com.skiy.lane.internal.C0103N;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oh5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25389i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ wh5 f25390j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f25391k;

    public /* synthetic */ oh5(wh5 wh5Var, long j, byte b) {
        this.f25389i = b;
        this.f25390j = wh5Var;
        this.f25391k = j;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f25389i;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f25391k;
        wh5 wh5Var = this.f25390j;
        switch (b) {
            case 0:
                mg8 mg8Var = wh5Var.f38753l;
                mg8 mg8Var2 = wh5Var.f38756o;
                mg8 mg8Var3 = wh5Var.f38754m;
                if (!((Boolean) mg8Var.getValue()).booleanValue() && ((Number) mg8Var3.getValue()).longValue() == j && ((Boolean) mg8Var2.getValue()).booleanValue() && wh5Var.f38763v.getValue() != rh5.f30496j) {
                    boolean zM8086a = wh5Var.f38766y.m8086a();
                    if (!((Boolean) mg8Var.getValue()).booleanValue() && ((Number) mg8Var3.getValue()).longValue() == j && ((Boolean) mg8Var2.getValue()).booleanValue()) {
                        if (!zM8086a) {
                            wh5Var.m11520e();
                        } else {
                            C0103N.f4874a.b15(wh5Var.m11518c());
                            mg8 mg8Var4 = wh5Var.f38752k;
                            Boolean bool = Boolean.TRUE;
                            mg8Var4.getClass();
                            mg8Var4.m7181m(null, bool);
                        }
                    }
                }
                break;
            case 1:
                long jM11518c = wh5Var.m11518c();
                if (j < 0) {
                    j = 0;
                }
                C0103N.f4874a.b17(jM11518c, j >= 0 ? j : 0L);
                break;
            default:
                if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue() && ((Number) wh5Var.f38754m.getValue()).longValue() == j) {
                    mg8 mg8Var5 = wh5Var.f38763v;
                    mg8Var5.getClass();
                    mg8Var5.m7181m(null, rh5.f30495i);
                    C0103N.f4874a.b04(wh5Var.m11518c(), 6, 1000L, 0L, "");
                    wh5Var.f38766y.m8087b();
                }
                break;
        }
        return dc9Var;
    }
}
