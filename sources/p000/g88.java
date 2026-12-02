package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g88 {

    /* JADX INFO: renamed from: a */
    public final ky5 f10712a;

    /* JADX INFO: renamed from: b */
    public final ky5 f10713b;

    /* JADX INFO: renamed from: c */
    public final ek3 f10714c;

    /* JADX INFO: renamed from: d */
    public final long f10715d;

    /* JADX INFO: renamed from: e */
    public long f10716e;

    /* JADX INFO: renamed from: f */
    public float f10717f;

    /* JADX INFO: renamed from: g */
    public float f10718g;

    /* JADX INFO: renamed from: h */
    public long f10719h;

    /* JADX INFO: renamed from: i */
    public long f10720i;

    /* JADX INFO: renamed from: j */
    public yi9 f10721j;

    public g88() {
        Boolean bool = Boolean.FALSE;
        this.f10712a = i15.m4847q(bool);
        this.f10713b = i15.m4847q(bool);
        this.f10714c = new ek3();
        this.f10715d = vb5.m10982b();
        this.f10716e = bc1.f2454h;
        this.f10717f = 1.0f;
        this.f10718g = 1.0f;
        this.f10719h = j79.f15875b;
        this.f10720i = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3970a() {
        return ((Boolean) this.f10713b.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3971b() {
        return ((Boolean) this.f10712a.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m3972c(boolean z) {
        ky5 ky5Var = this.f10712a;
        boolean zBooleanValue = ((Boolean) ky5Var.getValue()).booleanValue();
        ky5 ky5Var2 = this.f10713b;
        if (zBooleanValue && !z) {
            ky5Var2.setValue(Boolean.TRUE);
        } else if (z) {
            ky5Var2.setValue(Boolean.FALSE);
        }
        ky5Var.setValue(Boolean.valueOf(z));
    }
}
