package p000;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: so */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0694so {

    /* JADX INFO: renamed from: a */
    public static final Set f32625a = r00.m9108q0(new String[]{"type", "trackId", "commentId", "replyId", "laneId", "playlistId", "invitationId", "id", "recipientLaneId", "notificationId", "schemaVersion", "pushSchemaVersion", "eventType", "sentAt"});

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX INFO: renamed from: a */
    public static final void m9908a(Intent intent, y73 y73Var) {
        Bundle extras;
        ox5 ox5Var;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        Object obj = extras.get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || nl8.m7654p0(str) || str.length() > 64) {
            return;
        }
        Set<String> set = f32625a;
        ArrayList arrayList = new ArrayList();
        for (String str2 : set) {
            Object obj2 = extras.get(str2);
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 == null) {
                ox5Var = null;
            } else {
                if (str3.length() > 2048) {
                    str3 = null;
                }
                if (str3 != null) {
                    ox5Var = new ox5(str2, str3);
                } else {
                    ox5Var = null;
                }
            }
            if (ox5Var != null) {
                arrayList.add(ox5Var);
            }
        }
        Map mapM9496K = s05.m9496K(arrayList);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            intent.removeExtra((String) it.next());
        }
        y73Var.mo37c(mapM9496K);
    }
}
