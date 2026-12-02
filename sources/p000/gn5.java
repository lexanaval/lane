package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gn5 {

    /* JADX INFO: renamed from: i */
    public static final gn5 f11516i;

    /* JADX INFO: renamed from: j */
    public static final gn5 f11517j;

    /* JADX INFO: renamed from: k */
    public static final gn5 f11518k;

    /* JADX INFO: renamed from: l */
    public static final gn5 f11519l;

    /* JADX INFO: renamed from: m */
    public static final gn5 f11520m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ gn5[] f11521n;

    static {
        gn5 gn5Var = new gn5("CommentLiked", 0);
        f11516i = gn5Var;
        gn5 gn5Var2 = new gn5("CommentReplied", 1);
        f11517j = gn5Var2;
        gn5 gn5Var3 = new gn5("NewFollower", 2);
        f11518k = gn5Var3;
        gn5 gn5Var4 = new gn5("NewRelease", 3);
        f11519l = gn5Var4;
        gn5 gn5Var5 = new gn5("PlaylistInvitation", 4);
        f11520m = gn5Var5;
        f11521n = new gn5[]{gn5Var, gn5Var2, gn5Var3, gn5Var4, gn5Var5};
    }

    public static gn5 valueOf(String str) {
        return (gn5) Enum.valueOf(gn5.class, str);
    }

    public static gn5[] values() {
        return (gn5[]) f11521n.clone();
    }
}
