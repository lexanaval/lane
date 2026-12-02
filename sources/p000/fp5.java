package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fp5 {

    /* JADX INFO: renamed from: i */
    public static final fp5 f9766i;

    /* JADX INFO: renamed from: j */
    public static final fp5 f9767j;

    /* JADX INFO: renamed from: k */
    public static final fp5 f9768k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ fp5[] f9769l;

    static {
        fp5 fp5Var = new fp5("NO_OP", 0);
        f9766i = fp5Var;
        fp5 fp5Var2 = new fp5("ADD", 1);
        f9767j = fp5Var2;
        fp5 fp5Var3 = new fp5("REMOVE", 2);
        f9768k = fp5Var3;
        f9769l = new fp5[]{fp5Var, fp5Var2, fp5Var3};
    }

    public static fp5 valueOf(String str) {
        return (fp5) Enum.valueOf(fp5.class, str);
    }

    public static fp5[] values() {
        return (fp5[]) f9769l.clone();
    }
}
