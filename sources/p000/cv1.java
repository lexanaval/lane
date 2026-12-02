package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cv1 {

    /* JADX INFO: renamed from: i */
    public static final cv1 f5135i;

    /* JADX INFO: renamed from: j */
    public static final cv1 f5136j;

    /* JADX INFO: renamed from: k */
    public static final cv1 f5137k;

    /* JADX INFO: renamed from: l */
    public static final cv1 f5138l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cv1[] f5139m;

    static {
        cv1 cv1Var = new cv1("MEMORY_CACHE", 0);
        f5135i = cv1Var;
        cv1 cv1Var2 = new cv1("MEMORY", 1);
        f5136j = cv1Var2;
        cv1 cv1Var3 = new cv1("DISK", 2);
        f5137k = cv1Var3;
        cv1 cv1Var4 = new cv1("NETWORK", 3);
        f5138l = cv1Var4;
        f5139m = new cv1[]{cv1Var, cv1Var2, cv1Var3, cv1Var4};
    }

    public static cv1 valueOf(String str) {
        return (cv1) Enum.valueOf(cv1.class, str);
    }

    public static cv1[] values() {
        return (cv1[]) f5139m.clone();
    }
}
