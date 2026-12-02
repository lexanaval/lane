package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bh2 {

    /* JADX INFO: renamed from: a */
    public final String f2641a;

    /* JADX INFO: renamed from: b */
    public final long f2642b;

    /* JADX INFO: renamed from: c */
    public final long f2643c;

    /* JADX INFO: renamed from: d */
    public final vh2 f2644d;

    public bh2(String str, long j, long j2, vh2 vh2Var) {
        this.f2641a = str;
        this.f2642b = j;
        this.f2643c = j2;
        this.f2644d = vh2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh2)) {
            return false;
        }
        bh2 bh2Var = (bh2) obj;
        return z14.m12812k(this.f2641a, bh2Var.f2641a) && this.f2642b == bh2Var.f2642b && this.f2643c == bh2Var.f2643c && z14.m12812k(this.f2644d, bh2Var.f2644d);
    }

    public final int hashCode() {
        String str = this.f2641a;
        int iM10161d = tc5.m10161d(tc5.m10161d((str == null ? 0 : str.hashCode()) * 31, 31, this.f2642b), 31, this.f2643c);
        vh2 vh2Var = this.f2644d;
        return iM10161d + (vh2Var != null ? vh2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f2642b, "EchoMusicRun(trackId=", this.f2641a, ", startMs=");
        tc5.m10182y(sbM10177t, ", endMs=", this.f2643c, ", cue=");
        sbM10177t.append(this.f2644d);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
