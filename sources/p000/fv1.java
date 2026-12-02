package p000;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fv1 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f10058c = 0;

    /* JADX INFO: renamed from: a */
    public final Uri f10059a;

    /* JADX INFO: renamed from: b */
    public final Map f10060b;

    static {
        t45.m10069a("media3.datasource");
    }

    public fv1(Uri uri) {
        Map map = Collections.EMPTY_MAP;
        uri.getClass();
        this.f10059a = uri;
        this.f10060b = Collections.unmodifiableMap(new HashMap(map));
    }

    public final String toString() {
        return "DataSpec[GET " + this.f10059a + ", 0, -1, null, 0]";
    }
}
