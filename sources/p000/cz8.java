package p000;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cz8 {
    /* JADX INFO: renamed from: a */
    public static dz8 m2182a(String str) throws Exception {
        str.getClass();
        try {
            if (str.equals("z")) {
                str = "Z";
            }
            ZoneId zoneIdOf = ZoneId.of(str);
            zoneIdOf.getClass();
            return m2183b(zoneIdOf);
        } catch (Exception e) {
            if (e instanceof DateTimeException) {
                throw new jy1(e);
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    public static dz8 m2183b(ZoneId zoneId) {
        boolean zIsFixedOffset;
        if (zoneId instanceof ZoneOffset) {
            ZoneOffset zoneOffset = (ZoneOffset) zoneId;
            new rg9(zoneOffset);
            return new hw2(zoneOffset);
        }
        try {
            zIsFixedOffset = zoneId.getRules().isFixedOffset();
        } catch (ArrayIndexOutOfBoundsException unused) {
            zIsFixedOffset = false;
        }
        if (!zIsFixedOffset) {
            return new dz8(zoneId);
        }
        ZoneId zoneIdNormalized = zoneId.normalized();
        zoneIdNormalized.getClass();
        new rg9((ZoneOffset) zoneIdNormalized);
        return new hw2(zoneId);
    }

    public final a74 serializer() {
        return ez8.f8632a;
    }
}
