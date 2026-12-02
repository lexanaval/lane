package p000;

import java.time.DateTimeException;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xg9 {

    /* JADX INFO: renamed from: a */
    public static final rp8 f40286a = new rp8(new ug9((byte) 2));

    /* JADX INFO: renamed from: b */
    public static final rp8 f40287b = new rp8(new ug9((byte) 3));

    /* JADX INFO: renamed from: c */
    public static final rp8 f40288c = new rp8(new ug9((byte) 4));

    /* JADX INFO: renamed from: a */
    public static final rg9 m12141a(String str, DateTimeFormatter dateTimeFormatter) {
        try {
            return new rg9((ZoneOffset) dateTimeFormatter.parse(str, new wg9()));
        } catch (DateTimeException e) {
            throw new jy1(e);
        }
    }
}
