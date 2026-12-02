package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class of5 {

    /* JADX INFO: renamed from: i */
    public static final of5 f25308i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ of5[] f25309j;

    static {
        of5 of5Var = new of5("Default", 0);
        f25308i = of5Var;
        f25309j = new of5[]{of5Var, new of5("UserInput", 1), new of5("PreventUserInput", 2)};
    }

    public static of5 valueOf(String str) {
        return (of5) Enum.valueOf(of5.class, str);
    }

    public static of5[] values() {
        return (of5[]) f25309j.clone();
    }
}
