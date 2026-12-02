package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b47 {

    /* JADX INFO: renamed from: i */
    public static final b47 f2066i;

    /* JADX INFO: renamed from: j */
    public static final b47 f2067j;

    /* JADX INFO: renamed from: k */
    public static final b47 f2068k;

    /* JADX INFO: renamed from: l */
    public static final b47 f2069l;

    /* JADX INFO: renamed from: m */
    public static final b47 f2070m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ b47[] f2071n;

    static {
        b47 b47Var = new b47("OnlineStatus", 0);
        f2066i = b47Var;
        b47 b47Var2 = new b47("ListeningActivity", 1);
        f2067j = b47Var2;
        b47 b47Var3 = new b47("Playlists", 2);
        f2068k = b47Var3;
        b47 b47Var4 = new b47("Following", 3);
        f2069l = b47Var4;
        b47 b47Var5 = new b47("Followers", 4);
        f2070m = b47Var5;
        f2071n = new b47[]{b47Var, b47Var2, b47Var3, b47Var4, b47Var5};
    }

    public static b47 valueOf(String str) {
        return (b47) Enum.valueOf(b47.class, str);
    }

    public static b47[] values() {
        return (b47[]) f2071n.clone();
    }
}
