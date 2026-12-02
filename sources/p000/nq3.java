package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nq3 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f24221c = new fv6("|S||P|");

    /* JADX INFO: renamed from: d */
    public static final fv6 f24222d = new fv6("|S|id");

    /* JADX INFO: renamed from: e */
    public static final String[] f24223e = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a */
    public final l34 f24224a;

    /* JADX INFO: renamed from: b */
    public final String f24225b;

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    public nq3(iv2 iv2Var) {
        iv2Var.m5318a();
        this.f24224a = new l34(iv2Var.f15253a, "com.google.android.gms.appid");
        iv2Var.m5318a();
        bw2 bw2Var = iv2Var.f15255c;
        String str = bw2Var.f3334e;
        if (str == null) {
            iv2Var.m5318a();
            str = bw2Var.f3331b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 4) {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                } else {
                    str = null;
                }
            }
        }
        this.f24225b = str;
    }
}
