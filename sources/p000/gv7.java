package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gv7 implements yl7 {

    /* JADX INFO: renamed from: i */
    public qw7 f11849i;

    /* JADX INFO: renamed from: j */
    public lv7 f11850j;

    /* JADX INFO: renamed from: k */
    public String f11851k;

    /* JADX INFO: renamed from: l */
    public Object f11852l;

    /* JADX INFO: renamed from: m */
    public Object[] f11853m;

    /* JADX INFO: renamed from: n */
    public kv7 f11854n;

    /* JADX INFO: renamed from: o */
    public final zj5 f11855o = new zj5(this, 27);

    public gv7(qw7 qw7Var, lv7 lv7Var, String str, Object obj, Object[] objArr) {
        this.f11849i = qw7Var;
        this.f11850j = lv7Var;
        this.f11851k = str;
        this.f11852l = obj;
        this.f11853m = objArr;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: a */
    public final void mo1110a() {
        kv7 kv7Var = this.f11854n;
        if (kv7Var != null) {
            ((j05) kv7Var).m5399D();
        }
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: b */
    public final void mo1111b() {
        kv7 kv7Var = this.f11854n;
        if (kv7Var != null) {
            ((j05) kv7Var).m5399D();
        }
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: c */
    public final void mo1112c() {
        m4305d();
    }

    /* JADX INFO: renamed from: d */
    public final void m4305d() {
        String strM1994A;
        lv7 lv7Var = this.f11850j;
        kv7 kv7Var = this.f11854n;
        if (kv7Var != null) {
            b85.m950t(kv7Var, ") is not null", "entry(");
            return;
        }
        if (lv7Var != null) {
            zj5 zj5Var = this.f11855o;
            Object objMo240b = zj5Var.mo240b();
            if (objMo240b == null || lv7Var.mo206c(objMo240b)) {
                this.f11854n = lv7Var.mo205a(zj5Var, this.f11851k);
                return;
            }
            if (objMo240b instanceof xd8) {
                xd8 xd8Var = (xd8) objMo240b;
                if (xd8Var.mo4323d() == ko3.f18341A || xd8Var.mo4323d() == fv7.f10100e0 || xd8Var.mo4323d() == fv7.f10092W) {
                    strM1994A = "MutableState containing " + xd8Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strM1994A = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strM1994A = cp4.m1994A(objMo240b);
            }
            throw new IllegalArgumentException(strM1994A);
        }
    }
}
