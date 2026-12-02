package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class q61 {
    public static final p61 Companion = new p61();

    /* JADX INFO: renamed from: a */
    public final String f28422a;

    public /* synthetic */ q61(int i, String str) {
        if (1 == (i & 1)) {
            this.f28422a = str;
        } else {
            s85.m9651F(i, 1, o61.f24873a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q61) && z14.m12812k(this.f28422a, ((q61) obj).f28422a);
    }

    public final int hashCode() {
        return this.f28422a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("CancelSubscriptionResponse(status=", this.f28422a, ")");
    }
}
