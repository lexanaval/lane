package p000;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q44 implements yh9 {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f28333a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f28333a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p000.fo2
    /* JADX INFO: renamed from: a */
    public final void mo2883a(Object obj, Object obj2) {
        ((zh9) obj2).mo215b(f28333a.format((Date) obj));
    }
}
