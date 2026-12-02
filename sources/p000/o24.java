package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o24 {

    /* JADX INFO: renamed from: i */
    public static final o24 f24728i;

    /* JADX INFO: renamed from: j */
    public static final o24 f24729j;

    /* JADX INFO: renamed from: k */
    public static final o24 f24730k;

    /* JADX INFO: renamed from: l */
    public static final o24 f24731l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ o24[] f24732m;

    static {
        o24 o24Var = new o24("IGNORED", 0);
        f24728i = o24Var;
        o24 o24Var2 = new o24("SCHEDULED", 1);
        f24729j = o24Var2;
        o24 o24Var3 = new o24("DEFERRED", 2);
        f24730k = o24Var3;
        o24 o24Var4 = new o24("IMMINENT", 3);
        f24731l = o24Var4;
        f24732m = new o24[]{o24Var, o24Var2, o24Var3, o24Var4};
    }

    public static o24 valueOf(String str) {
        return (o24) Enum.valueOf(o24.class, str);
    }

    public static o24[] values() {
        return (o24[]) f24732m.clone();
    }
}
