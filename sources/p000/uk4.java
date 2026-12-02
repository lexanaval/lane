package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uk4 {

    /* JADX INFO: renamed from: i */
    public static final uk4 f35814i;

    /* JADX INFO: renamed from: j */
    public static final uk4 f35815j;

    /* JADX INFO: renamed from: k */
    public static final uk4 f35816k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ uk4[] f35817l;

    static {
        uk4 uk4Var = new uk4("PLAYLIST", 0);
        f35814i = uk4Var;
        uk4 uk4Var2 = new uk4("ARTIST", 1);
        f35815j = uk4Var2;
        uk4 uk4Var3 = new uk4("ALBUM", 2);
        f35816k = uk4Var3;
        f35817l = new uk4[]{uk4Var, uk4Var2, uk4Var3};
    }

    public static uk4 valueOf(String str) {
        return (uk4) Enum.valueOf(uk4.class, str);
    }

    public static uk4[] values() {
        return (uk4[]) f35817l.clone();
    }
}
