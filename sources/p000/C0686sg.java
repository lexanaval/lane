package p000;

/* JADX INFO: renamed from: sg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0686sg {

    /* JADX INFO: renamed from: a */
    public Object f32232a;

    /* JADX INFO: renamed from: b */
    public Object f32233b;

    /* JADX INFO: renamed from: c */
    public float f32234c = Float.NaN;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0723tg f32235d;

    public C0686sg(C0723tg c0723tg) {
        this.f32235d = c0723tg;
    }

    /* JADX INFO: renamed from: a */
    public final void m9784a(float f, float f2) {
        C0723tg c0723tg = this.f32235d;
        ky5 ky5Var = c0723tg.f33905c;
        gy5 gy5Var = c0723tg.f33908f;
        float fM4324h = gy5Var.m4324h();
        gy5Var.m4325i(f);
        c0723tg.f33909g.m4325i(f2);
        if (Float.isNaN(fM4324h)) {
            return;
        }
        boolean z = f >= fM4324h;
        if (gy5Var.m4324h() == c0723tg.m10299c().m4813f(ky5Var.getValue())) {
            Object objM4809b = c0723tg.m10299c().m4809b(gy5Var.m4324h() + (z ? 1.0f : -1.0f), z);
            if (objM4809b == null) {
                objM4809b = ky5Var.getValue();
            }
            if (z) {
                this.f32232a = ky5Var.getValue();
                this.f32233b = objM4809b;
            } else {
                this.f32232a = objM4809b;
                this.f32233b = ky5Var.getValue();
            }
        } else {
            Object objM4809b2 = c0723tg.m10299c().m4809b(gy5Var.m4324h(), false);
            if (objM4809b2 == null) {
                objM4809b2 = ky5Var.getValue();
            }
            Object objM4809b3 = c0723tg.m10299c().m4809b(gy5Var.m4324h(), true);
            if (objM4809b3 == null) {
                objM4809b3 = ky5Var.getValue();
            }
            this.f32232a = objM4809b2;
            this.f32233b = objM4809b3;
        }
        i02 i02VarM10299c = c0723tg.m10299c();
        Object obj = this.f32232a;
        obj.getClass();
        float fM4813f = i02VarM10299c.m4813f(obj);
        i02 i02VarM10299c2 = c0723tg.m10299c();
        Object obj2 = this.f32233b;
        obj2.getClass();
        this.f32234c = Math.abs(fM4813f - i02VarM10299c2.m4813f(obj2));
        if (Math.abs(gy5Var.m4324h() - c0723tg.m10299c().m4813f(ky5Var.getValue())) >= this.f32234c / 2.0f) {
            Object value = z ? this.f32233b : this.f32232a;
            if (value == null) {
                value = ky5Var.getValue();
            }
            if (((Boolean) c0723tg.f33903a.mo37c(value)).booleanValue()) {
                ky5Var.setValue(value);
            }
        }
    }
}
