package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class px8 {

    /* JADX INFO: renamed from: i */
    public static final px8 f28111i;

    /* JADX INFO: renamed from: j */
    public static final px8 f28112j;

    /* JADX INFO: renamed from: k */
    public static final px8 f28113k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ px8[] f28114l;

    static {
        px8 px8Var = new px8("None", 0);
        f28111i = px8Var;
        px8 px8Var2 = new px8("Cursor", 1);
        f28112j = px8Var2;
        px8 px8Var3 = new px8("Selection", 2);
        f28113k = px8Var3;
        f28114l = new px8[]{px8Var, px8Var2, px8Var3};
    }

    public static px8 valueOf(String str) {
        return (px8) Enum.valueOf(px8.class, str);
    }

    public static px8[] values() {
        return (px8[]) f28114l.clone();
    }
}
