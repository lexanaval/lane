package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r43 {

    /* JADX INFO: renamed from: i */
    public static final r43 f29965i;

    /* JADX INFO: renamed from: j */
    public static final r43 f29966j;

    /* JADX INFO: renamed from: k */
    public static final r43 f29967k;

    /* JADX INFO: renamed from: l */
    public static final r43 f29968l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ r43[] f29969m;

    static {
        r43 r43Var = new r43("Loading", 0);
        f29965i = r43Var;
        r43 r43Var2 = new r43("Empty", 1);
        f29966j = r43Var2;
        r43 r43Var3 = new r43("List", 2);
        f29967k = r43Var3;
        r43 r43Var4 = new r43("Error", 3);
        f29968l = r43Var4;
        f29969m = new r43[]{r43Var, r43Var2, r43Var3, r43Var4};
    }

    public static r43 valueOf(String str) {
        return (r43) Enum.valueOf(r43.class, str);
    }

    public static r43[] values() {
        return (r43[]) f29969m.clone();
    }
}
