package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class k66 {
    public static final j66 Companion = new j66();

    /* JADX INFO: renamed from: a */
    public final int f17365a;

    /* JADX INFO: renamed from: b */
    public final String f17366b;

    /* JADX INFO: renamed from: c */
    public final long f17367c;

    /* JADX INFO: renamed from: d */
    public final long f17368d;

    /* JADX INFO: renamed from: e */
    public final long f17369e;

    public /* synthetic */ k66(int i, int i2, String str, long j, long j2, long j3) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, i66.f13835a.mo24e());
            throw null;
        }
        this.f17365a = i2;
        this.f17366b = str;
        this.f17367c = j;
        this.f17368d = j2;
        this.f17369e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k66)) {
            return false;
        }
        k66 k66Var = (k66) obj;
        return this.f17365a == k66Var.f17365a && z14.m12812k(this.f17366b, k66Var.f17366b) && this.f17367c == k66Var.f17367c && this.f17368d == k66Var.f17368d && this.f17369e == k66Var.f17369e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17369e) + tc5.m10161d(tc5.m10161d(wv8.m11684c(Integer.hashCode(this.f17365a) * 31, this.f17366b, 31), 31, this.f17367c), 31, this.f17368d);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f17365a, "PlaybackCheckpointReceipt(sequence=", ", challenge=", this.f17366b, ", serverTimeMs=");
        sbM7226n.append(this.f17367c);
        tc5.m10182y(sbM7226n, ", trackDurationMs=", this.f17368d, ", confirmedMs=");
        return ml1.m7223k(this.f17369e, ")", sbM7226n);
    }
}
