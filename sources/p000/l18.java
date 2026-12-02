package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l18 {

    /* JADX INFO: renamed from: i */
    public static final l18 f18942i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ l18[] f18943j;

    static {
        l18 l18Var = new l18("Inherit", 0);
        f18942i = l18Var;
        f18943j = new l18[]{l18Var, new l18("SecureOn", 1), new l18("SecureOff", 2)};
    }

    public static l18 valueOf(String str) {
        return (l18) Enum.valueOf(l18.class, str);
    }

    public static l18[] values() {
        return (l18[]) f18943j.clone();
    }
}
