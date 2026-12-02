package p000;

import java.nio.charset.MalformedInputException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz8 extends MalformedInputException {

    /* JADX INFO: renamed from: i */
    public final String f39484i;

    public wz8(String str) {
        super(0);
        this.f39484i = str;
    }

    @Override // java.nio.charset.MalformedInputException, java.lang.Throwable
    public final String getMessage() {
        return this.f39484i;
    }
}
