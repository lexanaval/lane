package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xe4 {

    /* JADX INFO: renamed from: a */
    public final te4 f40183a;

    /* JADX INFO: renamed from: b */
    public boolean f40184b;

    /* JADX INFO: renamed from: c */
    public boolean f40185c;

    /* JADX INFO: renamed from: e */
    public boolean f40187e;

    /* JADX INFO: renamed from: f */
    public boolean f40188f;

    /* JADX INFO: renamed from: g */
    public boolean f40189g;

    /* JADX INFO: renamed from: h */
    public int f40190h;

    /* JADX INFO: renamed from: i */
    public int f40191i;

    /* JADX INFO: renamed from: j */
    public boolean f40192j;

    /* JADX INFO: renamed from: k */
    public boolean f40193k;

    /* JADX INFO: renamed from: l */
    public int f40194l;

    /* JADX INFO: renamed from: m */
    public boolean f40195m;

    /* JADX INFO: renamed from: n */
    public boolean f40196n;

    /* JADX INFO: renamed from: o */
    public int f40197o;

    /* JADX INFO: renamed from: q */
    public ev4 f40199q;

    /* JADX INFO: renamed from: d */
    public pe4 f40186d = pe4.f27191m;

    /* JADX INFO: renamed from: p */
    public final r15 f40198p = new r15(this);

    public xe4(te4 te4Var) {
        this.f40183a = te4Var;
    }

    /* JADX INFO: renamed from: a */
    public final im5 m12100a() {
        return (im5) this.f40183a.f33828N.f13142e;
    }

    /* JADX INFO: renamed from: b */
    public final void m12101b() {
        pe4 pe4Var = this.f40183a.f33829O.f40186d;
        pe4 pe4Var2 = pe4.f27189k;
        pe4 pe4Var3 = pe4.f27190l;
        if (pe4Var == pe4Var2 || pe4Var == pe4Var3) {
            if (this.f40198p.f29739J) {
                m12106g(true);
            } else {
                m12105f(true);
            }
        }
        if (pe4Var == pe4Var3) {
            ev4 ev4Var = this.f40199q;
            if (ev4Var == null || !ev4Var.f8447D) {
                m12107h(true);
            } else {
                m12108i(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12102c(long j) {
        ev4 ev4Var = this.f40199q;
        if (ev4Var != null) {
            xe4 xe4Var = ev4Var.f8455n;
            xe4Var.f40186d = pe4.f27188j;
            te4 te4Var = xe4Var.f40183a;
            xe4Var.f40187e = false;
            ev4Var.f8451H = j;
            bw5 snapshotObserver = we4.m11489a(te4Var).getSnapshotObserver();
            snapshotObserver.f3348a.m4495d(ev4Var.f8452I, snapshotObserver.f3349b, te4Var);
            xe4Var.f40188f = true;
            xe4Var.f40189g = true;
            boolean zM5465u = j15.m5465u(te4Var);
            r15 r15Var = xe4Var.f40198p;
            if (zM5465u) {
                r15Var.f29734E = true;
                r15Var.f29735F = true;
            } else {
                r15Var.f29733D = true;
            }
            xe4Var.f40186d = pe4.f27191m;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12103d(int i) {
        int i2 = this.f40194l;
        this.f40194l = i;
        if ((i2 == 0) != (i == 0)) {
            te4 te4VarM10252u = this.f40183a.m10252u();
            xe4 xe4Var = te4VarM10252u != null ? te4VarM10252u.f33829O : null;
            if (xe4Var != null) {
                int i3 = xe4Var.f40194l;
                if (i == 0) {
                    xe4Var.m12103d(i3 - 1);
                } else {
                    xe4Var.m12103d(i3 + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12104e(int i) {
        int i2 = this.f40197o;
        this.f40197o = i;
        if ((i2 == 0) != (i == 0)) {
            te4 te4VarM10252u = this.f40183a.m10252u();
            xe4 xe4Var = te4VarM10252u != null ? te4VarM10252u.f33829O : null;
            if (xe4Var != null) {
                int i3 = xe4Var.f40197o;
                if (i == 0) {
                    xe4Var.m12104e(i3 - 1);
                } else {
                    xe4Var.m12104e(i3 + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12105f(boolean z) {
        if (this.f40193k != z) {
            this.f40193k = z;
            boolean z2 = this.f40192j;
            if (z) {
                if (z2) {
                    return;
                }
                m12103d(this.f40194l + 1);
            } else {
                if (z2) {
                    return;
                }
                m12103d(this.f40194l - 1);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12106g(boolean z) {
        if (this.f40192j != z) {
            this.f40192j = z;
            boolean z2 = this.f40193k;
            if (z) {
                if (z2) {
                    return;
                }
                m12103d(this.f40194l + 1);
            } else {
                if (z2) {
                    return;
                }
                m12103d(this.f40194l - 1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12107h(boolean z) {
        if (this.f40196n != z) {
            this.f40196n = z;
            boolean z2 = this.f40195m;
            if (z) {
                if (z2) {
                    return;
                }
                m12104e(this.f40197o + 1);
            } else {
                if (z2) {
                    return;
                }
                m12104e(this.f40197o - 1);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12108i(boolean z) {
        if (this.f40195m != z) {
            this.f40195m = z;
            boolean z2 = this.f40196n;
            if (z) {
                if (z2) {
                    return;
                }
                m12104e(this.f40197o + 1);
            } else {
                if (z2) {
                    return;
                }
                m12104e(this.f40197o - 1);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12109j() {
        r15 r15Var = this.f40198p;
        xe4 xe4Var = r15Var.f29751n;
        Object obj = r15Var.f29730A;
        te4 te4Var = this.f40183a;
        if ((obj != null || xe4Var.m12100a().mo31y() != null) && r15Var.f29763z) {
            r15Var.f29763z = false;
            r15Var.f29730A = xe4Var.m12100a().mo31y();
            te4 te4VarM10252u = te4Var.m10252u();
            if (te4VarM10252u != null) {
                te4.m10200Y(te4VarM10252u, false, 7);
            }
        }
        ev4 ev4Var = this.f40199q;
        if (ev4Var != null) {
            xe4 xe4Var2 = ev4Var.f8455n;
            if (ev4Var.f8450G == null) {
                zu4 zu4VarMo5173h1 = xe4Var2.m12100a().mo5173h1();
                zu4VarMo5173h1.getClass();
                if (zu4VarMo5173h1.f43945C.mo31y() == null) {
                    return;
                }
            }
            if (ev4Var.f8449F) {
                ev4Var.f8449F = false;
                zu4 zu4VarMo5173h2 = xe4Var2.m12100a().mo5173h1();
                zu4VarMo5173h2.getClass();
                ev4Var.f8450G = zu4VarMo5173h2.f43945C.mo31y();
                if (j15.m5465u(te4Var)) {
                    te4 te4VarM10252u2 = te4Var.m10252u();
                    if (te4VarM10252u2 != null) {
                        te4.m10200Y(te4VarM10252u2, false, 7);
                        return;
                    }
                    return;
                }
                te4 te4VarM10252u3 = te4Var.m10252u();
                if (te4VarM10252u3 != null) {
                    te4.m10199W(te4VarM10252u3, false, 7);
                }
            }
        }
    }
}
