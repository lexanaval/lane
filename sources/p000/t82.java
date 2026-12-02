package p000;

import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t82 extends AbstractC0375k2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t82(String str, Bundle bundle, byte b) {
        super("androidx.credentials.TYPE_DIGITAL_CREDENTIAL", bundle);
        switch (b) {
            case 1:
                super("android.credentials.TYPE_PASSWORD_CREDENTIAL", bundle);
                if (str.length() > 0) {
                    return;
                }
                fr2.m3618q("password should not be empty");
                throw null;
            case 2:
                super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
                if (str.length() != 0) {
                    try {
                        new JSONObject(str);
                        return;
                    } catch (Exception unused) {
                    }
                }
                fr2.m3618q("authenticationResponseJson must not be empty, and must be a valid JSON");
                throw null;
            default:
                if (str.length() != 0) {
                    try {
                        new JSONObject(str);
                        return;
                    } catch (Exception unused2) {
                    }
                }
                fr2.m3618q("credentialJson must not be empty, and must be a valid JSON");
                throw null;
        }
    }
}
