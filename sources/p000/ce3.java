package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ce3 {

    /* JADX INFO: renamed from: i */
    public static final ce3 f4126i;

    /* JADX INFO: renamed from: j */
    public static final ce3 f4127j;

    /* JADX INFO: renamed from: k */
    public static final ce3 f4128k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ce3[] f4129l;

    static {
        ce3 ce3Var = new ce3("Cursor", 0);
        f4126i = ce3Var;
        ce3 ce3Var2 = new ce3("SelectionStart", 1);
        f4127j = ce3Var2;
        ce3 ce3Var3 = new ce3("SelectionEnd", 2);
        f4128k = ce3Var3;
        f4129l = new ce3[]{ce3Var, ce3Var2, ce3Var3};
    }

    public static ce3 valueOf(String str) {
        return (ce3) Enum.valueOf(ce3.class, str);
    }

    public static ce3[] values() {
        return (ce3[]) f4129l.clone();
    }
}
