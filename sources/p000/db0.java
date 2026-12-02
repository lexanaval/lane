package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class db0 {

    /* JADX INFO: renamed from: i */
    public static final db0 f5787i;

    /* JADX INFO: renamed from: j */
    public static final db0 f5788j;

    /* JADX INFO: renamed from: k */
    public static final db0 f5789k;

    /* JADX INFO: renamed from: l */
    public static final db0 f5790l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ db0[] f5791m;

    static {
        db0 db0Var = new db0("MOBILE", 0);
        f5787i = db0Var;
        db0 db0Var2 = new db0("WIFI", 1);
        f5788j = db0Var2;
        db0 db0Var3 = new db0("DOWNLOAD_MOBILE", 2);
        f5789k = db0Var3;
        db0 db0Var4 = new db0("DOWNLOAD_WIFI", 3);
        f5790l = db0Var4;
        f5791m = new db0[]{db0Var, db0Var2, db0Var3, db0Var4};
    }

    public static db0 valueOf(String str) {
        return (db0) Enum.valueOf(db0.class, str);
    }

    public static db0[] values() {
        return (db0[]) f5791m.clone();
    }
}
