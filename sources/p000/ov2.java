package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ov2 {
    public static final nv2 Companion = new nv2();

    /* JADX INFO: renamed from: a */
    public final String f26332a;

    public /* synthetic */ ov2(int i, String str) {
        if (1 == (i & 1)) {
            this.f26332a = str;
        } else {
            s85.m9651F(i, 1, mv2.f22817a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ov2) && z14.m12812k(this.f26332a, ((ov2) obj).f26332a);
    }

    public final int hashCode() {
        return this.f26332a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("FirebaseGoogleResponse(idToken=", this.f26332a, ")");
    }
}
