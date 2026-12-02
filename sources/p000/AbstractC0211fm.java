package p000;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: fm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0211fm {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArraySet f9578a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public static final Map f9579b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = er5.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(er5.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(il3.class.getName(), "okhttp.Http2");
        linkedHashMap.put(zq8.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f9579b = s05.m9497L(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static void m3576a(String str, int i, String str2, Throwable th) {
        int iMin;
        String strM7637J0 = (String) f9579b.get(str);
        if (strM7637J0 == null) {
            strM7637J0 = nl8.m7637J0(23, str);
        }
        if (Log.isLoggable(strM7637J0, i)) {
            if (th != null) {
                str2 = str2 + '\n' + Log.getStackTraceString(th);
            }
            int length = str2.length();
            int i2 = 0;
            while (i2 < length) {
                int iM7651m0 = nl8.m7651m0(str2, '\n', i2, 4);
                if (iM7651m0 == -1) {
                    iM7651m0 = length;
                }
                while (true) {
                    iMin = Math.min(iM7651m0, i2 + 4000);
                    Log.println(i, strM7637J0, str2.substring(i2, iMin));
                    if (iMin >= iM7651m0) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3577b(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (f9578a.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(C0248gm.f11460a);
        }
    }
}
