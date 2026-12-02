package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cs8 extends tr8 {

    /* JADX INFO: renamed from: b */
    public final String f5057b;

    /* JADX INFO: renamed from: c */
    public final int f5058c;

    /* JADX INFO: renamed from: d */
    public final y73 f5059d;

    public cs8(Object obj, String str, int i, y73 y73Var) {
        super(obj);
        this.f5057b = str;
        this.f5058c = i;
        this.f5059d = y73Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.f34580a);
        sb.append(", label=\"");
        sb.append(this.f5057b);
        sb.append("\", leadingIcon=");
        return tc5.m10171n(sb, this.f5058c, ")");
    }
}
