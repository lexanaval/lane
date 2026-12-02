package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class bq7 {
    public static final aq7 Companion = new aq7();

    /* JADX INFO: renamed from: a */
    public final String f3132a;

    /* JADX INFO: renamed from: b */
    public final boolean f3133b;

    public /* synthetic */ bq7(int i, String str, boolean z) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, zp7.f43729a.mo24e());
            throw null;
        }
        this.f3132a = str;
        this.f3133b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq7)) {
            return false;
        }
        bq7 bq7Var = (bq7) obj;
        return z14.m12812k(this.f3132a, bq7Var.f3132a) && this.f3133b == bq7Var.f3133b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3133b) + (this.f3132a.hashCode() * 31);
    }

    public final String toString() {
        return "RespondToInvitationRequest(invitationId=" + this.f3132a + ", accept=" + this.f3133b + ")";
    }

    public bq7(String str, boolean z) {
        this.f3132a = str;
        this.f3133b = z;
    }
}
