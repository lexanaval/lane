package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tr6 {
    public static final sr6 Companion = new sr6();

    /* JADX INFO: renamed from: a */
    public final String f34575a;

    /* JADX INFO: renamed from: b */
    public final String f34576b;

    /* JADX INFO: renamed from: c */
    public final Long f34577c;

    /* JADX INFO: renamed from: d */
    public final Integer f34578d;

    public /* synthetic */ tr6(int i, String str, String str2, Long l, Integer num) {
        if ((i & 1) == 0) {
            this.f34575a = null;
        } else {
            this.f34575a = str;
        }
        if ((i & 2) == 0) {
            this.f34576b = null;
        } else {
            this.f34576b = str2;
        }
        if ((i & 4) == 0) {
            this.f34577c = null;
        } else {
            this.f34577c = l;
        }
        if ((i & 8) == 0) {
            this.f34578d = null;
        } else {
            this.f34578d = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr6)) {
            return false;
        }
        tr6 tr6Var = (tr6) obj;
        return z14.m12812k(this.f34575a, tr6Var.f34575a) && z14.m12812k(this.f34576b, tr6Var.f34576b) && z14.m12812k(this.f34577c, tr6Var.f34577c) && z14.m12812k(this.f34578d, tr6Var.f34578d);
    }

    public final int hashCode() {
        String str = this.f34575a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34576b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f34577c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.f34578d;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistTrackEditsApiError(code=", this.f34575a, ", message=", this.f34576b, ", currentVersion=");
        sbM7228p.append(this.f34577c);
        sbM7228p.append(", operationIndex=");
        sbM7228p.append(this.f34578d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public tr6() {
        this.f34575a = null;
        this.f34576b = null;
        this.f34577c = null;
        this.f34578d = null;
    }
}
