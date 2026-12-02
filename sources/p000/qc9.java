package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qc9 {
    public static final pc9 Companion = new pc9();

    /* JADX INFO: renamed from: a */
    public final long f28630a;

    public /* synthetic */ qc9(int i, long j) {
        if (1 == (i & 1)) {
            this.f28630a = j;
        } else {
            s85.m9651F(i, 1, oc9.f25225a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qc9) && this.f28630a == ((qc9) obj).f28630a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28630a);
    }

    public final String toString() {
        return ml1.m7222j(this.f28630a, "UnreadCountResponse(unreadCount=", ")");
    }
}
