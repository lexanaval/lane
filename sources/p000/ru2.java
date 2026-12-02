package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ru2 {

    /* JADX INFO: renamed from: i */
    public static final ru2 f31149i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ ru2[] f31150j;

    /* JADX INFO: Fake field, exist only in values array */
    ru2 EF0;

    static {
        ru2 ru2Var = new ru2("TOP_DOWN", 0);
        ru2 ru2Var2 = new ru2("BOTTOM_UP", 1);
        f31149i = ru2Var2;
        f31150j = new ru2[]{ru2Var, ru2Var2};
    }

    public static ru2 valueOf(String str) {
        return (ru2) Enum.valueOf(ru2.class, str);
    }

    public static ru2[] values() {
        return (ru2[]) f31150j.clone();
    }
}
