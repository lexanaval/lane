package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p85 extends kz8 {

    /* JADX INFO: renamed from: e */
    public final kz8 f26946e;

    /* JADX INFO: renamed from: f */
    public final es3 f26947f;

    /* JADX INFO: renamed from: g */
    public final es3 f26948g;

    public p85(kz8 kz8Var, es3 es3Var, es3 es3Var2) {
        this.f26946e = kz8Var;
        this.f26947f = es3Var;
        this.f26948g = es3Var2;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: a */
    public final int mo5384a(boolean z) {
        return this.f26946e.mo5384a(z);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: b */
    public final int mo4333b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        kz8 kz8Var = this.f26946e;
        return (!z || (obj2 = ((el7) this.f26948g).f7956p.get(obj)) == null) ? kz8Var.mo4333b(obj) : kz8Var.mo4333b(obj2);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: c */
    public final int mo5385c(boolean z) {
        return this.f26946e.mo5385c(z);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: d */
    public final int mo5386d(int i, int i2, boolean z) {
        return this.f26946e.mo5386d(i, i2, z);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: e */
    public final hz8 mo5387e(int i, hz8 hz8Var, boolean z) {
        String str;
        String str2;
        this.f26946e.mo5387e(i, hz8Var, z);
        if (z) {
            Object obj = hz8Var.f13552a;
            es3 es3Var = this.f26948g;
            if (obj != null && (str2 = (String) es3Var.get(obj)) != null) {
                hz8Var.f13552a = str2;
            }
            Object obj2 = hz8Var.f13553b;
            if (obj2 != null && (str = (String) es3Var.get(obj2)) != null) {
                hz8Var.f13553b = str;
            }
        }
        return hz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: g */
    public final int mo4334g() {
        return this.f26946e.mo4334g();
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: h */
    public final int mo5388h(int i, int i2, boolean z) {
        return this.f26946e.mo5388h(i, i2, z);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: i */
    public final Object mo4335i(int i) {
        Object objMo4335i = this.f26946e.mo4335i(i);
        String str = (String) this.f26948g.get(objMo4335i);
        return str == null ? objMo4335i : str;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: j */
    public final jz8 mo5389j(int i, jz8 jz8Var) {
        String str;
        this.f26946e.mo5389j(i, jz8Var);
        Object obj = jz8Var.f17077a;
        if (obj != null && (str = (String) this.f26947f.get(obj)) != null) {
            jz8Var.f17077a = str;
        }
        return jz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: k */
    public final int mo4336k() {
        return this.f26946e.mo4336k();
    }
}
