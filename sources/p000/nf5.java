package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nf5 {

    /* JADX INFO: renamed from: i */
    public static final nf5 f23753i;

    /* JADX INFO: renamed from: j */
    public static final nf5 f23754j;

    /* JADX INFO: renamed from: k */
    public static final nf5 f23755k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ nf5[] f23756l;

    static {
        nf5 nf5Var = new nf5("Default", 0);
        f23753i = nf5Var;
        nf5 nf5Var2 = new nf5("UserInput", 1);
        f23754j = nf5Var2;
        nf5 nf5Var3 = new nf5("PreventUserInput", 2);
        f23755k = nf5Var3;
        f23756l = new nf5[]{nf5Var, nf5Var2, nf5Var3};
    }

    public static nf5 valueOf(String str) {
        return (nf5) Enum.valueOf(nf5.class, str);
    }

    public static nf5[] values() {
        return (nf5[]) f23756l.clone();
    }
}
