package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class k24 extends IOException {

    /* JADX INFO: renamed from: i */
    public boolean f17174i;

    /* JADX INFO: renamed from: a */
    public static k24 m5975a() {
        return new k24("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static j24 m5976b() {
        return new j24("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static k24 m5977c() {
        return new k24("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static k24 m5978d() {
        return new k24("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static k24 m5979e() {
        return new k24("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
