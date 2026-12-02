package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class kh5 {
    public static final jh5 Companion = new jh5();

    /* JADX INFO: renamed from: a */
    public final boolean f17905a;

    public /* synthetic */ kh5(int i, boolean z) {
        if (1 == (i & 1)) {
            this.f17905a = z;
        } else {
            s85.m9651F(i, 1, ih5.f14585a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kh5) && this.f17905a == ((kh5) obj).f17905a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f17905a);
    }

    public final String toString() {
        return "NativeDownloadStatus(downloaded=" + this.f17905a + ")";
    }
}
