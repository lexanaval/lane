package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bg6 {

    /* JADX INFO: renamed from: c */
    public static final byte f2616c = j39.f15649n;

    /* JADX INFO: renamed from: a */
    public final String f2617a;

    /* JADX INFO: renamed from: b */
    public final j39 f2618b;

    public bg6(j39 j39Var, String str) {
        j39Var.getClass();
        this.f2617a = str;
        this.f2618b = j39Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg6)) {
            return false;
        }
        bg6 bg6Var = (bg6) obj;
        return this.f2617a.equals(bg6Var.f2617a) && z14.m12812k(this.f2618b, bg6Var.f2618b);
    }

    public final int hashCode() {
        return this.f2618b.hashCode() + (this.f2617a.hashCode() * 31);
    }

    public final String toString() {
        return "PlayerQueueEntry(key=" + this.f2617a + ", track=" + this.f2618b + ")";
    }
}
