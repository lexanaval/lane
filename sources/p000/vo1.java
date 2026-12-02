package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vo1 extends AbstractC0152e0 {

    /* JADX INFO: renamed from: k */
    public static final C0431ll f37347k = new C0431ll((byte) 10);

    /* JADX INFO: renamed from: j */
    public final String f37348j;

    public vo1(String str) {
        super(f37347k);
        this.f37348j = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vo1) && this.f37348j.equals(((vo1) obj).f37348j);
        }
        return true;
    }

    public final int hashCode() {
        return this.f37348j.hashCode();
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("CoroutineName("), this.f37348j, ')');
    }
}
