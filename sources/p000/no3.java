package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class no3 extends IOException implements un1 {

    /* JADX INFO: renamed from: i */
    public final String f24145i;

    /* JADX INFO: renamed from: j */
    public final Long f24146j;

    public no3(String str, Long l, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        sb.append(l == null ? "unknown" : l);
        sb.append(" ms]");
        super(sb.toString(), th);
        this.f24145i = str;
        this.f24146j = l;
    }

    @Override // p000.un1
    /* JADX INFO: renamed from: a */
    public final Throwable mo7678a() {
        return new no3(this.f24145i, this.f24146j, getCause());
    }
}
