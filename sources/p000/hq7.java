package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class hq7 extends IllegalStateException {

    /* JADX INFO: renamed from: i */
    public final transient v02 f13224i;

    public hq7(v02 v02Var, String str) {
        v02Var.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(v02Var);
        sb.append(". Text: \"");
        super(tc5.m10172o(sb, str, '\"'));
        this.f13224i = v02Var;
    }
}
