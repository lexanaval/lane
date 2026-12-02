package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class no8 {

    /* JADX INFO: renamed from: i */
    public static final no8 f24163i;

    /* JADX INFO: renamed from: j */
    public static final no8 f24164j;

    /* JADX INFO: renamed from: k */
    public static final no8 f24165k;

    /* JADX INFO: renamed from: l */
    public static final no8 f24166l;

    /* JADX INFO: renamed from: m */
    public static final no8 f24167m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ no8[] f24168n;

    static {
        no8 no8Var = new no8("END", 0);
        f24163i = no8Var;
        no8 no8Var2 = new no8("ROLLBACK", 1);
        f24164j = no8Var2;
        no8 no8Var3 = new no8("BEGIN_EXCLUSIVE", 2);
        f24165k = no8Var3;
        no8 no8Var4 = new no8("BEGIN_IMMEDIATE", 3);
        f24166l = no8Var4;
        no8 no8Var5 = new no8("BEGIN_DEFERRED", 4);
        f24167m = no8Var5;
        f24168n = new no8[]{no8Var, no8Var2, no8Var3, no8Var4, no8Var5};
    }

    public static no8 valueOf(String str) {
        return (no8) Enum.valueOf(no8.class, str);
    }

    public static no8[] values() {
        return (no8[]) f24168n.clone();
    }
}
