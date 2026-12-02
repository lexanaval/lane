package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tb2 {

    /* JADX INFO: renamed from: i */
    public static final tb2 f33638i;

    /* JADX INFO: renamed from: j */
    public static final tb2 f33639j;

    /* JADX INFO: renamed from: k */
    public static final tb2 f33640k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ tb2[] f33641l;

    static {
        tb2 tb2Var = new tb2("Yes", 0);
        f33638i = tb2Var;
        tb2 tb2Var2 = new tb2("No", 1);
        f33639j = tb2Var2;
        tb2 tb2Var3 = new tb2("NotInitialized", 2);
        f33640k = tb2Var3;
        f33641l = new tb2[]{tb2Var, tb2Var2, tb2Var3};
    }

    public static tb2 valueOf(String str) {
        return (tb2) Enum.valueOf(tb2.class, str);
    }

    public static tb2[] values() {
        return (tb2[]) f33641l.clone();
    }
}
