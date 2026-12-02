package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class at3 {
    public static final zs3 Companion = new zs3();

    /* JADX INFO: renamed from: a */
    public final String f1635a;

    public /* synthetic */ at3(int i, String str) {
        if (1 == (i & 1)) {
            this.f1635a = str;
        } else {
            s85.m9651F(i, 1, ys3.f42301a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof at3) && z14.m12812k(this.f1635a, ((at3) obj).f1635a);
    }

    public final int hashCode() {
        return this.f1635a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ImportBrowserRoute(platform=", this.f1635a, ")");
    }

    public at3(String str) {
        str.getClass();
        this.f1635a = str;
    }
}
