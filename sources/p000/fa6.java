package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fa6 implements InterfaceC0518ny {

    /* JADX INFO: renamed from: i */
    public static final fa6 f9079i;

    /* JADX INFO: renamed from: j */
    public static final fa6 f9080j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ fa6[] f9081k;

    static {
        fa6 fa6Var = new fa6("ReadFailed", 0);
        f9079i = fa6Var;
        fa6 fa6Var2 = new fa6("WriteFailed", 1);
        f9080j = fa6Var2;
        f9081k = new fa6[]{fa6Var, fa6Var2};
    }

    public static fa6 valueOf(String str) {
        return (fa6) Enum.valueOf(fa6.class, str);
    }

    public static fa6[] values() {
        return (fa6[]) f9081k.clone();
    }
}
