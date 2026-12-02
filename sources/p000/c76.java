package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c76 {

    /* JADX INFO: renamed from: i */
    public static final c76 f3815i;

    /* JADX INFO: renamed from: j */
    public static final c76 f3816j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ c76[] f3817k;

    static {
        c76 c76Var = new c76("MiniPlayer", 0);
        f3815i = c76Var;
        c76 c76Var2 = new c76("Navigation", 1);
        f3816j = c76Var2;
        f3817k = new c76[]{c76Var, c76Var2};
    }

    public static c76 valueOf(String str) {
        return (c76) Enum.valueOf(c76.class, str);
    }

    public static c76[] values() {
        return (c76[]) f3817k.clone();
    }
}
