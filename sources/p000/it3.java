package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class it3 {

    /* JADX INFO: renamed from: i */
    public static final it3 f15147i;

    /* JADX INFO: renamed from: j */
    public static final it3 f15148j;

    /* JADX INFO: renamed from: k */
    public static final it3 f15149k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ it3[] f15150l;

    static {
        it3 it3Var = new it3("LIKED_TRACKS", 0);
        f15147i = it3Var;
        it3 it3Var2 = new it3("PLAYLIST", 1);
        f15148j = it3Var2;
        it3 it3Var3 = new it3("TRACKS", 2);
        f15149k = it3Var3;
        f15150l = new it3[]{it3Var, it3Var2, it3Var3};
    }

    public static it3 valueOf(String str) {
        return (it3) Enum.valueOf(it3.class, str);
    }

    public static it3[] values() {
        return (it3[]) f15150l.clone();
    }
}
