package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class en4 {

    /* JADX INFO: renamed from: i */
    public static final en4 f8023i;

    /* JADX INFO: renamed from: j */
    public static final en4 f8024j;

    /* JADX INFO: renamed from: k */
    public static final en4 f8025k;

    /* JADX INFO: renamed from: l */
    public static final en4 f8026l;

    /* JADX INFO: renamed from: m */
    public static final en4 f8027m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ en4[] f8028n;

    static {
        en4 en4Var = new en4("DESTROYED", 0);
        f8023i = en4Var;
        en4 en4Var2 = new en4("INITIALIZED", 1);
        f8024j = en4Var2;
        en4 en4Var3 = new en4("CREATED", 2);
        f8025k = en4Var3;
        en4 en4Var4 = new en4("STARTED", 3);
        f8026l = en4Var4;
        en4 en4Var5 = new en4("RESUMED", 4);
        f8027m = en4Var5;
        f8028n = new en4[]{en4Var, en4Var2, en4Var3, en4Var4, en4Var5};
    }

    public static en4 valueOf(String str) {
        return (en4) Enum.valueOf(en4.class, str);
    }

    public static en4[] values() {
        return (en4[]) f8028n.clone();
    }
}
