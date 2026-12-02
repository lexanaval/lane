package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class yu3 extends r48 {
    public static final xu3 Companion = new xu3();

    /* JADX INFO: renamed from: a */
    public final x36 f42364a;

    public yu3(int i, x36 x36Var) {
        if (1 == (i & 1)) {
            this.f42364a = x36Var;
        } else {
            s85.m9651F(i, 1, wu3.f39305a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yu3) && z14.m12812k(this.f42364a, ((yu3) obj).f42364a);
    }

    public final int hashCode() {
        return this.f42364a.hashCode();
    }

    public final String toString() {
        return "ImportProgressEvent(progress=" + this.f42364a + ")";
    }
}
