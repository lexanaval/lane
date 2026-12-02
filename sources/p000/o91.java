package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o91 {

    /* JADX INFO: renamed from: i */
    public static final o91 f25014i;

    /* JADX INFO: renamed from: j */
    public static final o91 f25015j;

    /* JADX INFO: renamed from: k */
    public static final o91 f25016k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ o91[] f25017l;

    static {
        o91 o91Var = new o91("NONE", 0);
        f25014i = o91Var;
        o91 o91Var2 = new o91("ALL_JSON_OBJECTS", 1);
        f25015j = o91Var2;
        o91 o91Var3 = new o91("POLYMORPHIC", 2);
        f25016k = o91Var3;
        f25017l = new o91[]{o91Var, o91Var2, o91Var3};
    }

    public static o91 valueOf(String str) {
        return (o91) Enum.valueOf(o91.class, str);
    }

    public static o91[] values() {
        return (o91[]) f25017l.clone();
    }
}
