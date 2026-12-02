package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class q47 {
    public static final p47 Companion = new p47();

    /* JADX INFO: renamed from: a */
    public final af9 f28343a;

    public /* synthetic */ q47(int i, af9 af9Var) {
        if (1 == (i & 1)) {
            this.f28343a = af9Var;
        } else {
            s85.m9651F(i, 1, o47.f24827a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q47) && z14.m12812k(this.f28343a, ((q47) obj).f28343a);
    }

    public final int hashCode() {
        return this.f28343a.hashCode();
    }

    public final String toString() {
        return "PrivacyUpdateResponse(privacySettings=" + this.f28343a + ")";
    }
}
