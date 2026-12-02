package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bz0 {

    /* JADX INFO: renamed from: a */
    public final ky5 f3458a = i15.m4847q(null);

    /* JADX INFO: renamed from: b */
    public final ky5 f3459b = i15.m4847q(Boolean.TRUE);

    /* JADX INFO: renamed from: a */
    public final boolean m1381a(w73 w73Var) {
        w73Var.getClass();
        return m1383c(true, w73Var);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1382b() {
        return ((az0) this.f3458a.getValue()) != null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1383c(boolean z, w73 w73Var) {
        if (m1382b()) {
            return false;
        }
        this.f3458a.setValue(new az0(z, w73Var));
        return true;
    }
}
