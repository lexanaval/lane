package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class d16 {
    public static final c16 Companion = new c16();

    /* JADX INFO: renamed from: e */
    public static final byte f5357e = re9.f30381p;

    /* JADX INFO: renamed from: a */
    public final String f5358a;

    /* JADX INFO: renamed from: b */
    public final re9 f5359b;

    /* JADX INFO: renamed from: c */
    public final re9 f5360c;

    /* JADX INFO: renamed from: d */
    public final long f5361d;

    public /* synthetic */ d16(int i, String str, re9 re9Var, re9 re9Var2, long j) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, b16.f1954a.mo24e());
            throw null;
        }
        this.f5358a = str;
        this.f5359b = re9Var;
        this.f5360c = re9Var2;
        this.f5361d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d16)) {
            return false;
        }
        d16 d16Var = (d16) obj;
        return z14.m12812k(this.f5358a, d16Var.f5358a) && z14.m12812k(this.f5359b, d16Var.f5359b) && z14.m12812k(this.f5360c, d16Var.f5360c) && this.f5361d == d16Var.f5361d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5361d) + ((this.f5360c.hashCode() + ((this.f5359b.hashCode() + (this.f5358a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PendingPlaylistInvitation(invitationId=" + this.f5358a + ", invitee=" + this.f5359b + ", inviter=" + this.f5360c + ", createdAt=" + this.f5361d + ")";
    }
}
