package p000;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class or9 {

    /* JADX INFO: renamed from: a */
    public static final Logger f26153a = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: a */
    public static final boolean m8129a(AssertionError assertionError) {
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? nl8.m7641c0(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }
}
