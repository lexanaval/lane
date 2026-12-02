package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ku1 {

    /* JADX INFO: renamed from: i */
    public static final ku1 f18593i;

    /* JADX INFO: renamed from: j */
    public static final ku1 f18594j;

    /* JADX INFO: renamed from: k */
    public static final ku1 f18595k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ku1[] f18596l;

    static {
        ku1 ku1Var = new ku1("None", 0);
        f18593i = ku1Var;
        ku1 ku1Var2 = new ku1("Cancelled", 1);
        f18594j = ku1Var2;
        ku1 ku1Var3 = new ku1("Redirected", 2);
        f18595k = ku1Var3;
        f18596l = new ku1[]{ku1Var, ku1Var2, ku1Var3, new ku1("RedirectCancelled", 3)};
    }

    public static ku1 valueOf(String str) {
        return (ku1) Enum.valueOf(ku1.class, str);
    }

    public static ku1[] values() {
        return (ku1[]) f18596l.clone();
    }
}
