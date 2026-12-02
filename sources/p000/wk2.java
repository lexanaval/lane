package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wk2 {

    /* JADX INFO: renamed from: a */
    public final t07 f38860a;

    /* JADX INFO: renamed from: b */
    public final fh2 f38861b;

    /* JADX INFO: renamed from: c */
    public final j07 f38862c;

    /* JADX INFO: renamed from: d */
    public final boolean f38863d;

    /* JADX INFO: renamed from: e */
    public final uk5 f38864e;

    /* JADX INFO: renamed from: f */
    public final boolean f38865f;

    /* JADX INFO: renamed from: g */
    public final Object f38866g;

    public /* synthetic */ wk2(t07 t07Var, fh2 fh2Var, j07 j07Var, uk5 uk5Var, boolean z, int i) {
        this(t07Var, (i & 2) != 0 ? null : fh2Var, (i & 4) != 0 ? null : j07Var, (i & 8) == 0, (i & 16) != 0 ? null : uk5Var, (i & 32) != 0 ? false : z, null);
    }

    /* JADX INFO: renamed from: a */
    public static wk2 m11574a(wk2 wk2Var, Object obj, int i) {
        t07 t07Var = wk2Var.f38860a;
        fh2 fh2Var = wk2Var.f38861b;
        j07 j07Var = wk2Var.f38862c;
        boolean z = wk2Var.f38863d;
        uk5 uk5Var = (i & 16) != 0 ? wk2Var.f38864e : null;
        boolean z2 = (i & 32) != 0 ? wk2Var.f38865f : true;
        if ((i & 64) != 0) {
            obj = wk2Var.f38866g;
        }
        wk2Var.getClass();
        return new wk2(t07Var, fh2Var, j07Var, z, uk5Var, z2, obj);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11575b() {
        j07 j07Var;
        return (this.f38861b == null || (j07Var = this.f38862c) == null || j07Var.f15471e.isEmpty()) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk2)) {
            return false;
        }
        wk2 wk2Var = (wk2) obj;
        return z14.m12812k(this.f38860a, wk2Var.f38860a) && z14.m12812k(this.f38861b, wk2Var.f38861b) && z14.m12812k(this.f38862c, wk2Var.f38862c) && this.f38863d == wk2Var.f38863d && z14.m12812k(this.f38864e, wk2Var.f38864e) && this.f38865f == wk2Var.f38865f && z14.m12812k(this.f38866g, wk2Var.f38866g);
    }

    public final int hashCode() {
        t07 t07Var = this.f38860a;
        int iHashCode = (t07Var == null ? 0 : t07Var.hashCode()) * 31;
        fh2 fh2Var = this.f38861b;
        int iHashCode2 = (iHashCode + (fh2Var == null ? 0 : fh2Var.hashCode())) * 31;
        j07 j07Var = this.f38862c;
        int iM11683b = wv8.m11683b((iHashCode2 + (j07Var == null ? 0 : j07Var.hashCode())) * 31, 31, this.f38863d);
        uk5 uk5Var = this.f38864e;
        int iM11683b2 = wv8.m11683b((iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31, 31, this.f38865f);
        Object obj = this.f38866g;
        return iM11683b2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "EchoUiState(owner=" + this.f38860a + ", report=" + this.f38861b + ", soundtrack=" + this.f38862c + ", loaded=" + this.f38863d + ", error=" + this.f38864e + ", hasViewed=" + this.f38865f + ", viewingSession=" + this.f38866g + ")";
    }

    public wk2(t07 t07Var, fh2 fh2Var, j07 j07Var, boolean z, uk5 uk5Var, boolean z2, Object obj) {
        this.f38860a = t07Var;
        this.f38861b = fh2Var;
        this.f38862c = j07Var;
        this.f38863d = z;
        this.f38864e = uk5Var;
        this.f38865f = z2;
        this.f38866g = obj;
    }
}
