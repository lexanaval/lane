package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p33 {

    /* JADX INFO: renamed from: i */
    public static final p33 f26741i;

    /* JADX INFO: renamed from: j */
    public static final p33 f26742j;

    /* JADX INFO: renamed from: k */
    public static final p33 f26743k;

    /* JADX INFO: renamed from: l */
    public static final p33 f26744l;

    /* JADX INFO: renamed from: m */
    public static final p33 f26745m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ p33[] f26746n;

    static {
        p33 p33Var = new p33("ON_CONFIGURE", 0);
        f26741i = p33Var;
        p33 p33Var2 = new p33("ON_CREATE", 1);
        f26742j = p33Var2;
        p33 p33Var3 = new p33("ON_UPGRADE", 2);
        f26743k = p33Var3;
        p33 p33Var4 = new p33("ON_DOWNGRADE", 3);
        f26744l = p33Var4;
        p33 p33Var5 = new p33("ON_OPEN", 4);
        f26745m = p33Var5;
        f26746n = new p33[]{p33Var, p33Var2, p33Var3, p33Var4, p33Var5};
    }

    public static p33 valueOf(String str) {
        return (p33) Enum.valueOf(p33.class, str);
    }

    public static p33[] values() {
        return (p33[]) f26746n.clone();
    }
}
