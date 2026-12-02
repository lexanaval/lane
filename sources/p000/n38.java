package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n38 {

    /* JADX INFO: renamed from: a */
    public final String f23182a;

    /* JADX INFO: renamed from: b */
    public final m83 f23183b;

    /* JADX INFO: renamed from: c */
    public final boolean f23184c;

    public /* synthetic */ n38(String str) {
        this(str, new ww7((byte) 23));
    }

    public final String toString() {
        return wv8.m11686e("AccessibilityKey: ", this.f23182a);
    }

    public n38(String str, m83 m83Var) {
        this.f23182a = str;
        this.f23183b = m83Var;
    }

    public n38(int i, String str) {
        this(str);
        this.f23184c = true;
    }

    public n38(String str, boolean z, m83 m83Var) {
        this(str, m83Var);
        this.f23184c = z;
    }
}
