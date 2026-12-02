package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ty5 extends IOException {

    /* JADX INFO: renamed from: i */
    public final boolean f34853i;

    /* JADX INFO: renamed from: j */
    public final boolean f34854j;

    /* JADX WARN: Multi-variable type inference failed */
    public ty5(String str, RuntimeException runtimeException, int i) {
        super(str, runtimeException);
        this.f34853i = true;
        this.f34854j = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.f34853i);
        sb.append(", dataType=");
        return tc5.m10171n(sb, this.f34854j ? 1 : 0, "}");
    }
}
