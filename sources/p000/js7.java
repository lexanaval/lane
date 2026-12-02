package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class js7 {

    /* JADX INFO: renamed from: a */
    public final String f16745a;

    /* JADX INFO: renamed from: b */
    public final boolean f16746b;

    public js7(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f16745a = null;
        this.f16746b = true;
    }

    public js7(boolean z, String str) {
        this.f16746b = z;
        this.f16745a = str;
    }

    public js7(String str) {
        this.f16745a = str;
        this.f16746b = false;
    }

    public js7(String str, boolean z) {
        this.f16745a = str;
        this.f16746b = z;
    }
}
