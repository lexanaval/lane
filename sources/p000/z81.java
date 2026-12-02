package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z81 {

    /* JADX INFO: renamed from: a */
    public static final Charset f43002a;

    /* JADX INFO: renamed from: b */
    public static final Charset f43003b;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        f43002a = charsetForName;
        Charset.forName("UTF-16").getClass();
        Charset.forName("UTF-16BE").getClass();
        Charset.forName("UTF-16LE").getClass();
        Charset.forName("US-ASCII").getClass();
        Charset charsetForName2 = Charset.forName("ISO-8859-1");
        charsetForName2.getClass();
        f43003b = charsetForName2;
    }
}
