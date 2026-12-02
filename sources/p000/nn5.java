package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class nn5 {
    public static final mn5 Companion = new mn5();

    /* JADX INFO: renamed from: a */
    public final long f24092a;

    public /* synthetic */ nn5(int i, long j) {
        if (1 == (i & 1)) {
            this.f24092a = j;
        } else {
            s85.m9651F(i, 1, ln5.f20093a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nn5) && this.f24092a == ((nn5) obj).f24092a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24092a);
    }

    public final String toString() {
        return ml1.m7222j(this.f24092a, "ReadAllResponse(updatedCount=", ")");
    }
}
