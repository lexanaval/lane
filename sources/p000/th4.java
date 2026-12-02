package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class th4 {

    /* JADX INFO: renamed from: a */
    public final Object f33949a;

    /* JADX INFO: renamed from: b */
    public final uh4 f33950b;

    /* JADX INFO: renamed from: d */
    public int f33952d;

    /* JADX INFO: renamed from: e */
    public th4 f33953e;

    /* JADX INFO: renamed from: f */
    public boolean f33954f;

    /* JADX INFO: renamed from: c */
    public int f33951c = -1;

    /* JADX INFO: renamed from: g */
    public final ky5 f33955g = i15.m4847q(null);

    public th4(Object obj, uh4 uh4Var) {
        this.f33949a = obj;
        this.f33950b = uh4Var;
    }

    /* JADX INFO: renamed from: a */
    public final th4 m10305a() {
        if (this.f33954f) {
            vy3.m11159c("Pin should not be called on an already disposed item ");
        }
        if (this.f33952d == 0) {
            this.f33950b.f35670i.add(this);
            th4 th4Var = (th4) this.f33955g.getValue();
            if (th4Var != null) {
                th4Var.m10305a();
            } else {
                th4Var = null;
            }
            this.f33953e = th4Var;
        }
        this.f33952d++;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m10306b() {
        if (this.f33954f) {
            return;
        }
        if (this.f33952d <= 0) {
            vy3.m11159c("Release should only be called once");
        }
        int i = this.f33952d - 1;
        this.f33952d = i;
        if (i == 0) {
            this.f33950b.f35670i.remove(this);
            th4 th4Var = this.f33953e;
            if (th4Var != null) {
                th4Var.m10306b();
            }
            this.f33953e = null;
        }
    }
}
