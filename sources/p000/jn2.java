package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jn2 {

    /* JADX INFO: renamed from: a */
    public final int f16470a;

    public /* synthetic */ jn2(int i) {
        this.f16470a = i;
    }

    /* JADX INFO: renamed from: a */
    public static String m5770a(int i) {
        if (i == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i == 1) {
            return "EmojiSupportMatch.None";
        }
        return i == 2 ? "EmojiSupportMatch.All" : tc5.m10168k(i, "Invalid(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jn2) {
            return this.f16470a == ((jn2) obj).f16470a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16470a);
    }

    public final String toString() {
        return m5770a(this.f16470a);
    }
}
