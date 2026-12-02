package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g81 {

    /* JADX INFO: renamed from: b */
    public static final f81 f10692b = new f81();

    /* JADX INFO: renamed from: a */
    public final Object f10693a;

    public /* synthetic */ g81(Object obj) {
        this.f10693a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m3967a(Object obj) {
        if (obj instanceof f81) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g81) {
            return z14.m12812k(this.f10693a, ((g81) obj).f10693a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f10693a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f10693a;
        if (obj instanceof e81) {
            return ((e81) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
