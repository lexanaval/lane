package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p81 {

    /* JADX INFO: renamed from: a */
    public static final dp5 f26942a;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        f26942a = property != null ? Boolean.parseBoolean(property) : false ? new n81() : new o81(4096);
    }
}
