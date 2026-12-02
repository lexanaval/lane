package p000;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: renamed from: ow */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0553ow {

    /* JADX INFO: renamed from: c */
    public static final HashSet f26367c = new HashSet();

    /* JADX INFO: renamed from: a */
    public final String f26368a;

    /* JADX INFO: renamed from: b */
    public final String f26369b;

    public AbstractC0553ow(String str, String str2) {
        this.f26368a = str;
        this.f26369b = str2;
        f26367c.add(this);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo7768a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo8199b() {
        HashSet hashSet = AbstractC0479mw.f22847a;
        String str = this.f26369b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        return ("eng".equals(str2) || "userdebug".equals(str2)) && hashSet.contains(str.concat(":dev"));
    }
}
