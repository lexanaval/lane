package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d72 {

    /* JADX INFO: renamed from: i */
    public static final d72 f5616i;

    /* JADX INFO: renamed from: j */
    public static final d72 f5617j;

    /* JADX INFO: renamed from: k */
    public static final d72 f5618k;

    /* JADX INFO: renamed from: l */
    public static final d72 f5619l;

    /* JADX INFO: renamed from: m */
    public static final d72 f5620m;

    /* JADX INFO: renamed from: n */
    public static final d72 f5621n;

    /* JADX INFO: renamed from: o */
    public static final d72 f5622o;

    /* JADX INFO: renamed from: p */
    public static final d72 f5623p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ d72[] f5624q;

    static {
        d72 d72Var = new d72("Uploaded", 0);
        f5616i = d72Var;
        d72 d72Var2 = new d72("Empty", 1);
        f5617j = d72Var2;
        d72 d72Var3 = new d72("Offline", 2);
        f5618k = d72Var3;
        d72 d72Var4 = new d72("Unauthenticated", 3);
        f5619l = d72Var4;
        d72 d72Var5 = new d72("Disabled", 4);
        f5620m = d72Var5;
        d72 d72Var6 = new d72("Deferred", 5);
        f5621n = d72Var6;
        d72 d72Var7 = new d72("Failed", 6);
        f5622o = d72Var7;
        d72 d72Var8 = new d72("SessionChanged", 7);
        f5623p = d72Var8;
        f5624q = new d72[]{d72Var, d72Var2, d72Var3, d72Var4, d72Var5, d72Var6, d72Var7, d72Var8};
    }

    public static d72 valueOf(String str) {
        return (d72) Enum.valueOf(d72.class, str);
    }

    public static d72[] values() {
        return (d72[]) f5624q.clone();
    }
}
