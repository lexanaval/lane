package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t39 {

    /* JADX INFO: renamed from: a */
    public final String f33310a;

    /* JADX INFO: renamed from: b */
    public final j39 f33311b;

    /* JADX INFO: renamed from: c */
    public final String f33312c;

    static {
        i39 i39Var = j39.Companion;
    }

    public t39(String str, j39 j39Var, String str2) {
        j39Var.getClass();
        str2.getClass();
        this.f33310a = str;
        this.f33311b = j39Var;
        this.f33312c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t39)) {
            return false;
        }
        t39 t39Var = (t39) obj;
        return this.f33310a.equals(t39Var.f33310a) && z14.m12812k(this.f33311b, t39Var.f33311b) && z14.m12812k(this.f33312c, t39Var.f33312c);
    }

    public final int hashCode() {
        return this.f33312c.hashCode() + ((this.f33311b.hashCode() + (this.f33310a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackDownloadNotice(id=");
        sb.append(this.f33310a);
        sb.append(", track=");
        sb.append(this.f33311b);
        sb.append(", message=");
        return ov6.m8187o(sb, this.f33312c, ")");
    }
}
