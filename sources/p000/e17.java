package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class e17 {
    public static final d17 Companion = new d17();

    /* JADX INFO: renamed from: a */
    public final String f7022a;

    public /* synthetic */ e17(int i, String str) {
        if (1 == (i & 1)) {
            this.f7022a = str;
        } else {
            s85.m9651F(i, 1, c17.f3534a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e17) && z14.m12812k(this.f7022a, ((e17) obj).f7022a);
    }

    public final int hashCode() {
        return this.f7022a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("PresenceHeartbeatRequest(sessionId=", this.f7022a, ")");
    }

    public e17(String str) {
        str.getClass();
        this.f7022a = str;
    }
}
