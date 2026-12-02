package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class so7 extends zo8 implements q83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Boolean f32639m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ t07 f32640n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ C0702sw f32641o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ String f32642p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ boolean f32643q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ id0 f32644r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0552ov f32645s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f32646t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so7(id0 id0Var, C0552ov c0552ov, String str, nn1 nn1Var) {
        super(6, nn1Var);
        this.f32644r = id0Var;
        this.f32645s = c0552ov;
        this.f32646t = str;
    }

    @Override // p000.q83
    /* JADX INFO: renamed from: s */
    public final Object mo1172s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        C0552ov c0552ov = this.f32645s;
        String str = this.f32646t;
        so7 so7Var = new so7(this.f32644r, c0552ov, str, (nn1) serializable);
        so7Var.f32639m = (Boolean) obj;
        so7Var.f32640n = (t07) obj2;
        so7Var.f32641o = (C0702sw) obj3;
        so7Var.f32642p = (String) obj4;
        so7Var.f32643q = zBooleanValue;
        return so7Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Boolean bool = this.f32639m;
        t07 t07Var = this.f32640n;
        C0702sw c0702sw = this.f32641o;
        String str = this.f32642p;
        boolean z = this.f32643q;
        yy4.m12769w(obj);
        Boolean bool2 = Boolean.TRUE;
        if (!z14.m12812k(bool, bool2) || t07Var == null || this.f32644r.f14301A || str == null || z || z14.m12812k(c0702sw.f32949a, Boolean.FALSE)) {
            return null;
        }
        if (this.f32645s == null && !z14.m12812k(c0702sw.f32949a, bool2)) {
            return null;
        }
        return new np7(t07Var.f33185b, t07Var.f33186c, t07Var.f33184a, str, this.f32646t);
    }
}
