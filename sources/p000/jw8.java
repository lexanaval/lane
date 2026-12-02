package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jw8 {

    /* JADX INFO: renamed from: i */
    public static final jw8 f16867i;

    /* JADX INFO: renamed from: j */
    public static final jw8 f16868j;

    /* JADX INFO: renamed from: k */
    public static final jw8 f16869k;

    /* JADX INFO: renamed from: l */
    public static final jw8 f16870l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ jw8[] f16871m;

    static {
        jw8 jw8Var = new jw8("StartInput", 0);
        f16867i = jw8Var;
        jw8 jw8Var2 = new jw8("StopInput", 1);
        f16868j = jw8Var2;
        jw8 jw8Var3 = new jw8("ShowKeyboard", 2);
        f16869k = jw8Var3;
        jw8 jw8Var4 = new jw8("HideKeyboard", 3);
        f16870l = jw8Var4;
        f16871m = new jw8[]{jw8Var, jw8Var2, jw8Var3, jw8Var4};
    }

    public static jw8 valueOf(String str) {
        return (jw8) Enum.valueOf(jw8.class, str);
    }

    public static jw8[] values() {
        return (jw8[]) f16871m.clone();
    }
}
