package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c49 {
    public static final b49 Companion = new b49();

    /* JADX INFO: renamed from: a */
    public final String f3705a;

    /* JADX INFO: renamed from: b */
    public final y56 f3706b;

    public /* synthetic */ c49(int i, String str, y56 y56Var) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, a49.f155a.mo24e());
            throw null;
        }
        this.f3705a = str;
        if ((i & 2) == 0) {
            this.f3706b = null;
        } else {
            this.f3706b = y56Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c49)) {
            return false;
        }
        c49 c49Var = (c49) obj;
        return z14.m12812k(this.f3705a, c49Var.f3705a) && z14.m12812k(this.f3706b, c49Var.f3706b);
    }

    public final int hashCode() {
        int iHashCode = this.f3705a.hashCode() * 31;
        y56 y56Var = this.f3706b;
        return iHashCode + (y56Var == null ? 0 : y56Var.hashCode());
    }

    public final String toString() {
        return "TrackListenRequest(token=" + this.f3705a + ", checkpoint=" + this.f3706b + ")";
    }

    public c49(String str, y56 y56Var) {
        str.getClass();
        this.f3705a = str;
        this.f3706b = y56Var;
    }

    public /* synthetic */ c49(String str) {
        this(str, null);
    }
}
