package p000;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class na5 {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f23482a = new ArrayList();

    static {
        Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
    }

    /* JADX INFO: renamed from: a */
    public static String m7454a(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: b */
    public static void m7455b(String str) {
        if (TextUtils.isEmpty(str) || "audio".equals(m7454a(str)) || "video".equals(m7454a(str)) || "text".equals(m7454a(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str) || "image".equals(m7454a(str)) || "application/x-image-uri".equals(str) || "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str) || "application/x-camera-motion".equals(str)) {
            return;
        }
        ArrayList arrayList = f23482a;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        px7.m8567c();
    }

    /* JADX INFO: renamed from: c */
    public static String m7456c(String str) {
        if (str == null) {
            return null;
        }
        String strM2652g0 = dz0.m2652g0(str);
        strM2652g0.getClass();
        switch (strM2652g0) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strM2652g0;
        }
    }
}
