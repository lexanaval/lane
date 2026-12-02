package p000;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i75 {

    /* JADX INFO: renamed from: a */
    public final k75 f13995a;

    public i75(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String packageName = remoteUserInfo.getPackageName();
        if (packageName == null) {
            fr2.m3614m("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(packageName)) {
            fr2.m3618q("packageName should be nonempty");
            throw null;
        }
        this.f13995a = new j75(remoteUserInfo.getPid(), remoteUserInfo.getPackageName(), remoteUserInfo.getUid());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i75)) {
            return false;
        }
        return this.f13995a.equals(((i75) obj).f13995a);
    }

    public final int hashCode() {
        return this.f13995a.hashCode();
    }

    public i75(int i, String str, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.f13995a = new j75(i, str, i2);
                    return;
                } else {
                    this.f13995a = new k75(i, str, i2);
                    return;
                }
            }
            fr2.m3618q("packageName should be nonempty");
            throw null;
        }
        fr2.m3614m("package shouldn't be null");
        throw null;
    }
}
