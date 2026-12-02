package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ns3 {

    /* JADX INFO: renamed from: a */
    public final Object f24297a;

    /* JADX INFO: renamed from: b */
    public final Object f24298b;

    /* JADX INFO: renamed from: c */
    public final Object f24299c;

    public ns3(Object obj, Object obj2, Object obj3) {
        this.f24297a = obj;
        this.f24298b = obj2;
        this.f24299c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m7702a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f24297a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f24298b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f24299c);
        return new IllegalArgumentException(sb.toString());
    }
}
